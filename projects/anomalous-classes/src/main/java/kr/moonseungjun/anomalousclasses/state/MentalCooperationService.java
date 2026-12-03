package kr.moonseungjun.anomalousclasses.state;
import java.util.*;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.damagesource.DamageTypes;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

/** Timed native AI preferences, real distinct-mob hits, no synthetic attack. */
public final class MentalCooperationService {
    private record Key(UUID owner,UUID target){}
    private record Order(UUID owner,UUID target,long expires){}
    private static final class Chain{final Map<UUID,Long> hits=new HashMap<>();long armedUntil,readyAt,touched;}
    private static final Map<UUID,Order> ORDERS=new HashMap<>();
    private static final Map<UUID,Long> DEFEND_READY=new HashMap<>(),COMBAT=new HashMap<>();
    private static final Map<Key,Chain> CHAINS=new HashMap<>();
    private static MinecraftServer server;
    private MentalCooperationService(){}
    private static long now(MinecraftServer s){return s.overworld().getGameTime();}
    private static void ensure(MinecraftServer s){if(server!=s){ORDERS.clear();DEFEND_READY.clear();COMBAT.clear();CHAINS.clear();server=s;}}
    static void tick(MinecraftServer s){
        ensure(s);long t=now(s);if(t%20!=0)return;
        ORDERS.entrySet().removeIf(e->e.getValue().expires()<=t);
        DEFEND_READY.entrySet().removeIf(e->e.getValue()<=t);
        COMBAT.entrySet().removeIf(e->t-e.getValue()>=100);
        CHAINS.entrySet().removeIf(e->t-e.getValue().touched>=120);
    }
    static boolean resting(MinecraftServer s,UUID id){ensure(s);return now(s)-COMBAT.getOrDefault(id,now(s)-100)>=100;}
    static void clearOwner(UUID id){ORDERS.entrySet().removeIf(e->e.getValue().owner().equals(id));
        CHAINS.forEach((key,chain)->{if(key.owner().equals(id)){chain.hits.clear();chain.armedUntil=0;}});}
    private static int rank(ServerPlayer p){return MentalDominatorRules.passiveRanks(ClassProfileSavedData.get(p.getServer()).profile(p.getUUID()),"distributed_attunement");}
    private static boolean valid(ServerPlayer owner,LivingEntity target){return owner!=null&&owner.isAlive()&&MentalDominatorService.isMental(owner)&&target instanceof Mob&&MentalDominatorService.isValidCombatTarget(owner,target);}
    private static void issue(ServerPlayer owner,LivingEntity target,int count){
        if(!valid(owner,target))return;var data=MentalDominatorSavedData.get(owner.getServer());
        owner.serverLevel().getEntitiesOfClass(Mob.class,owner.getBoundingBox().inflate(32),mob->{
            var record=data.controlled(mob.getUUID());var atk=mob.getAttribute(Attributes.ATTACK_DAMAGE);
            return record!=null&&record.ownerId().equals(owner.getUUID())&&record.linkState()==MentalDominatorSavedData.LinkState.ACTIVE&&mob.isAlive()&&!mob.isNoAi()&&(mob instanceof Monster||(atk!=null&&atk.getValue()>0))&&mob.distanceToSqr(target)<=1024;
        }).stream().sorted(Comparator.comparingDouble(mob->mob.distanceToSqr(target))).limit(count)
            .forEach(mob->ORDERS.put(mob.getUUID(),new Order(owner.getUUID(),target.getUUID(),now(owner.getServer())+60)));
    }
    static LivingEntity preferred(Mob mob,MentalDominatorSavedData.ControlledRecord record,ServerPlayer owner){
        if(owner==null||owner.getServer()==null)return null;ensure(owner.getServer());Order order=ORDERS.get(mob.getUUID());
        if(order==null||order.expires()<=now(owner.getServer())||!order.owner().equals(record.ownerId())||rank(owner)<10||owner.level()!=mob.level())return null;
        Entity e=owner.serverLevel().getEntity(order.target());return e instanceof LivingEntity target&&valid(owner,target)&&mob.distanceToSqr(target)<=1024?target:null;
    }
    static void onPost(LivingDamageEvent.Post event){
        var victim=event.getEntity();var s=victim.level().getServer();if(s==null||victim.level().isClientSide()||event.getNewDamage()<=0)return;
        ensure(s);long t=now(s);Entity actor=event.getSource().getEntity();
        var data=MentalDominatorSavedData.get(s);
        if(victim instanceof ServerPlayer v&&MentalDominatorService.isMental(v)||data.controlled(victim.getUUID())!=null)COMBAT.put(victim.getUUID(),t);
        if(actor!=null&&(actor instanceof ServerPlayer a&&MentalDominatorService.isMental(a)||data.controlled(actor.getUUID())!=null))COMBAT.put(actor.getUUID(),t);
        if(actor instanceof ServerPlayer owner&&MentalDominatorService.isMental(owner)&&rank(owner)>=10&&event.getSource().is(DamageTypes.PLAYER_ATTACK))issue(owner,victim,2);
        if(victim instanceof ServerPlayer owner&&MentalDominatorService.isMental(owner)&&rank(owner)>=20&&actor instanceof LivingEntity attacker&&valid(owner,attacker)&&t>=DEFEND_READY.getOrDefault(owner.getUUID(),0L)){DEFEND_READY.put(owner.getUUID(),t+160);issue(owner,attacker,1);}
        if(!(actor instanceof Mob))return;var record=MentalDominatorSavedData.get(s).controlled(actor.getUUID());
        if(record==null||record.linkState()!=MentalDominatorSavedData.LinkState.ACTIVE)return;
        ServerPlayer owner=s.getPlayerList().getPlayer(record.ownerId());if(!valid(owner,victim)||rank(owner)<30)return;
        Chain c=CHAINS.computeIfAbsent(new Key(owner.getUUID(),victim.getUUID()),unused->new Chain());c.touched=t;
        if(c.armedUntil>t){c.armedUntil=0;return;}
        if(t<c.readyAt)return;c.hits.entrySet().removeIf(e->t-e.getValue()>80);c.hits.put(actor.getUUID(),t);
        if(c.hits.size()>=3){c.armedUntil=t+80;c.readyAt=t+120;c.hits.clear();}
    }
    static void onPre(LivingDamageEvent.Pre event){
        var victim=event.getEntity();var s=victim.level().getServer();if(s==null||event.getNewDamage()<=0||victim.level().isClientSide())return;
        ensure(s);Entity actor=event.getSource().getEntity();if(actor==null||ClassCombatAuthority.blocks(s,actor,victim))return;
        var record=MentalDominatorSavedData.get(s).controlled(actor.getUUID());
        if(record==null||record.linkState()!=MentalDominatorSavedData.LinkState.ACTIVE)return;
        ServerPlayer owner=s.getPlayerList().getPlayer(record.ownerId());
        if(!valid(owner,victim)||rank(owner)<30)return;
        Chain c=CHAINS.get(new Key(owner.getUUID(),victim.getUUID()));
        if(c!=null&&c.armedUntil>now(s)){event.setNewDamage(event.getNewDamage()*1.08F);}
    }
}
