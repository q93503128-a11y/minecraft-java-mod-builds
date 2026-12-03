package kr.moonseungjun.anomalousclasses.state;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kr.moonseungjun.anomalousclasses.AnomalousClasses;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

/**
 * Mental Dominator direct skills. All costs, targeting, ownership, timers, and
 * damage execute on the logical server. Status and modifiers never duplicate mobs.
 */
public final class MentalDominatorCombatService {
    private static final String STUN_TAG = "anomalousclasses_mental_stun";
    private static final ResourceLocation SPEED_BOOST = ResourceLocation.fromNamespaceAndPath(
            AnomalousClasses.MOD_ID, "mental_overload_speed");

    public static final int SHOCK = 0, SUGGESTION = 1, OVERLOAD = 2, CONTAINMENT = 3;
    private enum Spell {
        SHOCK, SUGGESTION, OVERLOAD, CONTAINMENT;
        static Spell of(int value) { return value >= 0 && value < values().length ? values()[value] : null; }
    }
    private record Stun(Mob mob,UUID owner,long expires,boolean slowAfter){}
    private record Slow(Mob mob,UUID owner,long expires){}
    private record PlayerControl(ServerPlayer target,UUID owner,long expires){}
    private static final Map<UUID,PlayerControl> PLAYER_CONTROL=new HashMap<>();
    private static final ResourceLocation PLAYER_SLOW=ResourceLocation.fromNamespaceAndPath(AnomalousClasses.MOD_ID,"mental_player_control");
    private static final ResourceLocation SLOW=ResourceLocation.fromNamespaceAndPath(AnomalousClasses.MOD_ID,"mental_containment_slow");
    private static final Map<UUID,Slow> SLOWS=new HashMap<>();
    private static final Map<Link,Long> CONTAINMENT_OPENINGS=new HashMap<>();
    private record Overload(Mob mob, UUID owner, long expires, double share, int rank) {}
    private record Link(UUID owner, UUID target) {}
    private record Echo(UUID target, long expires) {}

    private static final Map<UUID, Stun> STUNS = new HashMap<>();
    private static final Map<UUID, Overload> OVERLOADS = new HashMap<>();
    private static final Map<UUID, Echo> ECHOES = new HashMap<>();
    private static final Map<Link, Long> SUGGESTION_WEAKNESS = new HashMap<>();
    private static final Map<Link, Long> SUGGESTION_OPENING = new HashMap<>();
    private static MinecraftServer activeServer;
    private static long now;

    private MentalDominatorCombatService() {}

