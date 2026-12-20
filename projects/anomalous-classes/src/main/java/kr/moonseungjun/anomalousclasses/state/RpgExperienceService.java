package kr.moonseungjun.anomalousclasses.state;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kr.moonseungjun.anomalousclasses.entity.PuppetEntity;
import kr.moonseungjun.anomalousclasses.entity.SwarmNodeEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.AdvancementEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

/**
 * Relaxed, survival-first progression. Ordinary hunting and resource gathering
 * are unrestricted; only trivial repeat-position and one-time-award duplication
 * are suppressed.
 */
public final class RpgExperienceService {
    private static final long REPEAT_MINE_TICKS = 2_400L;
    private static final int MAX_RECENT_MINES = 2_048;
    private static final Map<UUID, LinkedHashMap<String, Long>> MINED_POSITIONS = new java.util.HashMap<>();
    private record PendingMine(net.minecraft.server.level.ServerLevel level,
            net.minecraft.core.BlockPos pos, BlockState original, UUID player, ClassId job, boolean placed) {}
    private static final Map<String, PendingMine> PENDING_MINES = new java.util.HashMap<>();
    private static MinecraftServer miningServer;

    private static void ensureMiningServer(MinecraftServer server) {
        if (miningServer == server) return;
        miningServer = server;
        PENDING_MINES.clear();
        MINED_POSITIONS.clear();
    }

    private static final java.util.Set<LivingDeathEvent> EXCLUDED_DEATHS=java.util.Collections.newSetFromMap(new java.util.WeakHashMap<>());
    private record Hit(ClassId job,double damage,long time){}
    private static final Map<Mob,Map<UUID,Hit>> CONTRIBUTIONS=new java.util.WeakHashMap<>();
    private RpgExperienceService() {}
    public static void onDamagePost(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event){
        if(!(event.getEntity() instanceof Mob victim)||!(victim instanceof Enemy)||event.getNewDamage()<=0
                ||!Float.isFinite(event.getNewDamage())||victim.level().isClientSide()||victim.level().getServer()==null)return;
        var server=victim.level().getServer();
        if(ClassCombatAuthority.resolve(server,victim)!=null||victim.getPersistentData().getBoolean("anomalousclasses_trial_guardian"))return;
        Entity actor=event.getSource().getEntity();if(actor==null)actor=event.getSource().getDirectEntity();
        if(actor==null)return;
        ServerPlayer owner=ownerOf(server,actor);
        if(owner==null||!eligible(owner)||owner.isAlliedTo(victim))return;
        ClassId job=ClassProfileSavedData.get(server).profile(owner.getUUID()).currentClass().orElse(null);
        if(job==null)return;
        long now=server.overworld().getGameTime();
        var hits=CONTRIBUTIONS.computeIfAbsent(victim,k->new java.util.HashMap<>());
        hits.entrySet().removeIf(entry->now-entry.getValue().time()>200);
        Hit old=hits.get(owner.getUUID());
        if(old==null&&hits.size()>=16)return;
        double damage=Math.min(victim.getMaxHealth(),event.getNewDamage()+(old!=null&&old.job()==job?old.damage():0));
        hits.put(owner.getUUID(),new Hit(job,damage,now));
    }
    public static void snapshotDeath(LivingDeathEvent event){
        if(!(event.getEntity() instanceof Mob victim)||victim.level().isClientSide()||victim.level().getServer()==null)return;
        var server=victim.level().getServer();
        if(MentalDominatorSavedData.get(server).controlled(victim.getUUID())!=null
          ||ParasiteSavedData.get(server).ownerOf(victim.getUUID())!=null)EXCLUDED_DEATHS.add(event);
    }

    public static void award(ServerPlayer player, long xp) {
        if (!eligible(player) || xp <= 0) return;
        ClassId active = ClassProfileSavedData.get(player.getServer()).profile(player.getUUID())
                .currentClass().orElse(null);
        if (active != null) awardForClass(player, active, xp);
    }

