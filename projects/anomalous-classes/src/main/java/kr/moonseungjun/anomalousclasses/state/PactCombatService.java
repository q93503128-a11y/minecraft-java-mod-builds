package kr.moonseungjun.anomalousclasses.state;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kr.moonseungjun.anomalousclasses.entity.PuppetEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

/** First four patrons: their combat identities work without any extra contract. */
public final class PactCombatService {
    private static MinecraftServer activeServer;
    private static final Map<UUID, Battle> BATTLES = new HashMap<>();
    private record TimedHit(LivingEntity target, long due) {}
    private record Ward(UUID owner, UUID protectedId, long until, double cap) {}
    private static final class Battle {
        int page;
        String lastActivePatron;
        long lastActiveTick = -1L, wovenUntil, wovenReadyAt;
        long starredUntil, stepUntil, guardianUntil, bulwarkUntil, lastGuard, lastBulwark;
        long emberUntil, lastEmberHeal, lastIsaelAnswer;
        long lastWardFaith=-1000L;
        int urgenStrikes;
        long urgenComboUntil;
        Vec3 lastStrikePosition;
        final PactPassiveRules.ExtraHitCooldowns recentExtras = new PactPassiveRules.ExtraHitCooldowns();
        final Map<UUID, TimedHit> burning = new HashMap<>();
        final Map<UUID, Long> marks = new HashMap<>();
        Ward ward;
    }
    private PactCombatService() {}
    private static Battle battle(ServerPlayer player) {
        if (activeServer != player.getServer()) {
            BATTLES.clear();
            activeServer = player.getServer();
        }
        return BATTLES.computeIfAbsent(player.getUUID(), key -> new Battle());
    }
    private static boolean owned(ServerPlayer player, String patron) {
        return PactService.isPact(player) && PactSavedData.get(player.getServer())
                .player(player.getUUID()).has(patron);
    }
    static boolean enemy(ServerPlayer player, LivingEntity entity) {
        return entity instanceof Mob && entity instanceof Enemy
                && !(entity instanceof PuppetEntity)
                && MentalDominatorService.isValidCombatTarget(player, entity)
                && ParasiteSavedData.get(player.getServer()).ownerOf(entity.getUUID()) == null;
    }
    static boolean combatTarget(ServerPlayer player,LivingEntity entity){
        return entity instanceof ServerPlayer ? ClassCombatAuthority.canAttackPlayer(player,entity) : enemy(player,entity);
    }
    private static void tell(ServerPlayer player, String key, Object... args) {
        player.displayClientMessage(Component.translatable(key,args),true);
    }
    private record Slot(PactCatalog.Patron patron, PactCatalog.Ability spell) {}
    private static List<Slot> slots(ServerPlayer player) {
        var state=PactSavedData.get(player.getServer()).player(player.getUUID());
        var assigned=state.abilitySlots();
        int length=assigned.keySet().stream().mapToInt(Integer::intValue).max().orElse(-1)+1;
        List<Slot> slots=new ArrayList<>(java.util.Collections.nCopies(length,null));
        for(var entry:assigned.entrySet()){
            String key=entry.getValue();int separator=key.indexOf(':');
            if(separator<1)continue;
            String patronId=key.substring(0,separator),spellId=key.substring(separator+1);
            var patron=PactCatalog.get(patronId);
            if(patron==null||!patron.enabled()||!state.has(patronId))continue;
            patron.abilities().stream().filter(a->a.id().equals(spellId)).findFirst()
                .ifPresent(a->slots.set(entry.getKey(),new Slot(patron,a)));
        }
        return slots;
    }
    public static net.minecraft.nbt.CompoundTag managementSlots(ServerPlayer player){
        var out=new net.minecraft.nbt.CompoundTag();var rows=new net.minecraft.nbt.ListTag();List<Slot> all=slots(player);
        int page=normalizePage(battle(player),all);
        out.putInt("page",page);out.putInt("pages",(all.size()+5)/6);
        for(int i=0;i<all.size();i++){
            var s=all.get(i);if(s==null)continue;
            var row=new net.minecraft.nbt.CompoundTag();row.putString("patron",s.patron().id());row.putString("ability",s.spell().id());
            row.putInt("page",i/6);row.putInt("slot",i%6);row.putInt("cooldownSeconds",s.spell().cooldownSeconds());
            row.putLong("readyAt",PactSavedData.get(player.getServer()).player(player.getUUID()).readyAt(s.patron().id()+":"+s.spell().id()));rows.add(row);
        }
        out.put("slots",rows);return out;
    }
    public static void input(ServerPlayer player, int action) {
        if (!PactService.isPact(player) || action < 0 || action > 6) return;
        Battle state = battle(player);
        List<Slot> all = slots(player);
        normalizePage(state,all);
        if (action == 6) {
            if (all.size() <= 6) return;
            int pages = (all.size()+5)/6;
            for(int i=0;i<pages;i++){
                state.page=(state.page+1)%pages;
                if(hasPage(all,state.page))break;
            }
            tell(player, "message.anomalousclasses.pact.page",state.page+1,pages);
            return;
        }
        int selected = state.page*6+action;
        if (selected >= all.size()) return;
        Slot slot=all.get(selected);
        if(slot==null)return;
        var patron=slot.patron();
        var spell=slot.spell();
        var cooldowns=PactSavedData.get(player.getServer());
        String key=patron.id()+":"+spell.id();
        long now=System.currentTimeMillis();
        long remain=cooldowns.player(player.getUUID()).readyAt(key)-now;
        if (remain>0) {
            tell(player,"message.anomalousclasses.pact.cooldown",(remain+999)/1000);return;
        }
        if (!cast(player,patron,spell)) return;
        var profile = ClassProfileSavedData.get(player.getServer()).profile(player.getUUID());
        long tick = player.getServer().getTickCount();
        state.lastActivePatron = patron.id();
        state.lastActiveTick = tick;
        int woven = PactPassiveRules.rank(profile, "woven_arms");
        if (woven > 0 && tick >= state.wovenReadyAt)
            state.wovenUntil = tick + PactPassiveRules.wovenWindow(woven);
        cooldowns.cooldown(player.getUUID(),key, now+PactPassiveRules.cooldownMillis(
                spell.cooldownSeconds(), PactPassiveRules.rank(profile, "ritual_cycle"), patron.tier()));
        tell(player,"message.anomalousclasses.pact.cast",
                Component.translatable("pact_ability.anomalousclasses."+spell.id()));
    }
    private static boolean hasPage(List<Slot> slots,int page){
        for(int i=page*6;i<Math.min(slots.size(),page*6+6);i++)if(slots.get(i)!=null)return true;
        return false;
    }
    private static int normalizePage(Battle state,List<Slot> slots){
        state.page=Math.clamp(state.page,0,Math.max(0,(slots.size()-1)/6));
        if(!hasPage(slots,state.page)){
            state.page=0;
            for(int i=0;i*6<slots.size();i++)if(hasPage(slots,i)){state.page=i;break;}
        }
        return state.page;
    }
    private static int depth(ServerPlayer owner, String patron) {
        PactSavedData.Bond bond=PactSavedData.get(owner.getServer())
                .player(owner.getUUID()).bond(patron);
        return bond==null ? 0 : bond.deepening();
    }
    static float power(ServerPlayer player, PactCatalog.Patron patron, double damage) {
        var data=PactSavedData.get(player.getServer()).player(player.getUUID());
        PactSavedData.Bond bond=data.bond(patron.id());
        if (bond==null || !PactService.isPact(player)) return 0;
        // Preserve existing patron relation/deepening on this proc path, but
        // never inherit the active-only focus or rank multipliers.
        return (float)Math.min(10000.0, passiveDamage(player, damage)
                * PactBlessingService.relationFactor(bond.relation())
                * PactBlessingService.deepeningFactor(patron,bond.deepening()));
    }
    /** Previously flat innate procs use only the new level factor, not active modifiers. */
    static float passiveDamage(ServerPlayer player, double base) {
        if (!PactService.isPact(player) || base <= 0 || !Double.isFinite(base)) return 0;
        var profile = ClassProfileSavedData.get(player.getServer()).profile(player.getUUID());
        return (float)Math.min(10000.0, base * PactPassiveRules.levelPower(
                profile.progress(ClassId.PACT_CASTER).level()));
    }
    /** Only explicit casts use active focus/rank/dual effects. */
    static float activePower(ServerPlayer player, PactCatalog.Patron patron, double base) {
        var profile = ClassProfileSavedData.get(player.getServer()).profile(player.getUUID());
        var bonds = PactSavedData.get(player.getServer()).player(player.getUUID());
        var bond = bonds.bond(patron.id());
        if (bond == null || !PactService.isPact(player)) return 0;
        Battle state = battle(player);
        long tick = player.getServer().getTickCount();
        int dual = PactPassiveRules.rank(profile, "dual_attunement");
        boolean linked = dual > 0 && state.lastActivePatron != null
                && !state.lastActivePatron.equals(patron.id()) && bonds.has(state.lastActivePatron)
                && state.lastActiveTick >= 0 && tick >= state.lastActiveTick
                && tick - state.lastActiveTick <= PactPassiveRules.dualWindow(dual);
        double relation = PactPassiveRules.relationPower(PactBlessingService.relationFactor(bond.relation()),
                PactPassiveRules.rank(profile, "relationship_resonance"));
        return (float)Math.min(10000.0, base * relation
                * PactPassiveRules.levelPower(profile.progress(ClassId.PACT_CASTER).level())
                * PactBlessingService.deepeningFactor(patron, bond.deepening())
                * PactBlessingService.focusFactor(profile)
                * PactPassiveRules.directFactor(PactPassiveRules.rank(profile, "power_condensation"))
                * PactPassiveRules.dualFactor(dual, linked));
    }
    static boolean activeImpact(ServerPlayer player, LivingEntity mob, PactCatalog.Patron patron, double damage) {
        return impactAmount(player, mob, activePower(player, patron, damage));
    }
    static boolean impactAmount(ServerPlayer player, LivingEntity mob, float amount) {
        if (!combatTarget(player,mob) || amount <= 0 || !Float.isFinite(amount)) return false;
        boolean landed = mob.hurt(player.damageSources().source(DamageTypes.MAGIC, player), amount);
        if (landed) CombatTracker.markOwnedCombat(player);
        return landed;
    }
    static LivingEntity aimed(ServerPlayer player,double reach) {
        Vec3 eye=player.getEyePosition();
        Vec3 end=eye.add(player.getLookAngle().scale(reach));
        BlockHitResult block=player.serverLevel().clip(new ClipContext(eye,end,
                ClipContext.Block.COLLIDER,ClipContext.Fluid.NONE,player));
        double blocked=block.getType()==HitResult.Type.BLOCK
                ? Math.sqrt(block.getLocation().distanceToSqr(eye)) : reach;
        LivingEntity best=null;
        double bestScore=Double.POSITIVE_INFINITY;
        for (LivingEntity candidate:player.serverLevel().getEntitiesOfClass(LivingEntity.class,
                player.getBoundingBox().inflate(reach),e->combatTarget(player,e))) {
            Vec3 relative=candidate.getEyePosition().subtract(eye);
            double distance=relative.length();
            if (distance<.01 || distance>reach || distance>blocked+.8) continue;
            double angle=relative.normalize().dot(player.getLookAngle());
            if (angle<.92 || !player.hasLineOfSight(candidate)) continue;
            double score=distance+(1-angle)*10;
            if (score<bestScore) {bestScore=score;best=candidate;}
        }
        return best;
    }
    static List<LivingEntity> cone(ServerPlayer player,double reach,double cosine,int maximum) {
        List<LivingEntity> out=new ArrayList<>();
        Vec3 eye=player.getEyePosition();
        Vec3 look=player.getLookAngle();
        for (LivingEntity mob:player.serverLevel().getEntitiesOfClass(LivingEntity.class,
                player.getBoundingBox().inflate(reach), e->combatTarget(player,e))) {
            Vec3 toward=mob.getEyePosition().subtract(eye);
            double length=toward.length();
            if (length<=reach && length>.1 && toward.normalize().dot(look)>=cosine
                    && player.hasLineOfSight(mob)) out.add(mob);
        }
        out.sort(java.util.Comparator.comparingDouble(player::distanceToSqr));
        if (out.size()>maximum) return out.subList(0,maximum);
        return out;
    }
    static boolean impact(ServerPlayer player,LivingEntity mob,PactCatalog.Patron patron,double damage) {
        if(!combatTarget(player,mob))return false;
        boolean landed=CombatHitReceipt.hurt(mob, player.damageSources().source(DamageTypes.MAGIC,player),
                power(player,patron,damage), true) > 0;
        if (landed) CombatTracker.markOwnedCombat(player);
        return landed;
    }
    /** Flat innate procs keep their existing level-only scaling and provenance. */
    static boolean passiveImpact(ServerPlayer player, LivingEntity victim, double base) {
        if (!combatTarget(player, victim)) return false;
        return CombatHitReceipt.hurt(victim, player.damageSources().source(DamageTypes.MAGIC, player),
                passiveDamage(player, base), true) > 0;
    }
    private static boolean cast(ServerPlayer owner,PactCatalog.Patron patron,PactCatalog.Ability ability) {
        String id=ability.id();
        Battle state=battle(owner);
        long now=owner.getServer().getTickCount();
        switch(id) {
            case "mark" -> {
                LivingEntity target=aimed(owner,16);
                if (target==null) return noTarget(owner);
                if (activeImpact(owner,target,patron,7))
                    state.marks.put(target.getUUID(),now+160+depth(owner,"isael")*30L);
                return true;
            }
            case "ward" -> {
                LivingEntity target=owner;
                // Self-protection is the default; friendly support is available from aim.
                var eye=owner.getEyePosition();
                for (var ally:owner.serverLevel().getEntitiesOfClass(LivingEntity.class,
                        owner.getBoundingBox().inflate(12),e->e!=owner&&e.isAlive())) {
                    if ((owner.isAlliedTo(ally) || ally instanceof AbstractVillager
                            || (ally instanceof TamableAnimal tame
                                && owner.getUUID().equals(tame.getOwnerUUID())))
                            && owner.getLookAngle().dot(ally.getEyePosition().subtract(eye).normalize())>.985
                            && owner.hasLineOfSight(ally)) {
                        target=ally; break;
                    }
                }
                state.ward=new Ward(owner.getUUID(),target.getUUID(),now+120,
                        activePower(owner,patron,10.0));
                return true;
            }
            case "ashen_strike" -> {
                LivingEntity target=aimed(owner,4);
                if (target==null) return noTarget(owner);
                float cost=Math.max(2F,owner.getMaxHealth()*.03F);
                if (owner.getHealth() <= cost+1F) {
                    tell(owner,"message.anomalousclasses.pact.need_health");return false;
                }
                owner.setHealth(owner.getHealth()-cost);
                boolean landed=activeImpact(owner,target,patron,12);
                if (landed) PactDeepeningService.record(owner,"velkan","ashen_strike_landed",target);
                int level=depth(owner,"velkan");
                int splash=level==2?4:3;
                for (LivingEntity other:owner.serverLevel().getEntitiesOfClass(LivingEntity.class,
                        target.getBoundingBox().inflate(splash),m->m!=target&&combatTarget(owner,m))) {
                    if (other.distanceToSqr(target)<=splash*splash)
                        activeImpact(owner,other,patron,5+level);
                }
                return true;
            }
            case "giants_fist" -> {
                LivingEntity target=aimed(owner,3.5);
                if (target==null) return noTarget(owner);
                if (activeImpact(owner,target,patron,10)) {
                    target.knockback(.7+.1*depth(owner,"urgen"),
                            owner.getX()-target.getX(),owner.getZ()-target.getZ());
                    state.urgenComboUntil=now+100;
                }
                return true;
            }
            case "ground_shatter" -> {
                List<LivingEntity> targets=cone(owner,6,.58,5);
                if (targets.isEmpty()) return noTarget(owner);
                int level=depth(owner,"urgen");
                double bonus=level==2 && state.urgenComboUntil>now ? 4 : 0;
                LivingEntity firstHit=null;
                for (LivingEntity target:targets)
                    if (activeImpact(owner,target,patron,9+bonus)) {
                        if(firstHit==null)firstHit=target;
                        target.knockback(.4,owner.getX()-target.getX(),owner.getZ()-target.getZ());
                    }
                if(firstHit!=null) {
                    PactDeepeningService.record(owner,"urgen","ground_shatter_landed",firstHit);
                    state.urgenComboUntil=0;
                }
                return true;
            }
            case "star_step" -> {
                Vec3 look=owner.getLookAngle();
                Vec3 eye=owner.getEyePosition();
                double reach=8+depth(owner,"ridna");
                BlockHitResult obstruction=owner.serverLevel().clip(new ClipContext(eye,eye.add(look.scale(reach)),
                        ClipContext.Block.COLLIDER,ClipContext.Fluid.NONE,owner));
                double limit=obstruction.getType()==HitResult.Type.BLOCK
                        ? Math.max(0,Math.sqrt(obstruction.getLocation().distanceToSqr(eye))-.65):reach;
                for (double distance=Math.min(reach,limit);distance>=1.0;distance-=.5) {
                    Vec3 destination=owner.position().add(look.scale(distance));
                    BlockPos block=BlockPos.containing(destination);
                    if (!owner.serverLevel().hasChunkAt(block)
                            || !owner.serverLevel().getWorldBorder().isWithinBounds(block)
                            || destination.y<owner.serverLevel().getMinBuildHeight()+1) continue;
                    AABB newBox=owner.getBoundingBox().move(destination.subtract(owner.position()));
                    if (!owner.serverLevel().noCollision(owner,newBox)) continue;
                    if (!owner.serverLevel().getBlockState(block.below()).isSolid()) continue;
                    owner.teleportTo(destination.x,destination.y,destination.z);
                    state.starredUntil=now+60+depth(owner,"ridna")*10L;
                    state.stepUntil=now+40;
                    return true;
                }
                tell(owner,"message.anomalousclasses.pact.no_space");return false;
            }
            case "starlight" -> {
                LivingEntity target=aimed(owner,15);
                if (target==null) return noTarget(owner);
                boolean chained=state.starredUntil>now;
                double bonus=chained ? 1.25+.1*depth(owner,"ridna"):1.0;
                if (activeImpact(owner,target,patron,9*bonus)) {
                    if(chained)PactDeepeningService.record(owner,"ridna","star_step_starlight_combo",target);
                    state.starredUntil=0;
                }
                return true;
            }
            default -> {
                if (patron.tier()==2) return PactTierTwoCombatService.cast(owner,patron,id);
                if (patron.tier()==3) return PactTierThreeCombatService.cast(owner,patron,id);
                if (patron.tier()==4) return PactTierFourCombatService.cast(owner,patron,id);
                return false;
            }
        }
    }
    private static boolean noTarget(ServerPlayer owner) {
        tell(owner,"message.anomalousclasses.pact.no_target");return false;
    }
    private static boolean wovenEligible(ServerPlayer owner, Battle combat, long now, int rank) {
        var weapon = owner.getMainHandItem();
        return rank > 0 && now < combat.wovenUntil && now >= combat.wovenReadyAt
                && (weapon.is(net.minecraft.tags.ItemTags.SWORDS)
                || weapon.is(net.minecraft.tags.ItemTags.AXES)
                || weapon.is(net.minecraft.world.item.Items.TRIDENT)
                || weapon.is(net.minecraft.world.item.Items.MACE));
    }
    private static void incoming(ServerPlayer player,LivingDamageEvent.Pre event) {
        if (!PactService.isPact(player)) return;
        Battle state=battle(player);
        long now=player.getServer().getTickCount();
        float value=event.getNewDamage();
        if (value<=0) return;
        var profile = ClassProfileSavedData.get(player.getServer()).profile(player.getUUID());
        if (PactSavedData.get(player.getServer()).player(player.getUUID()).count()>0
                && event.getSource().getEntity() instanceof Mob hostile && enemy(player,hostile)
                && !event.getSource().is(DamageTypeTags.BYPASSES_ARMOR))
            value *= (float)PactPassiveRules.resistanceFactor(PactPassiveRules.rank(profile,"crisis_resistance"));
        if (owned(player,"ridna") && event.getSource().is(DamageTypes.FALL)) value*=.7F;
        if (owned(player,"ridna") && state.stepUntil>now) value*=.85F;
        if (owned(player,"velkan") && event.getSource().is(DamageTypeTags.IS_FIRE)) value*=.8F;
        if (owned(player,"isael") && state.guardianUntil>now) {
            value*=.90F;state.guardianUntil=0;
        }
        if (owned(player,"urgen") && state.bulwarkUntil>now) {
            value*=.90F;state.bulwarkUntil=0;
        }
        event.setNewDamage(value);
    }
    public static void onDamagePre(LivingDamageEvent.Pre event) {
        if (event.getEntity() instanceof ServerPlayer player) incoming(player,event);
        if (event.getSource().getEntity() instanceof ServerPlayer attacker
                && event.getSource().is(DamageTypes.PLAYER_ATTACK)
                && PactService.isPact(attacker) && enemy(attacker,event.getEntity())) {
            Battle combat=battle(attacker);
            long now=attacker.getServer().getTickCount();
            double factor=1.0;
            var profile = ClassProfileSavedData.get(attacker.getServer()).profile(attacker.getUUID());
            int woven = PactPassiveRules.rank(profile,"woven_arms");
            if (event.getNewDamage() > 0 && wovenEligible(attacker, combat, now, woven)) {
                factor *= PactPassiveRules.wovenFactor(woven);
            }
            if (owned(attacker,"velkan") && combat.emberUntil>now) factor*=1.1;
            if (owned(attacker,"isael") && combat.marks.getOrDefault(
                    event.getEntity().getUUID(),0L)>now) factor*=1.2;
            event.setNewDamage((float)Math.min(10000,event.getNewDamage()*factor));
        }
        if (event.getEntity().level().isClientSide()
                || event.getEntity().level().getServer()==null || event.getNewDamage()<=0) return;
        MinecraftServer server=event.getEntity().level().getServer();
        long now=server.getTickCount();
        for (var pair:BATTLES.entrySet()) {
            ServerPlayer owner=server.getPlayerList().getPlayer(pair.getKey());
            if (owner==null||!owned(owner,"isael") || owner.level()!=event.getEntity().level()) continue;
            Battle state=pair.getValue();
            Ward ward=state.ward;
            if (ward==null||ward.until()<=now||!ward.protectedId().equals(event.getEntity().getUUID()))
                continue;
            var source=event.getSource().getEntity();
            if (source==owner || source!=null&&owner.isAlliedTo(source)) continue;
            float before=event.getNewDamage();
            float reduction=(float)PactPassiveRules.wardReduction(before,
                    .35 + .05 * depth(owner,"isael"), ward.cap());
            if (reduction<=0) continue;
            event.setNewDamage(Math.max(0,before-reduction));
            state.ward=null;
            state.lastIsaelAnswer=now+120;
            if(source instanceof Mob aggressor && enemy(owner,aggressor))
                PactDeepeningService.record(owner,"isael","protected_from_hostile",aggressor);
            if(event.getEntity() instanceof AbstractVillager
                    && source instanceof Mob aggressor && enemy(owner,aggressor)
                    && now-state.lastWardFaith>=600) {
                state.lastWardFaith=now;
                PactSavedData saved=PactSavedData.get(server);
                PactSavedData.Bond bond=saved.player(owner.getUUID()).bond("isael");
                if(bond!=null && bond.vowConflict()) {
                    int progress=saved.protectVillagerForIsael(
                            owner.getUUID(),aggressor.getUUID());
                    if(progress>0) {
                        tell(owner,progress>=PactSavedData.ISAEL_RESTITUTION_GOAL
                                ? "message.anomalousclasses.pact.vow_restituted"
                                : "message.anomalousclasses.pact.vow_restitution_progress",
                                progress,PactSavedData.ISAEL_RESTITUTION_GOAL);
                        PactBlessingService.apply(owner);
                    }
                } else if(saved.faithfulDefense(owner.getUUID(),aggressor.getUUID())) {
                    PactBlessingService.apply(owner);
                }
            }
            break;
        }
    }
    public static void onDamagePost(LivingDamageEvent.Post event) {
        if (event.getNewDamage() <= 0 || !Float.isFinite(event.getNewDamage())
                || event.getEntity().level().isClientSide() || event.getEntity().level().getServer()==null) return;
        MinecraftServer server=event.getEntity().level().getServer();
        long now=server.getTickCount();
        if (event.getEntity() instanceof ServerPlayer victim && PactService.isPact(victim)) {
            Battle state=battle(victim);
            if (owned(victim,"isael") && (state.lastGuard==0 || now>=state.lastGuard+360)) {
                state.guardianUntil=now+60;state.lastGuard=now;
            }
            if (owned(victim,"urgen") && (state.lastBulwark==0 || now>=state.lastBulwark+360)) {
                state.bulwarkUntil=now+60;state.lastBulwark=now;
            }
        }
        if (CombatHitReceipt.isSecondary(event)
                || !(event.getSource().getEntity() instanceof ServerPlayer owner)
                || !event.getSource().is(DamageTypes.PLAYER_ATTACK)
                || !PactService.isPact(owner) || !enemy(owner,event.getEntity())) return;
        Battle state=battle(owner);
        int woven = PactPassiveRules.rank(ClassProfileSavedData.get(server).profile(owner.getUUID()), "woven_arms");
        if (wovenEligible(owner, state, now, woven)) {
            state.wovenUntil=0;
            state.wovenReadyAt=now+PactPassiveRules.WOVEN_REUSE_TICKS;
        }
        LivingEntity target=event.getEntity();
        if (owned(owner,"isael")) {
            if (state.recentExtras.tryUse("isael",target.getUUID(),now,60)) {
                passiveImpact(owner,target,2);
                if (state.lastIsaelAnswer>now) {
                    passiveImpact(owner,target,3);
                    state.lastIsaelAnswer=0;
                }
            }
        }
        if (owned(owner,"velkan")) {
            if (state.recentExtras.tryUse("velkan",target.getUUID(),now,80))
                state.burning.put(target.getUUID(),new TimedHit(target,now+40));
            state.emberUntil=now+120;
            if (now-state.lastEmberHeal>100 && owner.getHealth()<owner.getMaxHealth()) {
                owner.heal(1.0F);state.lastEmberHeal=now;
            }
        }
        if (owned(owner,"urgen")) {
            state.urgenStrikes++;
            if (state.urgenStrikes>=3 && state.recentExtras.tryUse("urgen",owner.getUUID(),now,100)) {
                state.urgenStrikes=0;
                passiveImpact(owner,target,3);
            }
        }
        if (owned(owner,"ridna")) {
            Vec3 position=owner.position();
            if (state.lastStrikePosition==null) state.lastStrikePosition=position;
            else if (state.lastStrikePosition.distanceToSqr(position)>1) {
                if (state.recentExtras.tryUse("ridna",owner.getUUID(),now,120))
                    passiveImpact(owner,target,2);
                state.lastStrikePosition=position;
            }
        }
    }
    public static void onDeath(LivingDeathEvent event) {
        if (event.isCanceled() || !(event.getSource().getEntity() instanceof ServerPlayer player)
                || !PactService.isPact(player) || player.isCreative()) return;
        boolean isael = owned(player, "isael");
        boolean sevenwing = owned(player, "sevenwing");
        if (!isael && !sevenwing) return;
        // No blanket moral judgment on hostile mobs, player fights, or
        // a golem actually attacking its killer.
        if (!(event.getEntity() instanceof AbstractVillager)
                && !(event.getEntity() instanceof IronGolem golem && golem.getTarget() != player))
            return;
        PactSavedData saved = PactSavedData.get(player.getServer());
        if (!saved.recordInnocentSlaying(player.getUUID(), event.getEntity().getUUID())) return;
        // Reuse the existing Isael -6 consequence. The Sevenwing verdict
        // covenant already explicitly forbids harming innocent villagers.
        if (isael) {
            saved.relation(player.getUUID(), "isael", -6);
            tell(player, "message.anomalousclasses.pact.isael_breach");
        }
        if (sevenwing) {
            saved.relation(player.getUUID(), "sevenwing", -6);
            tell(player, "message.anomalousclasses.pact.sevenwing_breach");
        }
        PactBlessingService.apply(player);
    }
    public static void tick(ServerTickEvent.Post event) {
        MinecraftServer server=event.getServer();
        if (activeServer!=server) {BATTLES.clear();activeServer=server;}
        long now=server.getTickCount();
        var owners=BATTLES.entrySet().iterator();
        while (owners.hasNext()) {
            var pair=owners.next();
            ServerPlayer player=server.getPlayerList().getPlayer(pair.getKey());
            if (player==null||!PactService.isPact(player)) {owners.remove();continue;}
            Battle state=pair.getValue();
            state.marks.entrySet().removeIf(e->e.getValue()<=now);
            state.burning.entrySet().removeIf(entry->{
                TimedHit burn=entry.getValue();
                if (now<burn.due()) return false;
                if (owned(player,"velkan") && burn.target().isAlive()&&burn.target().level()==player.level()
                        &&enemy(player,burn.target())) {
                    passiveImpact(player,burn.target(),2);
                }
                return true;
            });
            state.recentExtras.prune(now);
            if (state.ward!=null && state.ward.until()<=now) state.ward=null;
        }
    }
    public static void removeBond(ServerPlayer owner,String patron) {
        // Active marks, wards, page selection and ambient triggers must not survive release.
        BATTLES.remove(owner.getUUID());
        PactTierTwoCombatService.clear(owner);
        PactTierThreeCombatService.clear(owner);
        PactTierFourCombatService.clear(owner);
        PactDeepeningService.clear(owner);
        PactTrialService.clear(owner);
    }
    public static void clear(ServerPlayer player) {
        BATTLES.remove(player.getUUID());
        PactTierTwoCombatService.clear(player);
        PactTierThreeCombatService.clear(player);
        PactTierFourCombatService.clear(player);
        PactDeepeningService.clear(player);
        PactTrialService.clear(player);
    }
    public static void onLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        BATTLES.remove(event.getEntity().getUUID());
        if (event.getEntity() instanceof ServerPlayer player) {
            PactTierTwoCombatService.clear(player);
            PactTierThreeCombatService.clear(player);
            PactTierFourCombatService.clear(player);
            PactDeepeningService.clear(player);
            PactTrialService.clear(player);
        }
    }
    public static void onDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        BATTLES.remove(event.getEntity().getUUID());
        if (event.getEntity() instanceof ServerPlayer player) {
            PactTierTwoCombatService.clear(player);
            PactTierThreeCombatService.clear(player);
            PactTierFourCombatService.clear(player);
            PactDeepeningService.clear(player);
            PactTrialService.clear(player);
            PactService.expire(player);
        }
    }
    public static void onPlayerDeath(LivingDeathEvent event) {
        if (event.getEntity() instanceof ServerPlayer owner) {
            BATTLES.remove(owner.getUUID());
            PactTierTwoCombatService.clear(owner);
            PactTierThreeCombatService.clear(owner);
            PactTierFourCombatService.clear(owner);
            PactDeepeningService.clear(owner);
            PactTrialService.clear(owner);
            PactService.expire(owner);
        }
    }
}
