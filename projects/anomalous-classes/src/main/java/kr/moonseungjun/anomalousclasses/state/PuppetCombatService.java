package kr.moonseungjun.anomalousclasses.state;

import kr.moonseungjun.anomalousclasses.entity.PuppetEntity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

/**
 * Server-side ownership, shield geometry and frame/core damage decisions.
 * Never assumes scoreboard friendly fire alone protects against projectiles.
 */
public final class PuppetCombatService {
    private static final double GUARD_DISTANCE = 4.25;
    private record Link(java.util.UUID owner,java.util.UUID target){}
    private record GuardCombo(java.util.UUID shield,long expires,long ready){}
    private static final java.util.Map<Link,GuardCombo> COMBOS=new java.util.HashMap<>();
    private static MinecraftServer comboServer;
    private static long nextCleanup;
    private PuppetCombatService() {}

    public static boolean allied(PuppetEntity puppet, LivingEntity other) {
        if (puppet.puppetOwner() == null || puppet.level().getServer() == null) return true;
        MinecraftServer server = puppet.level().getServer();
        ServerPlayer owner = server.getPlayerList().getPlayer(puppet.puppetOwner());
        if (other.getUUID().equals(puppet.puppetOwner())) return true;
        if(owner!=null && (ClassCombatAuthority.allied(owner,other)||ClassCombatAuthority.blocks(server,puppet,other)))return true;
        if (other instanceof Player player) {
            // Fail closed if owner is offline, so an orphan does not attack strangers.
            return owner == null || owner.isAlliedTo(player);
        }
        if (other instanceof PuppetEntity friend) {
            if (friend.puppetOwner() == null || owner == null) return true;
            if (friend.puppetOwner().equals(puppet.puppetOwner())) return true;
            ServerPlayer friendOwner = server.getPlayerList().getPlayer(friend.puppetOwner());
            return friendOwner == null || owner.isAlliedTo(friendOwner);
        }
        var linked = MentalDominatorSavedData.get(server).controlled(other.getUUID());
        if (linked != null && linked.linkState() == MentalDominatorSavedData.LinkState.ACTIVE) {
            if (linked.ownerId().equals(puppet.puppetOwner())) return true;
            ServerPlayer friendOwner = server.getPlayerList().getPlayer(linked.ownerId());
            return owner == null || friendOwner == null || owner.isAlliedTo(friendOwner);
        }
        return false;
    }

    private static boolean activePuppet(PuppetEntity puppet, MinecraftServer server) {
        if (!puppet.isAlive() || puppet.isRemoved() || puppet.puppetOwner() == null) return false;
        var owner = server.getPlayerList().getPlayer(puppet.puppetOwner());
        var entry = PuppetRegistrySavedData.get(server).find(puppet.puppetId()).orElse(null);
        return owner != null && owner.isAlive() && owner.level() == puppet.level()
                && PuppetService.isPuppeteer(owner) && entry != null
                && entry.location() == PuppetRegistrySavedData.Location.DEPLOYED
                && entry.revision() == puppet.revision()
                && entry.blueprint().ownerId().equals(puppet.puppetOwner());
    }

    public static void endClassEffects(ServerPlayer player) {
        COMBOS.replaceAll((key, combo) -> key.owner().equals(player.getUUID())
                ? new GuardCombo(combo.shield(), 0, combo.ready()) : combo);
    }

    public static void onDamagePost(LivingDamageEvent.Post event) {
        if (!(event.getEntity().level() instanceof ServerLevel level)
                || event.getNewDamage() <= 0 || !Float.isFinite(event.getNewDamage())
                || !(event.getSource().getEntity() instanceof PuppetEntity puppet)
                || comboServer != level.getServer() || !activePuppet(puppet, level.getServer())
                || allied(puppet, event.getEntity())) return;
        var owner = level.getServer().getPlayerList().getPlayer(puppet.puppetOwner());
        if (PuppeteerRules.rank(ClassProfileSavedData.get(level.getServer())
                .profile(owner.getUUID()), "response_attunement") < 25) return;
        Link key = new Link(puppet.puppetOwner(), event.getEntity().getUUID());
        GuardCombo combo = COMBOS.get(key);
        long now = level.getServer().overworld().getGameTime();
        if (combo != null && combo.expires() > now && !combo.shield().equals(puppet.puppetId()))
            COMBOS.put(key, new GuardCombo(combo.shield(), 0, combo.ready()));
    }