    private static void awardForClass(ServerPlayer player, ClassId active, long xp) {
        if (!eligible(player) || xp <= 0 || active == null) return;
        ClassProfileSavedData saved = ClassProfileSavedData.get(player.getServer());
        PlayerClassProfile profile = saved.profile(player.getUUID());
        ClassProgress previous = profile.progress(active);
        RpgXpCurve.Progress next = RpgXpCurve.advance(previous.level(), previous.experience(),
                previous.skillPoints(), xp);
        if (next.level() == previous.level() && next.experience() == previous.experience()) return;
        profile.updateProgress(active, previous.withLevelAndExperience(
                next.level(), next.experience(), next.skillPoints()));
        saved.setDirty();
        if (next.levelsGained() > 0 && profile.currentClass().orElse(null) == active) {
            SkillTreeAttributeService.apply(player, active, profile.progress(active));
            if (active == ClassId.PARASITE_MORPHER) ParasiteService.refreshGrowth(player);
            if (active == ClassId.PACT_CASTER) PactBlessingService.apply(player);
            player.displayClientMessage(Component.translatable("message.anomalousclasses.rpg.level_up",
                    next.level(), next.levelsGained() * RpgXpCurve.SKILL_POINTS_PER_LEVEL), true);
        }
    }

    /** Player-wide milestone: switching classes does not duplicate first discoveries. */
    public static void awardFirst(ServerPlayer player, String key, long xp) {
        if (!eligible(player) || xp <= 0 || key == null || key.length() > 256) return;
        ClassProfileSavedData saved = ClassProfileSavedData.get(player.getServer());
        PlayerClassProfile profile = saved.profile(player.getUUID());
        if (profile.currentClass().isEmpty() || !profile.recordRpgMilestone(key)) return;
        saved.setDirty();
        award(player, xp);
    }

    public static boolean excludedDeath(LivingDeathEvent event){
        return EXCLUDED_DEATHS.contains(event)||event.getEntity().getPersistentData().getBoolean("anomalousclasses_trial_guardian")
            ||event.getEntity() instanceof PuppetEntity||event.getEntity() instanceof SwarmNodeEntity;
    }
    public static void onLivingDeath(LivingDeathEvent event) {
        if (event.isCanceled()) { EXCLUDED_DEATHS.remove(event); return; }
        var hits=event.getEntity() instanceof Mob mob?CONTRIBUTIONS.remove(mob):null;
        if (EXCLUDED_DEATHS.remove(event) || event.getEntity().getPersistentData().getBoolean("anomalousclasses_trial_guardian")
                || !(event.getEntity() instanceof Mob victim)
                || (event.getEntity() instanceof PuppetEntity || event.getEntity() instanceof SwarmNodeEntity)
                || victim.level().isClientSide()) return;
        MinecraftServer server = victim.level().getServer();
        if (server == null || event.getSource().getEntity() == null) return;
        if (MentalDominatorSavedData.get(server).controlled(victim.getUUID()) != null
                || ParasiteSavedData.get(server).ownerOf(victim.getUUID()) != null) return;
        Entity attacker = event.getSource().getEntity();
        ServerPlayer owner = ownerOf(server, attacker);
        if (owner == null || !eligible(owner) || owner.getUUID().equals(victim.getUUID())
                || owner.isAlliedTo(victim)||ClassCombatAuthority.resolve(server,victim)!=null) return;
        if(ClassProfileSavedData.get(server).profile(owner.getUUID()).currentClass().isEmpty())return;
        long base = victim instanceof Enemy ? 100L : 16L;
        long healthReward = Math.min(1_400L, (long) Math.ceil(victim.getMaxHealth()
                * (victim instanceof Enemy ? 7.0 : 1.0)));
        long reward=Math.min(1_600L,base+healthReward);
        if(!(victim instanceof Enemy)||hits==null){award(owner,reward);return;}
        Map<UUID,Double> valid=new java.util.HashMap<>();
        long now=server.overworld().getGameTime();
        for(var entry:hits.entrySet()){
            ServerPlayer helper=server.getPlayerList().getPlayer(entry.getKey());Hit hit=entry.getValue();
            if(helper==null||!eligible(helper)||helper.level()!=victim.level()||helper.distanceToSqr(victim)>64*64
                ||now-hit.time()>200||now<hit.time()||ClassProfileSavedData.get(server).profile(helper.getUUID()).currentClass().orElse(null)!=hit.job())continue;
            if(helper!=owner&&hit.damage()<Math.min(8.0,victim.getMaxHealth()*.25))continue;
            valid.put(entry.getKey(),hit.damage());
        }
        // A valid final hit still earns a share; missing contribution data never duplicates the reward.
        valid.putIfAbsent(owner.getUUID(),1.0);
        for(var share:CombatXpShares.split(reward,owner.getUUID(),valid).entrySet()){
            ServerPlayer recipient=server.getPlayerList().getPlayer(share.getKey());
            if(recipient!=null)award(recipient,share.getValue());
        }
    }