    public static void use(ServerPlayer player, int ability) {
        if (player.getServer() == null || !player.isAlive() || !MentalDominatorService.isMental(player)) return;
        Spell spell = Spell.of(ability);
        if (spell == null) return;
        PlayerClassProfile profile = ClassProfileSavedData.get(player.getServer()).profile(player.getUUID());
        boolean linkedShock = spell == Spell.SHOCK
                && MentalDominatorRules.passiveRanks(profile, "shock_echo") >= 10
                && MentalDominatorService.sameChannelTarget(player, MentalDominatorService.findAimedMob(player));
        if (MentalDominatorService.isChanneling(player) && !linkedShock) {
            tell(player, "message.anomalousclasses.mental_spell.channeling");
            return;
        }
        long worldTime=player.getServer().overworld().getGameTime();
        var savedTimers=MentalDominatorSavedData.get(player.getServer());
        long ready=savedTimers.player(player.getUUID()).spellReady(spell.ordinal());
        if (worldTime < ready) {
            player.displayClientMessage(Component.translatable("message.anomalousclasses.mental_spell.cooldown",
                    (ready - worldTime + 19) / 20), true);
            return;
        }

        MentalDominatorConfig cfg = MentalDominatorConfig.VALUES;
        double cost = switch (spell) {
            case SHOCK -> MentalDominatorConfig.value(cfg.shockCost);
            case SUGGESTION -> MentalDominatorConfig.value(cfg.suggestionCost);
            case OVERLOAD -> MentalDominatorConfig.value(cfg.overloadCost);
            case CONTAINMENT -> MentalDominatorConfig.value(cfg.containmentCost);
        };
        if (!MentalDominatorService.hasPsyche(player, cost)) {
            tell(player, "message.anomalousclasses.mental.insufficient_psyche");
            return;
        }

        Mob aimed = spell == Spell.CONTAINMENT ? null : MentalDominatorService.findAimedMob(player);
        ServerPlayer aimedPlayer=spell==Spell.SHOCK&&!linkedShock?aimedPlayer(player,aimed):null;
        if (spell != Spell.CONTAINMENT && aimedPlayer==null && (aimed == null || !aimed.isAlive())) {
            tell(player, "message.anomalousclasses.mental.no_target");
            return;
        }
        MentalDominatorSavedData data = MentalDominatorSavedData.get(player.getServer());
        if (spell == Spell.OVERLOAD) {
            MentalDominatorSavedData.ControlledRecord owned = data.controlled(aimed.getUUID());
            if (owned == null || !owned.ownerId().equals(player.getUUID())
                    || owned.linkState() != MentalDominatorSavedData.LinkState.ACTIVE
                    || OVERLOADS.containsKey(aimed.getUUID())) {
                tell(player, "message.anomalousclasses.mental_spell.need_controlled");
                return;
            }
        } else if (aimedPlayer==null && aimed != null && !MentalDominatorService.isValidCombatTarget(player, aimed)) {
            tell(player, "message.anomalousclasses.mental_spell.invalid_target");
            return;
        }

        List<Mob> affected = List.of();
        List<ServerPlayer> affectedPlayers=List.of();
        if (spell == Spell.CONTAINMENT) {
            double radius = MentalDominatorConfig.value(cfg.containmentRadius)
                    + 0.12 * MentalDominatorRules.passiveRanks(profile, "containment_expansion");
            affected = player.serverLevel().getEntitiesOfClass(Mob.class, player.getBoundingBox().inflate(radius),
                    target -> target.isAlive() && !target.isNoAi()
                            && target.distanceToSqr(player) <= radius * radius
                            && MentalDominatorService.isValidCombatTarget(player, target));
            affectedPlayers=player.serverLevel().getEntitiesOfClass(ServerPlayer.class,player.getBoundingBox().inflate(radius),
                target->target.distanceToSqr(player)<=radius*radius&&ClassCombatAuthority.canAttackPlayer(player,target));
            if (affected.isEmpty()&&affectedPlayers.isEmpty()) {
                tell(player, "message.anomalousclasses.mental_spell.no_targets");
                return;
            }
        }
        // All invalid and empty-target requests return before the server spends anything.
        if (!MentalDominatorService.spendPsyche(player, cost, linkedShock)) {
            tell(player, "message.anomalousclasses.mental.insufficient_psyche");
            return;
        }
        int level = profile.progress(ClassId.MENTAL_DOMINATOR).level();
        int cooldown = switch (spell) {
            case SHOCK -> MentalDominatorConfig.value(cfg.shockCooldown);
            case SUGGESTION -> MentalDominatorConfig.value(cfg.suggestionCooldown);
            case OVERLOAD -> MentalDominatorConfig.value(cfg.overloadCooldown);
            case CONTAINMENT -> MentalDominatorConfig.value(cfg.containmentCooldown);
        };
        savedTimers.player(player.getUUID()).setSpellReady(spell.ordinal(),worldTime+cooldown);
        savedTimers.changed();
        ServerLevel world = player.serverLevel();
        switch (spell) {
            case SHOCK -> {
                float damage = (float) Math.min(150.0, MentalDominatorConfig.value(cfg.shockDamage)
                        * (1.0 + 0.035 * (Math.max(1, level) - 1)));
                LivingEntity target=aimedPlayer!=null?aimedPlayer:aimed;
                boolean landed=target.hurt(player.damageSources().playerAttack(player),damage);
                if(landed&&target.isAlive()){
                    if(target instanceof Mob mob){stun(player,mob,12,false);ECHOES.put(player.getUUID(),new Echo(mob.getUUID(),now+80));}
                    else if(target instanceof ServerPlayer opponent)controlPlayer(player,opponent,12);
                }
                particles(world,target,ParticleTypes.ENCHANTED_HIT,22);
                tell(player, "message.anomalousclasses.mental_spell.shock");
            }
            case SUGGESTION -> {
                double attack = MentalDominatorRules.threat(aimed).attackDamage();
                float base = (float) Math.max(3.0, Math.min(200.0, attack * 1.5 + 3.0));
                float damage = (float) (base * (1.0 + 0.01 * Math.min(25,
                        MentalDominatorRules.passiveRanks(profile, "suggestion_depth"))));
                int rank = MentalDominatorRules.passiveRanks(profile, "suggestion_depth");
                if (aimed.hurt(aimed.damageSources().mobAttack(aimed), damage) && aimed.isAlive()) {
                    Link link = new Link(player.getUUID(), aimed.getUUID());
                    if (rank >= 10) SUGGESTION_WEAKNESS.put(link, now + 40);
                    if (rank >= 20) MentalDominatorService.addSuggestionProgress(player, aimed);
                    if (rank >= 25) SUGGESTION_OPENING.put(link, now + 80);
                }
                particles(world, aimed, ParticleTypes.WITCH, 32);
                tell(player, "message.anomalousclasses.mental_spell.suggestion");
            }
            case OVERLOAD -> {
                int ticks = MentalDominatorConfig.value(cfg.overloadDuration)
                        + (int) Math.round(2.4 * MentalDominatorRules.passiveRanks(profile, "overload_duration"));
                int rank = MentalDominatorRules.passiveRanks(profile, "overload_duration");
                overload(player, aimed, ticks, 1.0, rank);
                if (rank >= 25) {
                    world.getEntitiesOfClass(Mob.class, aimed.getBoundingBox().inflate(8),
                            mob -> mob != aimed && mob.isAlive() && mob.distanceToSqr(aimed) <= 64
                                    && !OVERLOADS.containsKey(mob.getUUID()) && ownsActive(data, player, mob))
                        .stream().sorted(java.util.Comparator.comparingDouble(mob -> mob.distanceToSqr(aimed)))
                        .limit(2).forEach(mob -> overload(player, mob, ticks, .25, 0));
                }
                particles(world, aimed, ParticleTypes.END_ROD, 38);
                tell(player, "message.anomalousclasses.mental_spell.overload");
            }
            case CONTAINMENT -> {
                for (Mob mob : affected) {
                    double threat = MentalDominatorRules.threat(mob).score();
                    int ticks = Math.max(6, (int) Math.round(
                            MentalDominatorConfig.value(cfg.containmentDuration)
                                    / (1.0 + Math.sqrt(threat) / 12.0)));
                    int rank=MentalDominatorRules.passiveRanks(profile,"containment_expansion");
                    stun(player,mob,ticks,rank>=10);
                    if(rank>=20)CONTAINMENT_OPENINGS.put(new Link(player.getUUID(),mob.getUUID()),now+ticks+80);
                    particles(world, mob, ParticleTypes.PORTAL, 9);
                }
                for(ServerPlayer opponent:affectedPlayers)controlPlayer(player,opponent,Math.min(40,MentalDominatorConfig.value(cfg.containmentDuration)));
                world.sendParticles(ParticleTypes.ENCHANT, player.getX(), player.getY() + 1.0,
                        player.getZ(), 60, 2.3, 0.8, 2.3, 0.1);
                tell(player, "message.anomalousclasses.mental_spell.containment");
            }
        }
        world.playSound(null, player.blockPosition(), SoundEvents.AMETHYST_BLOCK_CHIME,
                SoundSource.PLAYERS, 1.0F, spell == Spell.CONTAINMENT ? 0.65F : 1.2F);
    }

