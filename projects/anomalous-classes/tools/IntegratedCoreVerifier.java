import java.lang.reflect.Method;
import java.util.*;
import io.netty.buffer.Unpooled;
import kr.moonseungjun.anomalousclasses.state.*;
import kr.moonseungjun.anomalousclasses.network.payload.*;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.level.saveddata.SavedData;

/** Actual production codecs and SavedData round trips, not a simulated world. */
public final class IntegratedCoreVerifier {
    private static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);}
    private static <T extends SavedData> T reload(T data,Class<T> type)throws Exception{
        Method load=type.getDeclaredMethod("load",CompoundTag.class,HolderLookup.Provider.class);
        load.setAccessible(true);
        return type.cast(load.invoke(null,data.save(new CompoundTag(),RegistryAccess.EMPTY),RegistryAccess.EMPTY));
    }
    public static void main(String[] args)throws Exception{
        UUID a=UUID.randomUUID(),b=UUID.randomUUID(),mob=UUID.randomUUID(),host=UUID.randomUUID(),puppetId=UUID.randomUUID();
        ClassProfileSavedData profiles=new ClassProfileSavedData();
        PlayerClassProfile p=profiles.profile(a);
        for(ClassId id:ClassId.values()){
            p.select(id);
            int level=20+id.ordinal()*10;
            var result=RpgXpCurve.advance(1,0,0,RpgXpCurve.cumulativeTo(level));
            check(result.level()==level&&result.skillPoints()==3*(level-1),id+" level/SP");
            p.updateProgress(id,p.progress(id).withLevelAndExperience(result.level(),result.experience(),result.skillPoints()));
        }
        check(p.recordRpgMilestone("fixture:discovery")&&!p.recordRpgMilestone("fixture:discovery"),"one-time reward");
        p.setCombatUntil(1160);
        profiles=reload(profiles,ClassProfileSavedData.class);p=profiles.profile(a);
        for(ClassId id:ClassId.values()){
            check(p.progress(id).level()==20+id.ordinal()*10,"six-class level isolated: "+id);
            check(profiles.profile(b).progress(id).level()==1,"other owner default: "+id);
        }
        check(!p.recordRpgMilestone("fixture:discovery"),"milestone reload");
        check(CombatTracker.isLockedAt(p.combatUntil(),1000)&&CombatTracker.isLockedAt(p.combatUntil(),1159)
            &&!CombatTracker.isLockedAt(p.combatUntil(),1160)&&!CombatTracker.isLockedAt(profiles.profile(b).combatUntil(),1000),"combat lock reload and isolation");
        for(boolean pvp:new boolean[]{false,true})for(boolean same:new boolean[]{false,true})
            for(boolean team:new boolean[]{false,true})for(boolean resolved:new boolean[]{false,true})
                check(ClassCombatAuthority.blockedOwners(pvp,same,team,resolved)==(!pvp||same||team||!resolved),"16 owner combinations");
        MentalDominatorSavedData mental=new MentalDominatorSavedData();
        mental.player(a).setPsyche(31);mental.player(a).setSpellReady(1,500);
        mental.put(new MentalDominatorSavedData.ControlledRecord(mob,a,"minecraft:zombie","Zombie","minecraft:overworld",0,64,0,15,20,4,
            MentalDominatorSavedData.CommandMode.FOLLOW,false,100,MentalDominatorSavedData.LinkState.ACTIVE));
        mental=reload(mental,MentalDominatorSavedData.class);
        check(mental.controlled(mob).ownerId().equals(a)&&mental.activeCount(b)==0&&mental.player(a).spellReady(1)==500&&mental.player(b).spellReady(1)==0,"mental ownership/cooldown");
        PuppetRegistrySavedData ledger=new PuppetRegistrySavedData();
        PuppetBlueprint blueprint=new PuppetBlueprint(puppetId,a,PuppetBlueprint.Frame.LIGHT,PuppetBlueprint.Device.BLADE,PuppetBlueprint.Core.BASIC,PuppetBlueprint.Size.NORMAL,.5,100,
            PuppetEconomy.starterBlueprintLedger(PuppetBlueprint.Size.NORMAL,PuppetBlueprint.Device.BLADE));
        check(ledger.registerCrafted(blueprint)&&ledger.deploy(a,puppetId,1).isPresent(),"puppet deployed");
        ledger=reload(ledger,PuppetRegistrySavedData.class);
        check(ledger.ownedBy(a).size()==1&&ledger.ownedBy(b).isEmpty()&&ledger.recall(b,puppetId,2,blueprint).isEmpty()
            &&ledger.recall(a,puppetId,1,blueprint).isEmpty()&&ledger.recall(a,puppetId,2,blueprint).isPresent(),"puppet ownership/revision after reload");
        PuppetAbilitySavedData abilities=new PuppetAbilitySavedData();
        check(abilities.consumeSurvival(a,100),"survival timestamp");
        abilities=reload(abilities,PuppetAbilitySavedData.class);
        check(!abilities.survivalReady(a,2499)&&abilities.survivalReady(a,2500)&&abilities.survivalReady(b,101),"owner cooldown reload");
        ParasiteSavedData parasite=new ParasiteSavedData();
        check(parasite.claim(a,host,"minecraft:overworld")&&!parasite.claim(b,host,"minecraft:overworld"),"exclusive host");
        parasite=reload(parasite,ParasiteSavedData.class);
        check(a.equals(parasite.ownerOf(host))&&!parasite.release(b,host)&&parasite.release(a,host)&&parasite.claim(b,host,"minecraft:overworld"),"host ownership reload");
        BarrierSavedData barrier=new BarrierSavedData();
        barrier.cast(a,1,12345,BarrierRules.Kind.COMPRESSION,BarrierRules.Size.LARGE);
        barrier=reload(barrier,BarrierSavedData.class);
        check(barrier.lastKind(a)==BarrierRules.Kind.COMPRESSION&&barrier.lastSize(a)==BarrierRules.Size.LARGE
            &&barrier.readyAt(a,1)==12345&&barrier.readyAt(b,1)==0,"barrier settings/cooldown");
        PactSavedData pact=new PactSavedData();
        check(pact.sign(a,"hastel")&&!pact.sign(a,"hastel"),"unique covenant");
        pact.debt(a,"hastel",12);pact.cooldown(a,"hastel:advance_claim",6000);
        pact=reload(pact,PactSavedData.class);
        check(pact.player(a).bond("hastel").debt()==12&&pact.player(a).readyAt("hastel:advance_claim")==6000
            &&!pact.player(b).has("hastel"),"pact debt/cooldown");
        SwarmSavedData swarm=new SwarmSavedData();
        var state=swarm.player(a);
        check(state.saveTactic("test",100),"user tactic");
        state.advance(100,16);state.lose(SwarmSavedData.SwarmNodeRole.REGROUP,3);
        int count=state.alive();check(count==13,"swarm loss");
        state.pauseRegeneration();swarm=reload(swarm,SwarmSavedData.class);state=swarm.player(a);
        state.advance(10000,16);check(state.alive()==count,"no inactive regen");
        state.advance(10040,16);check(state.alive()==count+1&&swarm.player(b).tactics().isEmpty(),"normal regen and separate tactic");
        PlacedRewardBlockData placed=new PlacedRewardBlockData();
        String block="minecraft:overworld:123";
        placed.mark(block);placed.mark(block);placed=reload(placed,PlacedRewardBlockData.class);
        check(placed.take(block)&&!placed.take(block)&&!placed.take("minecraft:the_nether:123"),"placed block reload");
        placed.mark("a");placed.mark("c");
        placed.move(Map.of("a","b","b","c"),Set.of("c"));
        check(!placed.contains("a")&&placed.contains("b")&&!placed.contains("c"),"simultaneous piston transfer");
        placed=reload(placed,PlacedRewardBlockData.class);
        check(placed.take("b"),"moved marker persisted");
        var shares=CombatXpShares.split(101,a,Map.of(a,30.0,b,70.0));
        check(shares.get(a)==31&&shares.get(b)==70&&shares.values().stream().mapToLong(Long::longValue).sum()==101,"cooperative XP conserves original reward");
        check(CombatXpShares.split(100,a,Map.of(a,10.0)).get(a)==100,"solo XP unchanged");
        for(ClassId id:ClassId.values()){
            var profile=new ProfileStatePayload(id.networkIndex(),47,300,21,897,40,5,.1,3);
            var tag=new CompoundTag();tag.putString("class",id.key());tag.putInt("schema",1);tag.putUUID("entity",mob);
            var statePacket=new ClassManagementStatePayload(profile,tag);
            tag.putInt("schema",999);
            var action=new ClassManagementActionPayload(id.networkIndex(),47,1,3,puppetId,2);
            var buf=new RegistryFriendlyByteBuf(Unpooled.buffer(),RegistryAccess.EMPTY);
            try{
                ClassManagementStatePayload.STREAM_CODEC.encode(buf,statePacket);
                var decoded=ClassManagementStatePayload.STREAM_CODEC.decode(buf);
                check(decoded.profile().equals(profile)&&decoded.snapshot().getInt("schema")==1
                    &&decoded.snapshot().getUUID("entity").equals(mob)&&buf.readableBytes()==0,"state codec "+id);
                buf.clear();ClassManagementActionPayload.STREAM_CODEC.encode(buf,action);
                check(ClassManagementActionPayload.STREAM_CODEC.decode(buf).equals(action)&&buf.readableBytes()==0,"request codec "+id);
            }finally{buf.release();}
        }
        System.out.println("PASS: six-class independent growth, ownership and cooldown SavedData, 16 relationship cases, placed XP blocks and six management codecs");
    }
}