    private static ServerPlayer ownerOf(MinecraftServer server, Entity attacker) {
        if(attacker instanceof net.minecraft.world.entity.projectile.Projectile projectile&&projectile.getOwner()!=null)
            attacker=projectile.getOwner();
        if (attacker instanceof ServerPlayer owner) return owner;
        UUID id = null;
        ClassId required = null;
        if (attacker instanceof SwarmNodeEntity swarm) {
            id = swarm.ownerId();
            required = ClassId.SWARM_CASTER;
        } else if (attacker instanceof PuppetEntity puppet) {
            id = puppet.puppetOwner();
            required = ClassId.PUPPETEER;
        } else {
            MentalDominatorSavedData.ControlledRecord mental =
                    MentalDominatorSavedData.get(server).controlled(attacker.getUUID());
            if (mental != null && mental.linkState() == MentalDominatorSavedData.LinkState.ACTIVE) {
                id = mental.ownerId();
                required = ClassId.MENTAL_DOMINATOR;
            } else if (ParasiteSavedData.get(server).ownerOf(attacker.getUUID()) != null) {
                id = ParasiteSavedData.get(server).ownerOf(attacker.getUUID());
                required = ClassId.PARASITE_MORPHER;
            } else if (attacker instanceof TamableAnimal tame) {
                id = tame.getOwnerUUID();
            }
        }
        if (id == null) return null;
        ServerPlayer owner = server.getPlayerList().getPlayer(id);
        if (owner == null || !owner.isAlive() || owner.level() != attacker.level()) return null;
        if (required != null && ClassProfileSavedData.get(server).profile(id)
                .currentClass().filter(required::equals).isEmpty()) return null;
        return owner;
    }

    public static void onBlockPlace(BlockEvent.EntityPlaceEvent event){
        if(event.isCanceled()||!(event.getLevel() instanceof net.minecraft.server.level.ServerLevel level))return;
        var data=PlacedRewardBlockData.get(level.getServer());
        if(event instanceof BlockEvent.EntityMultiPlaceEvent multi){
            for(var snapshot:multi.getReplacedBlockSnapshots())recordPlaced(level,data,snapshot.getPos());
        }else recordPlaced(level,data,event.getPos());
    }
    static String blockKey(net.minecraft.server.level.ServerLevel level,net.minecraft.core.BlockPos pos){
        return level.dimension().location()+":"+pos.asLong();
    }
    static boolean rewardBlock(BlockState state){return mineReward(state)>0;}
    private static void recordPlaced(net.minecraft.server.level.ServerLevel level,PlacedRewardBlockData data,net.minecraft.core.BlockPos pos){
        String key=blockKey(level,pos);
        if(rewardBlock(level.getBlockState(pos)))data.mark(key);else data.take(key);
    }
    public static void onBlockBreak(BlockEvent.BreakEvent event) {
        if (event.isCanceled() || !(event.getPlayer() instanceof ServerPlayer player) || player.getServer()==null) return;
        var level = player.serverLevel();
        ensureMiningServer(player.getServer());
        String key = blockKey(level, event.getPos());
        boolean placed = PlacedRewardBlockData.get(player.getServer()).contains(key);
        if (!placed && !rewardBlock(event.getState())) return;
        ClassId job = eligible(player) ? ClassProfileSavedData.get(player.getServer())
                .profile(player.getUUID()).currentClass().orElse(null) : null;
        PENDING_MINES.put(key, new PendingMine(level,event.getPos().immutable(),event.getState(),
                player.getUUID(),job,placed));
    }

    /** BreakEvent is pre-mutation. Confirm removal before consuming provenance or awarding XP. */
    static void finishMines(MinecraftServer server) {
        ensureMiningServer(server);
        var placedData = PlacedRewardBlockData.get(server);
        for (var entry : PENDING_MINES.entrySet()) {
            var mine = entry.getValue();
            if (!mine.level().hasChunkAt(mine.pos())) continue;
            BlockState actual = mine.level().getBlockState(mine.pos());
            // Same-position replacement with a reward block is conservatively not a confirmed break.
            if (!confirmedRewardRemoval(mine.original(), actual)) continue;
            String key = entry.getKey();
            if (mine.placed() || placedData.contains(key)) {
                placedData.take(key);
                continue;
            }
            ServerPlayer player = server.getPlayerList().getPlayer(mine.player());
            if (player == null || !eligible(player) || mine.job() == null) continue;
            int amount = mineReward(mine.original());
            if (amount <= 0) continue;
            long now = server.overworld().getGameTime();
            LinkedHashMap<String, Long> recent = MINED_POSITIONS.computeIfAbsent(player.getUUID(),
                    ignored -> new LinkedHashMap<>(32, .75f, true) {
                        @Override protected boolean removeEldestEntry(Map.Entry<String, Long> eldest) {
                            return size() > MAX_RECENT_MINES;
                        }
                    });
            Long previous = recent.get(key);
            if (previous != null && now >= previous && now - previous < REPEAT_MINE_TICKS) continue;
            recent.put(key, now);
            awardForClass(player, mine.job(), amount);
        }
        PENDING_MINES.clear();
    }