    public static void onLivingDamage(LivingDamageEvent.Pre event) {
        LivingEntity victim = event.getEntity();
        if (!(victim.level() instanceof ServerLevel level) || event.getNewDamage() <= 0.0F) return;
        DamageSource source = event.getSource();
        Entity actor = source.getEntity();
        if(comboServer!=level.getServer()){COMBOS.clear();comboServer=level.getServer();nextCleanup=0;}
        long now=level.getServer().overworld().getGameTime();
        if(now>=nextCleanup){COMBOS.entrySet().removeIf(e->e.getValue().ready()<=now);nextCleanup=now+20;}
        if (actor instanceof PuppetEntity puppet && allied(puppet, victim)) {
            event.setNewDamage(0.0F);
            return;
        }
        if(actor instanceof PuppetEntity puppet&&puppet.puppetOwner()!=null){
            Link key=new Link(puppet.puppetOwner(),victim.getUUID());
            GuardCombo combo=COMBOS.get(key);
            var owner=level.getServer().getPlayerList().getPlayer(puppet.puppetOwner());
            if(combo!=null&&combo.expires()>now&&!combo.shield().equals(puppet.puppetId())&&owner!=null
                &&PuppetService.isPuppeteer(owner)&&PuppeteerRules.rank(ClassProfileSavedData.get(level.getServer()).profile(owner.getUUID()),"response_attunement")>=25){
                event.setNewDamage(event.getNewDamage()*1.05F);
            }
        }
        if (victim instanceof PuppetEntity puppet) {
            if (actor instanceof LivingEntity attacker && allied(puppet, attacker)) {
                event.setNewDamage(0.0F);
                return;
            }
            if (puppet.puppetOwner() != null && puppet.blueprint() != null && actor != null) {
                var profile = ClassProfileSavedData.get(level.getServer()).profile(puppet.puppetOwner());
                float reduced = (float) Math.max(0.0,
                        event.getNewDamage() * PuppeteerRules.incomingDamageFactor(profile, puppet.blueprint()));
                if(reduced>=puppet.getHealth()&&!source.is(net.minecraft.tags.DamageTypeTags.BYPASSES_INVULNERABILITY)
                    &&!source.is(net.minecraft.tags.DamageTypeTags.BYPASSES_ARMOR)
                    &&PuppetAbilityService.tryPreserve(level.getServer().getPlayerList().getPlayer(puppet.puppetOwner()),puppet))
                    reduced=Math.max(0F,puppet.getHealth()-1F);
                event.setNewDamage(reduced);
            }
        }

        // Guard is physical and directional, never an omnipresent team-wide shield.
        // A puppet protects the owner or allied player only when its actual body
        // occupies the line between that player and a hostile damage origin.
        if (!(victim instanceof ServerPlayer player) || actor == null || actor == victim
                || event.getNewDamage() <= 0.0F) return;
        Vec3 hitPoint=victim.position().add(0,victim.getBbHeight()*.55,0);
        Vec3 sourcePosition=actor instanceof LivingEntity living?living.getEyePosition():actor.position();
        if(source.getDirectEntity() instanceof net.minecraft.world.entity.projectile.Projectile projectile){
            Vec3 velocity=projectile.getDeltaMovement();
            if(velocity.lengthSqr()<1.0e-6)return;
            hitPoint=projectile.position();
            sourcePosition=hitPoint.subtract(velocity.normalize().scale(Math.min(GUARD_DISTANCE+1,velocity.length())));
        }
        Vec3 direction = sourcePosition.subtract(hitPoint);
        double lengthSquared = direction.lengthSqr();
        if (lengthSquared < 0.09) return;
        for (PuppetEntity shield : level.getEntitiesOfClass(PuppetEntity.class,
                victim.getBoundingBox().inflate(GUARD_DISTANCE),
                p -> p.guarding() && p.device() == PuppetBlueprint.Device.SHIELD
                        && activePuppet(p, level.getServer()) && allied(p, player)
                        && (!(actor instanceof LivingEntity attacker) || !allied(p, attacker)))) {
            Vec3 offset = shield.getBoundingBox().getCenter().subtract(hitPoint);
            double projected = offset.dot(direction) / lengthSquared;
            if (projected <= 0.05 || projected >= 0.98) continue;
            double perpendicular = offset.subtract(direction.scale(projected)).lengthSqr();
            ServerPlayer shieldOwner = level.getServer().getPlayerList()
                    .getPlayer(shield.puppetOwner());
            int moduleRanks = shieldOwner == null ? 0 : PuppeteerRules.rank(
                    ClassProfileSavedData.get(level.getServer()).profile(shieldOwner.getUUID()),
                    "module_adaptation");
            // Adaptive shielding widens the *real projected geometry*, not a global aura.
            int weaponRanks = shieldOwner == null ? 0 : PuppeteerRules.rank(
                    ClassProfileSavedData.get(level.getServer()).profile(shieldOwner.getUUID()), "weapon_tuning");
            int jointRanks = shieldOwner == null ? 0 : PuppeteerRules.rank(
                    ClassProfileSavedData.get(level.getServer()).profile(shieldOwner.getUUID()), "guarded_joints");
            double coverage = shield.getBbWidth() * .5 + .45
                    + (moduleRanks >= 30 ? .25 : moduleRanks >= 10 ? .12 : 0.0)
                    + (weaponRanks >= 20 ? .12 : 0);
            if (jointRanks >= 30 && shield.getBbHeight() >= 2.5
                    && source.getDirectEntity() instanceof net.minecraft.world.entity.projectile.Projectile)
                coverage += .10;
            var box=shield.getBoundingBox().inflate(Math.max(0,coverage-shield.getBbWidth()*.5),.05,Math.max(0,coverage-shield.getBbWidth()*.5));
            var intercept=box.clip(hitPoint,sourcePosition);
            if(intercept.isEmpty())continue;
            var obstruction=level.clip(new net.minecraft.world.level.ClipContext(hitPoint,intercept.get(),
                net.minecraft.world.level.ClipContext.Block.COLLIDER,net.minecraft.world.level.ClipContext.Fluid.NONE,player));
            if(obstruction.getType()==net.minecraft.world.phys.HitResult.Type.BLOCK)continue;
            // Defense takes place at this shield's actual server hitbox location.
            float blockFraction = shield.frame() == PuppetBlueprint.Frame.HEAVY ? .48F : .36F;
            event.setNewDamage(Math.max(0.0F, event.getNewDamage() * (1.0F - blockFraction)));
            if(shieldOwner!=null&&actor instanceof LivingEntity threat&&!allied(shield,threat)
                &&PuppeteerRules.rank(ClassProfileSavedData.get(level.getServer()).profile(shieldOwner.getUUID()),"response_attunement")>=25){
                Link key=new Link(shieldOwner.getUUID(),actor.getUUID());
                GuardCombo existing=COMBOS.get(key);
                if(existing==null||existing.ready()<=now)COMBOS.put(key,new GuardCombo(shield.puppetId(),now+60,now+160));
            }
            return; // No stacking shields for exploitative permanent invulnerability.
        }
    }
}