    private static ServerPlayer aimedPlayer(ServerPlayer owner,Mob existing){
        double range=MentalDominatorConfig.value(MentalDominatorConfig.VALUES.maxCaptureRange);
        Vec3 start=owner.getEyePosition(),end=start.add(owner.getLookAngle().scale(range));
        var block=owner.serverLevel().clip(new ClipContext(start,end,ClipContext.Block.COLLIDER,ClipContext.Fluid.NONE,owner));
        double best=block.getType()==HitResult.Type.MISS?range*range:start.distanceToSqr(block.getLocation());
        if(existing!=null){var hit=existing.getBoundingBox().inflate(.3).clip(start,end);if(hit.isPresent())best=Math.min(best,start.distanceToSqr(hit.get()));}
        ServerPlayer selected=null;
        for(ServerPlayer target:owner.serverLevel().getEntitiesOfClass(ServerPlayer.class,owner.getBoundingBox().expandTowards(owner.getLookAngle().scale(range)).inflate(1),p->p!=owner&&p.isAlive()&&p.isPickable())){
            var hit=target.getBoundingBox().inflate(.3).clip(start,end);if(hit.isEmpty())continue;
            double distance=start.distanceToSqr(hit.get());if(distance<best){best=distance;selected=target;}
        }
        return ClassCombatAuthority.canAttackPlayer(owner,selected)?selected:null;
    }
    private static void controlPlayer(ServerPlayer owner,ServerPlayer target,int duration){
        if(!ClassCombatAuthority.canAttackPlayer(owner,target))return;
        var speed=target.getAttribute(Attributes.MOVEMENT_SPEED);if(speed==null)return;
        speed.removeModifier(PLAYER_SLOW);speed.addTransientModifier(new AttributeModifier(PLAYER_SLOW,-.8,AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
        PLAYER_CONTROL.put(target.getUUID(),new PlayerControl(target,owner.getUUID(),now+Math.max(1,duration)));
        CombatTracker.markOwnedCombat(owner);CombatTracker.markOwnedCombat(target);
    }
    private static void clearPlayerControl(ServerPlayer target){var speed=target.getAttribute(Attributes.MOVEMENT_SPEED);if(speed!=null)speed.removeModifier(PLAYER_SLOW);}
    static void clearOwner(ServerPlayer player){
        UUID id=player.getUUID();
        STUNS.entrySet().removeIf(e->{if(!e.getValue().owner().equals(id))return false;clearStun(e.getValue().mob());return true;});
        SLOWS.entrySet().removeIf(e->{if(!e.getValue().owner().equals(id))return false;clearSlow(e.getValue().mob());return true;});
        OVERLOADS.entrySet().removeIf(e->{if(!e.getValue().owner().equals(id))return false;clearOverload(e.getValue().mob());return true;});
        PLAYER_CONTROL.entrySet().removeIf(e->{var c=e.getValue();if(!c.owner().equals(id)&&!e.getKey().equals(id))return false;clearPlayerControl(c.target());return true;});
        ECHOES.remove(id);SUGGESTION_WEAKNESS.keySet().removeIf(k->k.owner().equals(id));SUGGESTION_OPENING.keySet().removeIf(k->k.owner().equals(id));CONTAINMENT_OPENINGS.keySet().removeIf(k->k.owner().equals(id));
    }
    public static double echoMultiplier(ServerPlayer owner, Mob target, PlayerClassProfile profile) {
        Echo echo = ECHOES.get(owner.getUUID());
        if (echo == null || echo.expires() <= now || !echo.target().equals(target.getUUID())) return 1.0;
        return 1.0 + 0.008 * Math.min(20, MentalDominatorRules.passiveRanks(profile, "shock_echo"));
    }

    static boolean takeContainmentOpening(ServerPlayer owner,Mob target){
        Long expiry=CONTAINMENT_OPENINGS.remove(new Link(owner.getUUID(),target.getUUID()));
        return expiry!=null&&expiry>now;
    }
    public static double suggestionIntrusionFactor(ServerPlayer owner, Mob target) {
        return SUGGESTION_OPENING.getOrDefault(new Link(owner.getUUID(), target.getUUID()), 0L) > now ? 1.12 : 1.0;
    }
    public static void applySuggestionWeakness(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Pre event,
                                                ServerPlayer victim, net.minecraft.world.entity.Entity attacker) {
        if (MentalDominatorService.isMental(victim) && event.getNewDamage() > 0
                && SUGGESTION_WEAKNESS.getOrDefault(new Link(victim.getUUID(), attacker.getUUID()), 0L) > now)
            event.setNewDamage(event.getNewDamage() * .90F);
    }
    private static boolean ownsActive(MentalDominatorSavedData data, ServerPlayer owner, Mob mob) {
        var record = data.controlled(mob.getUUID());
        return record != null && record.ownerId().equals(owner.getUUID())
                && record.linkState() == MentalDominatorSavedData.LinkState.ACTIVE;
    }
    private static double healthRatio(Mob mob) {
        return mob.getHealth() / Math.max(1F, mob.getMaxHealth());
    }
    public static double upkeepMultiplier(UUID entityId) {
        Overload effect = OVERLOADS.get(entityId);
        return effect != null && effect.expires() > now
                ? MentalDominatorRules.overloadUpkeepFactor(effect.share(), effect.rank(), healthRatio(effect.mob()))
                : 1.0;
    }

    /** Applies the same +30% outgoing hit multiplier to melee and ranged attacks. */
    public static void applyOverloadDamage(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Pre event,
                                            MentalDominatorSavedData.ControlledRecord attackerRecord) {
        if (attackerRecord == null || attackerRecord.linkState() != MentalDominatorSavedData.LinkState.ACTIVE
                || !OVERLOADS.containsKey(attackerRecord.entityId())
                || upkeepMultiplier(attackerRecord.entityId()) == 1.0
                || event.getNewDamage() <= 0.0F) return;
        MinecraftServer server = event.getEntity().level().getServer();
        ServerPlayer owner = MentalDominatorService.onlineOwner(server, attackerRecord.ownerId());
        if (!MentalDominatorService.isValidCombatTarget(owner, event.getEntity(),
                attackerRecord.allowPlayerDamage())) return;
        Overload effect = OVERLOADS.get(attackerRecord.entityId());
        if (!MentalDominatorService.isMental(owner) || !effect.owner().equals(attackerRecord.ownerId())) return;
        event.setNewDamage((float) Math.min(1_000_000.0,
                event.getNewDamage() * MentalDominatorRules.overloadDamageFactor(
                        effect.share(), effect.rank(), healthRatio(effect.mob()))));
    }

    public static boolean isStunned(UUID entityId) { return STUNS.containsKey(entityId); }

    public static void tick(MinecraftServer server, long tick) {
        if (activeServer != server) {
            ECHOES.clear();
            SUGGESTION_WEAKNESS.clear();
            SUGGESTION_OPENING.clear();
            CONTAINMENT_OPENINGS.clear();SLOWS.clear();PLAYER_CONTROL.clear();
            STUNS.clear();
            OVERLOADS.clear();
            activeServer = server;
        }
        now = tick;
        PLAYER_CONTROL.entrySet().removeIf(e->{var c=e.getValue();var owner=server.getPlayerList().getPlayer(c.owner());if(c.expires()>tick&&!c.target().isRemoved()&&MentalDominatorService.isMental(owner)&&ClassCombatAuthority.canAttackPlayer(owner,c.target()))return false;clearPlayerControl(c.target());return true;});
        Iterator<Map.Entry<UUID, Stun>> stunIt = STUNS.entrySet().iterator();
        while (stunIt.hasNext()) {
            Stun status = stunIt.next().getValue();
            if (status.expires() <= tick || !status.mob().isAlive() || status.mob().isRemoved()) {
                clearStun(status.mob());
                if(status.slowAfter()&&status.mob().isAlive()&&!status.mob().isRemoved()){
                    var speed=status.mob().getAttribute(Attributes.MOVEMENT_SPEED);
                    if(speed!=null){speed.removeModifier(SLOW);speed.addTransientModifier(new AttributeModifier(SLOW,-.20,AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));SLOWS.put(status.mob().getUUID(),new Slow(status.mob(),status.owner(),tick+30));}
                }
                stunIt.remove();
            }
        }
        MentalDominatorSavedData data = MentalDominatorSavedData.get(server);
        Iterator<Map.Entry<UUID, Overload>> buffIt = OVERLOADS.entrySet().iterator();
        while (buffIt.hasNext()) {
            Map.Entry<UUID, Overload> entry = buffIt.next();
            Overload status = entry.getValue();
            MentalDominatorSavedData.ControlledRecord record = data.controlled(entry.getKey());
            if (status.expires() <= tick || !status.mob().isAlive() || status.mob().isRemoved()
                    || record == null || record.linkState() != MentalDominatorSavedData.LinkState.ACTIVE
                    || !status.owner().equals(record.ownerId())
                    || !MentalDominatorService.isMental(MentalDominatorService.onlineOwner(server, status.owner()))) {
                clearOverload(status.mob());
                buffIt.remove();
            }
        }
        ECHOES.entrySet().removeIf(entry -> entry.getValue().expires() <= tick);
        SUGGESTION_WEAKNESS.entrySet().removeIf(entry -> entry.getValue() <= tick);
        SUGGESTION_OPENING.entrySet().removeIf(entry -> entry.getValue() <= tick);
        CONTAINMENT_OPENINGS.entrySet().removeIf(e->e.getValue()<=tick);
        SLOWS.entrySet().removeIf(e->{var slow=e.getValue();if(slow.expires()>tick&&slow.mob().isAlive()&&!slow.mob().isRemoved())return false;clearSlow(slow.mob());return true;});

    }

    public static void onMobJoin(Mob mob) {
        // Recover after crash/restart if a transient stun was serialized.
        if (mob.getPersistentData().contains(STUN_TAG)) clearStun(mob);
        STUNS.remove(mob.getUUID());
        OVERLOADS.remove(mob.getUUID());
    }

    private static void clearSlow(Mob mob){var speed=mob.getAttribute(Attributes.MOVEMENT_SPEED);if(speed!=null)speed.removeModifier(SLOW);}
    public static void onMobLeave(Mob mob) {
        if(SLOWS.remove(mob.getUUID())!=null)clearSlow(mob);
        if (STUNS.remove(mob.getUUID()) != null) clearStun(mob);
        if (OVERLOADS.remove(mob.getUUID()) != null) clearOverload(mob);
    }

    private static void stun(ServerPlayer owner,Mob mob,int duration,boolean slowAfter){
        if (mob.isNoAi() && !mob.getPersistentData().contains(STUN_TAG)) return;
        if (!mob.getPersistentData().contains(STUN_TAG)) {
            CompoundTag state = new CompoundTag();
            state.putBoolean("wasNoAi", mob.isNoAi());
            mob.getPersistentData().put(STUN_TAG, state);
        }
        mob.setNoAi(true);
        mob.getNavigation().stop();
        Stun previous = STUNS.get(mob.getUUID());
        STUNS.put(mob.getUUID(), new Stun(mob,owner.getUUID(),
                Math.max(now + duration, previous == null ? 0 : previous.expires()),slowAfter||(previous!=null&&previous.slowAfter())));
    }

    private static void clearStun(Mob mob) {
        if (!mob.getPersistentData().contains(STUN_TAG)) return;
        CompoundTag original = mob.getPersistentData().getCompound(STUN_TAG);
        mob.setNoAi(original.getBoolean("wasNoAi"));
        mob.getPersistentData().remove(STUN_TAG);
    }

    static void endStunForCapture(Mob mob) {
        if (STUNS.remove(mob.getUUID()) != null) clearStun(mob);
    }
    private static void overload(ServerPlayer owner, Mob mob, int duration, double share, int rank) {
        // Damage is scaled in the authoritative damage event for both melee and projectiles.
        AttributeInstance speed = mob.getAttribute(Attributes.MOVEMENT_SPEED);
        if (speed != null) {
            speed.removeModifier(SPEED_BOOST);
            speed.addTransientModifier(new AttributeModifier(SPEED_BOOST, 0.15 * share,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
        }
        AttributeInstance attackSpeed = mob.getAttribute(Attributes.ATTACK_SPEED);
        if (attackSpeed != null && share == 1 && rank >= 10) {
            attackSpeed.removeModifier(SPEED_BOOST);
            attackSpeed.addTransientModifier(new AttributeModifier(SPEED_BOOST, .10,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
        }
        OVERLOADS.put(mob.getUUID(), new Overload(mob, owner.getUUID(), now + duration, share, rank));
    }

    private static void clearOverload(Mob mob) {
        AttributeInstance speed = mob.getAttribute(Attributes.MOVEMENT_SPEED);
        if (speed != null) speed.removeModifier(SPEED_BOOST);
        AttributeInstance attackSpeed = mob.getAttribute(Attributes.ATTACK_SPEED);
        if (attackSpeed != null) attackSpeed.removeModifier(SPEED_BOOST);
    }

    private static void particles(ServerLevel world, LivingEntity mob, ParticleOptions type, int count) {
        world.sendParticles(type, mob.getX(), mob.getY() + mob.getBbHeight() * 0.6, mob.getZ(),
                count, mob.getBbWidth() * 0.3, mob.getBbHeight() * 0.3,
                mob.getBbWidth() * 0.3, 0.1);
    }

    private static void tell(ServerPlayer player, String key) {
        player.displayClientMessage(Component.translatable(key), true);
    }
}