    static boolean confirmedRewardRemoval(BlockState original, BlockState actual) {
        return !original.equals(actual) && !rewardBlock(actual);
    }

    private static int mineReward(BlockState state) {
        if (state.is(Blocks.ANCIENT_DEBRIS)) return 450;
        if (state.is(BlockTags.DIAMOND_ORES) || state.is(BlockTags.EMERALD_ORES)) return 220;
        if (state.is(BlockTags.GOLD_ORES) || state.is(BlockTags.REDSTONE_ORES)
                || state.is(BlockTags.LAPIS_ORES)) return 95;
        if (state.is(BlockTags.IRON_ORES) || state.is(BlockTags.COPPER_ORES)) return 65;
        if (state.is(BlockTags.COAL_ORES) || state.is(Blocks.NETHER_QUARTZ_ORE)) return 40;
        if (state.is(BlockTags.LOGS)) return 7;
        return 0;
    }

    public static void onItemCrafted(PlayerEvent.ItemCraftedEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || event.getCrafting().isEmpty()) return;
        var item = BuiltInRegistries.ITEM.getKey(event.getCrafting().getItem());
        String path = item.getPath();
        long reward = (path.contains("pickaxe") || path.contains("sword") || path.contains("axe")
                || path.contains("helmet") || path.contains("chestplate")
                || path.contains("leggings") || path.contains("boots")
                || item.getNamespace().equals("anomalousclasses")) ? 350L : 100L;
        awardFirst(player, "craft:" + item, reward);
    }

    public static void onAdvancementEarned(AdvancementEvent.AdvancementEarnEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        var id = event.getAdvancement().id();
        if (id.getPath().startsWith("recipes/")) return;
        long reward = id.getNamespace().equals("minecraft") ? 1_200L : 850L;
        awardFirst(player, "advancement:" + id, reward);
    }

    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.tickCount % 200 != 0
                || !eligible(player)) return;
        String dimension = player.serverLevel().dimension().location().toString();
        player.serverLevel().getBiome(player.blockPosition()).unwrapKey().ifPresent(biome -> {
            String biomeKey = "biome:" + dimension + ":" + biome.location();
            ClassProfileSavedData data = ClassProfileSavedData.get(player.getServer());
            PlayerClassProfile profile = data.profile(player.getUUID());
            if (profile.currentClass().isEmpty()) return;
            // The login/spawn position is the starting point, not a new discovery.
            if (profile.rpgMilestones().stream().noneMatch(key -> key.startsWith("biome:"))) {
                profile.recordRpgMilestone("dimension:" + dimension);
                profile.recordRpgMilestone(biomeKey);
                data.setDirty();
                return;
            }
            awardFirst(player, "dimension:" + dimension, 800L);
            awardFirst(player, biomeKey, 600L);
        });
        if(player.tickCount%200==0)discoverStructures(player);
    }
    private static void discoverStructures(ServerPlayer player){
        var level=player.serverLevel();var pos=player.blockPosition();
        var chunk=level.getChunkSource().getChunkNow(pos.getX()>>4,pos.getZ()>>4);
        if(chunk==null)return;
        var registry=level.registryAccess().registryOrThrow(net.minecraft.core.registries.Registries.STRUCTURE);
        for(var entry:chunk.getAllReferences().entrySet()){
            var id=registry.getKey(entry.getKey());if(id==null)continue;
            for(long packed:entry.getValue()){
                var origin=new net.minecraft.world.level.ChunkPos(packed);
                var loaded=level.getChunkSource().getChunkNow(origin.x,origin.z);
                if(loaded==null)continue; // No structure search or chunk forcing.
                var start=loaded.getStartForStructure(entry.getKey());
                if(start!=null&&start.isValid()&&level.structureManager().structureHasPieceAt(pos,start)){
                    String key="structure:"+level.dimension().location()+":"+id+":"+packed;
                    awardFirst(player,key,450L); // Existing P30 introductory discovery candidate, not final tuning.
                }
            }
        }
    }

    public static void onLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        MINED_POSITIONS.remove(event.getEntity().getUUID());
    }

    private static boolean eligible(ServerPlayer player) {
        return player.getServer() != null && !player.isCreative() && !player.isSpectator()
                && player.isAlive();
    }
}
