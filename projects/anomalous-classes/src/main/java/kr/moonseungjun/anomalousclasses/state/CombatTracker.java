package kr.moonseungjun.anomalousclasses.state;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
public final class CombatTracker{
    public static final int COMBAT_CLEAR_TICKS=160;
    private CombatTracker(){}
    public static void onDamage(LivingDamageEvent.Post event){
        var server=event.getEntity().level().getServer();
        if(event.getNewDamage()<=0||server==null||event.getEntity().level().isClientSide())return;
        Entity attacker=event.getSource().getEntity();
        if(attacker==null)attacker=event.getSource().getDirectEntity();
        var actor=ClassCombatAuthority.onlineOwner(server,attacker);
        var victim=ClassCombatAuthority.onlineOwner(server,event.getEntity());
        if(actor!=null)markOwnedCombat(actor);
        if(victim!=null&&victim!=actor)markOwnedCombat(victim);
    }
    public static void markOwnedCombat(ServerPlayer player){
        if(player==null||player.getServer()==null)return;
        var data=ClassProfileSavedData.get(player.getServer());
        var profile=data.profile(player.getUUID());
        long until=player.getServer().overworld().getGameTime()+COMBAT_CLEAR_TICKS;
        if(until>profile.combatUntil()){profile.setCombatUntil(until);data.setDirty();}
    }
    public static boolean isLocked(ServerPlayer player){
        if(player==null||player.getServer()==null)return false;
        return isLockedAt(ClassProfileSavedData.get(player.getServer()).profile(player.getUUID()).combatUntil(),
                player.getServer().overworld().getGameTime());
    }
    public static boolean isLockedAt(long until,long now){
        return now>=0 && until>now && until-now<=COMBAT_CLEAR_TICKS;
    }
}
