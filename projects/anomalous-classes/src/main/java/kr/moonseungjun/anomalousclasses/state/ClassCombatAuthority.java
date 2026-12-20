package kr.moonseungjun.anomalousclasses.state;
import java.util.UUID;
import kr.moonseungjun.anomalousclasses.entity.PuppetEntity;
import kr.moonseungjun.anomalousclasses.entity.SwarmNodeEntity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.projectile.Projectile;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

/** Shared server-side relationship rules for class-owned entities. */
public final class ClassCombatAuthority {
    private ClassCombatAuthority(){}
    public record Owner(UUID id,boolean classUnit){}
    public static Owner resolve(MinecraftServer server,Entity entity){
        if(server==null || entity==null)return null;
        if(entity instanceof Projectile p && p.getOwner()!=null && p.getOwner()!=entity)entity=p.getOwner();
        if(entity instanceof ServerPlayer p)return new Owner(p.getUUID(),false);
        if(entity instanceof PuppetEntity p)return new Owner(p.puppetOwner(),true);
        if(entity instanceof SwarmNodeEntity s)return new Owner(s.ownerId(),true);
        var mental=MentalDominatorSavedData.get(server).controlled(entity.getUUID());
        if(mental!=null && mental.linkState()==MentalDominatorSavedData.LinkState.ACTIVE)return new Owner(mental.ownerId(),true);
        UUID parasite=ParasiteSavedData.get(server).ownerOf(entity.getUUID());
        if(parasite!=null)return new Owner(parasite,true);
        if(entity instanceof TamableAnimal tame && tame.getOwnerUUID()!=null)return new Owner(tame.getOwnerUUID(),false);
        return null;
    }
    public static ServerPlayer onlineOwner(MinecraftServer server,Entity entity){
        Owner o=resolve(server,entity);return o==null||o.id()==null?null:server.getPlayerList().getPlayer(o.id());
    }
    public static boolean blockedOwners(boolean pvp,boolean sameOwner,boolean sameTeam,boolean resolved){
        return !resolved||sameOwner||sameTeam||!pvp;
    }
    public static boolean blocks(MinecraftServer server,Entity actor,Entity victim){
        if(actor==null||victim==null||actor==victim)return false;
        Owner a=resolve(server,actor),b=resolve(server,victim);
        if(a==null||b==null||(!a.classUnit()&&!b.classUnit()))return false;
        if(a.id()==null||b.id()==null)return true;
        var pa=server.getPlayerList().getPlayer(a.id());var pb=server.getPlayerList().getPlayer(b.id());
        if(actor instanceof ServerPlayer player && !(victim instanceof PuppetEntity)){
            var controlled=MentalDominatorSavedData.get(server).controlled(victim.getUUID());
            if(controlled!=null&&controlled.linkState()==MentalDominatorSavedData.LinkState.ACTIVE
                    &&!a.id().equals(b.id())&&pa!=null&&pb!=null
                    &&(pa.isAlliedTo(pb)||pb.isAlliedTo(pa))&&controlled.allowPlayerDamage())return false;
        }
        return blockedOwners(server.isPvpAllowed(),a.id().equals(b.id()),
          pa!=null&&pb!=null&&(pa.isAlliedTo(pb)||pb.isAlliedTo(pa)),pa!=null&&pb!=null)
          || (victim instanceof ServerPlayer target && a.classUnit() && !canAttackPlayer(pa,target));
    }
    /** Explicit hostile player targeting, never possession or automatic neutral-player hunting. */
    public static boolean canAttackPlayer(ServerPlayer owner,Entity entity){
        if(!(entity instanceof ServerPlayer target)||owner==null||owner.getServer()==null)return false;
        return target!=owner&&owner.isAlive()&&target.isAlive()&&!target.isSpectator()&&!target.isCreative()
            &&owner.level()==target.level()&&owner.getServer().isPvpAllowed()
            &&!owner.isAlliedTo(target)&&!target.isAlliedTo(owner)&&owner.canHarmPlayer(target);
    }
    public static boolean allied(ServerPlayer owner,Entity target){
        if(owner==null||owner.getServer()==null||target==null)return true;
        if(target==owner||owner.isAlliedTo(target))return true;
        Owner b=resolve(owner.getServer(),target);
        if(b==null)return false;
        if(b.id()==null||owner.getUUID().equals(b.id()))return true;
        var other=owner.getServer().getPlayerList().getPlayer(b.id());
        return other==null||owner.isAlliedTo(other)||other.isAlliedTo(owner);
    }
    public static void onIncoming(LivingIncomingDamageEvent event){
        var victim=event.getEntity();var server=victim.level().getServer();
        if(server==null||victim.level().isClientSide()||event.getAmount()<=0)return;
        Entity actor=event.getSource().getEntity();
        if(actor==null)actor=event.getSource().getDirectEntity();
        if(actor instanceof Projectile projectile&&projectile.getOwner()!=null)actor=projectile.getOwner();
        if(blocks(server,actor,victim))event.setCanceled(true);
        // A projectile from an already stored puppet or ended colony cannot keep the old class active.
        if(actor instanceof PuppetEntity puppet){
            var owner=onlineOwner(server,puppet);
            var entry=PuppetRegistrySavedData.get(server).find(puppet.puppetId()).orElse(null);
            if(owner==null||!owner.isAlive()||!PuppetService.isPuppeteer(owner)||entry==null
                ||entry.location()!=PuppetRegistrySavedData.Location.DEPLOYED||entry.revision()!=puppet.revision()
                ||!entry.blueprint().ownerId().equals(puppet.puppetOwner()))event.setCanceled(true);
        }
        if(actor instanceof SwarmNodeEntity swarm){
            var owner=onlineOwner(server,swarm);
            if(owner==null||!owner.isAlive()||!SwarmCasterService.liveProxy(swarm)
                ||ClassProfileSavedData.get(server).profile(owner.getUUID()).currentClass().orElse(null)!=ClassId.SWARM_CASTER)event.setCanceled(true);
        }
        // A loaded ownership record alone cannot keep an inactive class fighting.
        if (actor != null) {
            var mental = MentalDominatorSavedData.get(server).controlled(actor.getUUID());
            if (mental != null && mental.linkState() == MentalDominatorSavedData.LinkState.ACTIVE) {
                var owner = server.getPlayerList().getPlayer(mental.ownerId());
                if (owner == null || !owner.isAlive() || !MentalDominatorService.isMental(owner))
                    event.setCanceled(true);
            }
            UUID hostOwner = ParasiteSavedData.get(server).ownerOf(actor.getUUID());
            if (hostOwner != null) {
                var owner = server.getPlayerList().getPlayer(hostOwner);
                if (owner == null || !owner.isAlive() || !ParasiteService.current(owner))
                    event.setCanceled(true);
            }
        }
        // Mod-controlled melee must respect the owner's explicit player-damage permission.
        if(actor!=null && victim instanceof ServerPlayer target){
            var record=MentalDominatorSavedData.get(server).controlled(actor.getUUID());
            if(record!=null && record.linkState()==MentalDominatorSavedData.LinkState.ACTIVE
                && (!record.allowPlayerDamage() || !canAttackPlayer(server.getPlayerList().getPlayer(record.ownerId()),target)))
                event.setCanceled(true);
        }
    }
}
