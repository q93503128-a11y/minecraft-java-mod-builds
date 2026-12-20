import java.lang.reflect.Method;
import java.util.*;
import io.netty.buffer.Unpooled;
import kr.moonseungjun.anomalousclasses.state.*;
import kr.moonseungjun.anomalousclasses.network.payload.*;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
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
        var receipts = new CombatHitReceipt.Tracker();
        Object victim = new Object(), source = new Object(), extra = new Object();
        check(receipts.measure(victim,source,false,()->{
            receipts.record(victim,source,0);
            receipts.record(victim,new Object(),10);
            check(!receipts.secondary(victim,source),"direct source not secondary");
            check(receipts.measure(victim,extra,true,()->{
                check(receipts.secondary(victim,extra),"secondary identity marked");
                check(!receipts.secondary(victim,source),"outer source remains independent");
                receipts.record(victim,extra,3);
            })==3,"nested hit receipt");
            receipts.record(victim,source,2);
        })==2 && receipts.empty(),"outer hit excludes secondary and unrelated damage");
        check(receipts.measure(victim,source,false,()->{})==0,"no Post means no actual damage");
        try {
            receipts.measure(victim,source,true,()->{throw new IllegalStateException("fixture");});
            throw new AssertionError("expected exception");
        } catch (IllegalStateException expected) {
            check(receipts.empty(),"exception clears hit provenance");
        }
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
        verifyPuppetBatchRecall(a,b,blueprint);
        PuppetAbilitySavedData abilities=new PuppetAbilitySavedData();
        check(abilities.consumeSurvival(a,100),"survival timestamp");
        abilities=reload(abilities,PuppetAbilitySavedData.class);
        check(!abilities.survivalReady(a,2499)&&abilities.survivalReady(a,2500)&&abilities.survivalReady(b,101),"owner cooldown reload");
        verifyClassEffectCancellation(a,b,host);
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
        verifyPactSlots();
        verifyStress();
        System.out.println("PASS: six-class independent growth, ownership and cooldown SavedData, 16 relationship cases, placed XP blocks and six management codecs");
    }
    private static void verifyClassEffectCancellation(UUID owner, UUID other, UUID host) throws Exception {
        var puppet = new PuppetAbilitySavedData();
        check(puppet.use(owner,2,100) && puppet.use(other,2,100), "drive fixture");
        check(puppet.driveActive(owner,101), "drive initially active");
        long driveReady = puppet.state(owner).driveReady();
        puppet.endDrive(owner);
        puppet.endDrive(owner);
        puppet=reload(puppet,PuppetAbilitySavedData.class);
        check(!puppet.driveActive(owner,101) && puppet.state(owner).driveReady()==driveReady
                && !puppet.ready(owner,2,101) && puppet.driveActive(other,101),
                "drive cancellation preserves cooldown and other owner");

        var parasite = new ParasiteAbilitySavedData();
        check(parasite.anchor(owner,100) && parasite.heal(owner,host,5F,100)
                && parasite.awaken(owner,host,100) && parasite.anchor(other,100), "parasite effects fixture");
        long anchorReady = parasite.player(owner).readyAt(0);
        long healReady = parasite.player(owner).readyAt(1);
        long awakeReady = parasite.player(owner).readyAt(2);
        parasite.endClassEffects(owner);
        parasite.endClassEffects(owner);
        parasite=reload(parasite,ParasiteAbilitySavedData.class);
        check(!parasite.consumeAnchor(owner,101) && parasite.player(owner).healHost()==null
                && parasite.player(owner).healRemaining()==0 && !parasite.isAwakened(owner,host,101),
                "parasite class change cancels all temporary effects");
        check(parasite.player(owner).readyAt(0)==anchorReady
                && parasite.player(owner).readyAt(1)==healReady
                && parasite.player(owner).readyAt(2)==awakeReady
                && parasite.consumeAnchor(other,101), "parasite cooldown and owner isolation");
    }

    private static void verifyPuppetBatchRecall(UUID owner, UUID other, PuppetBlueprint first) throws Exception {
        var ledger = new PuppetRegistrySavedData();
        var second = new PuppetBlueprint(UUID.randomUUID(), owner, first.frame(), first.device(),
                first.core(), first.size(), .8, 200, first.materialLedger());
        for (var bp : List.of(first, second)) {
            check(ledger.registerCrafted(bp) && ledger.deploy(owner,bp.puppetId(),1).isPresent(),
                    "batch fixture deployed");
            check(ledger.setHold(owner,bp.puppetId(),2,
                    new PuppetRegistrySavedData.HoldPosition("minecraft:overworld",0,64,0)), "batch hold");
        }
        var one = new PuppetRegistrySavedData.Entry(first.withCondition(.3,350),
                PuppetRegistrySavedData.Location.DEPLOYED,2);
        var two = new PuppetRegistrySavedData.Entry(second.withCondition(.6,400),
                PuppetRegistrySavedData.Location.DEPLOYED,2);
        var stale = new PuppetRegistrySavedData.Entry(two.blueprint(),two.location(),1);
        var before = ledger.save(new CompoundTag(),RegistryAccess.EMPTY);
        check(!ledger.recallAllForClassChange(owner,List.of(one,stale)), "stale second entry rejects entire batch");
        check(!ledger.recallAllForClassChange(owner,List.of(one,one)), "duplicate identity rejects batch");
        check(!ledger.recallAllForClassChange(owner,List.of(one)), "partial batch rejected");
        check(!ledger.recallAllForClassChange(other,List.of(one,two)), "wrong owner rejected");
        check(ledger.save(new CompoundTag(),RegistryAccess.EMPTY).equals(before), "failed batch leaves ledger and holds intact");
        check(ledger.recallAllForClassChange(owner,List.of(one,two)), "valid batch committed");
        ledger=reload(ledger,PuppetRegistrySavedData.class);
        for (var planned : List.of(one,two)) {
            var id=planned.blueprint().puppetId();
            var stored=ledger.find(id).orElseThrow();
            check(stored.location()==PuppetRegistrySavedData.Location.STORED && stored.revision()==3
                    && stored.blueprint().equals(planned.blueprint()) && ledger.hold(id).isEmpty(),
                    "batch preserves identity, material ledger, damage and recovery after reload");
            check(ledger.deploy(owner,id,2).isEmpty(), "old revision cannot redeploy");
        }
        check(!ledger.recallAllForClassChange(owner,List.of(one,two)), "replayed batch rejected");
        check(ledger.deployedCount(owner)==0, "no deployed identity after batch");
        check(ledger.deploy(owner,first.puppetId(),3).isPresent()
                && ledger.deploy(owner,second.puppetId(),3).isPresent(), "excess recall fixture");
        var remaining = ledger.find(first.puppetId()).orElseThrow();
        var excess = ledger.find(second.puppetId()).orElseThrow();
        var original = ledger.save(new CompoundTag(),RegistryAccess.EMPTY);
        check(!ledger.recallToCapacity(owner,List.of(remaining,excess),1)
                && !ledger.recallToCapacity(owner,List.of(),1)
                && ledger.save(new CompoundTag(),RegistryAccess.EMPTY).equals(original),
                "capacity recall rejects over/under-sized batch without mutation");
        check(ledger.recallToCapacity(owner,List.of(excess),1)
                && ledger.deployedCount(owner)==1 && ledger.find(first.puppetId()).orElseThrow().equals(remaining)
                && ledger.find(second.puppetId()).orElseThrow().location()==PuppetRegistrySavedData.Location.STORED,
                "capacity recall stores only excess identity");
    }

    // Deterministic, production-math stress rather than a separate simulation.
    private static void verifyStress() throws Exception{
        Random random=new Random(20261203);
        long sum=0;int oldN=0;double oldDps=0;
        for(int level=1;level<=100000;level++){
            long required=RpgXpCurve.required(level);
            check(required>0&&required>=RpgXpCurve.required(Math.max(1,level-1)),"monotonic XP "+level);
            sum+=required;
            int n=SwarmRules.maximum(level);double dps=SwarmRules.fullAttackBaseDps(level);
            check(n>=oldN&&dps>=oldDps&&Double.isFinite(dps),"monotonic swarm "+level);
            oldN=n;oldDps=dps;
            int lift=random.nextInt(n+1),regroup=random.nextInt(n-lift+1),pct=random.nextInt(101);
            var split=SwarmRules.distribute(n,lift,regroup,pct);
            check(split.total()==n&&split.attack()>=0&&split.guard()>=0,"N split "+level);
            check(ParasiteRules.hostLevelHealth(level)>=1&&ParasiteRules.hostLevelDamage(level)>=1
                &&Double.isFinite(BarrierRules.power(level))&&Double.isFinite(PactPassiveRules.levelPower(level)),"level finite "+level);
        }
        check(RpgXpCurve.cumulativeTo(301)==718264&&RpgXpCurve.cumulativeTo(100001)==sum,"cumulative XP");
        UUID owner=new UUID(0,1),helper=new UUID(0,2);
        SwarmSavedData data=new SwarmSavedData();var state=data.player(owner);
        check(state.saveTactic("stress",50),"stress tactic");
        long tick=0;
        for(int i=0;i<10000;i++){
            tick+=10;int before=state.alive();
            switch(random.nextInt(6)){
                case 0 -> {state.advance(tick,112,40,2);check(state.alive()>=before&&state.alive()<=before+1,"bounded regen");}
                case 1 -> {var role=SwarmSavedData.SwarmNodeRole.values()[random.nextInt(4)];
                    int lost=state.applyDamage(role,random.nextFloat()*70,9.5);
                    check(state.alive()==before-lost&&lost>=0,"damage conservation");}
                case 2 -> {state.reserveLift(30,true,true);check(state.alive()==before,"lift conservation");}
                case 3 -> {state.releaseLift();check(state.alive()==before,"release conservation");}
                case 4 -> {state.applyTemporary(random.nextInt(101));check(state.alive()==before,"tactic conservation");}
                case 5 -> {state.clearTemporary();state.pauseRegeneration();check(state.alive()==before,"pause conservation");}
            }
            state.verify();
            check(state.alive()==state.attack()+state.guard()+state.lift()+state.regroup(),"role sum");
            if(i%100==0){int count=state.alive();data=reload(data,SwarmSavedData.class);state=data.player(owner);state.verify();check(state.alive()==count,"stress save N");}
            long reward=1+random.nextInt(1600);
            var shares=CombatXpShares.split(reward,owner,Map.of(owner,1+random.nextDouble()*200,helper,1+random.nextDouble()*200));
            check(shares.values().stream().mapToLong(Long::longValue).sum()==reward&&shares.values().stream().allMatch(x->x>0),"XP conservation");
        }
        for(ClassId job:ClassId.values()){
            PlayerClassProfile profile=new PlayerClassProfile();profile.select(job);
            var tree=GraphSkillTreeCatalog.tree(job);
            Set<String> all=new HashSet<>();for(var node:tree.purchaseNodes())all.add(node.id());
            check(GraphSkillTreeCatalog.spent(job,all)==900,"full graph "+job);
            profile.updateProgress(job,profile.progress(job).withGraphTree(0,all,GraphSkillTreeCatalog.CURRENT_VERSION));
            for(FocusTier tier:FocusTier.values()){
                profile.equipFocus(new ClassFocus(job,tier));
                switch(job){
                    case MENTAL_DOMINATOR -> check(MentalDominatorRules.maxControlled(301,profile)==15,"mental full slot");
                    case PUPPETEER -> check(PuppeteerRules.maxActive(301,profile)==7+tier.index()+1,"puppet full slots");
                    case PARASITE_MORPHER -> check(ParasiteRules.focus(profile)>0,"parasite focus");
                    case BARRIER_CASTER -> check(BarrierRules.capacity(profile)==5&&BarrierRules.focus(profile)>1,"barrier cap and focus");
                    case PACT_CASTER -> check(PactBlessingService.focusFactor(profile)>1&&PactPassiveRules.rank(profile,"ritual_cycle")==30,"pact rank/focus");
                    case SWARM_CASTER -> check(SwarmGrowthRules.from(profile).normalAttackFactor()>1,"swarm focus/rank");
                }
            }
        }
        System.out.println("PASS: 100000 level/allocation boundaries, 10000 deterministic swarm lifecycle and XP share cases, 100 NBT reloads, all six full graphs and 30 focus combinations");
    }

    private static void verifyPactSlots() throws Exception{
        UUID owner=new UUID(1,1);
        PactSavedData data=new PactSavedData();
        check(data.sign(owner,"velkan"),"single skill bond");
        check(data.player(owner).abilitySlots().equals(Map.of(0,"velkan:ashen_strike")),"single direct ability leaves X vacant");
        check(data.sign(owner,"isael"),"second bond");
        var initial=data.player(owner).abilitySlots();
        check(initial.get(2).equals("isael:mark")&&initial.get(3).equals("isael:ward")&&!initial.containsKey(1),"second pair C/V");
        check(data.sign(owner,"urgen"),"third bond");
        var firstThree=data.player(owner).abilitySlots();
        check(firstThree.get(4).equals("urgen:giants_fist")&&firstThree.get(5).equals("urgen:ground_shatter"),"third pair B/G");
        check(data.sign(owner,"ridna"),"fourth bond");
        var more=data.player(owner).abilitySlots();
        check(more.entrySet().containsAll(firstThree.entrySet())&&more.size()==7&&more.get(1).equals("ridna:star_step"),"new ability fills empty slot without overwriting");
        data=reload(data,PactSavedData.class);check(data.player(owner).abilitySlots().equals(more),"stable slot persistence");
        check(data.breakBond(owner,"isael"),"release only selected patron");
        var released=data.player(owner).abilitySlots();
        check(!released.containsKey(2)&&!released.containsKey(3)&&released.get(4).equals("urgen:giants_fist")&&released.get(0).equals("velkan:ashen_strike"),"release does not shift other hotkeys");
        var old=new PactSavedData();old.sign(owner,"velkan");old.sign(owner,"isael");
        var encoded=old.save(new CompoundTag(),RegistryAccess.EMPTY);encoded.getList("players",Tag.TAG_COMPOUND).getCompound(0).remove("abilitySlots");
        Method load=PactSavedData.class.getDeclaredMethod("load",CompoundTag.class,HolderLookup.Provider.class);load.setAccessible(true);
        var migrated=(PactSavedData)load.invoke(null,encoded,RegistryAccess.EMPTY);
        check(migrated.player(owner).abilitySlots().equals(initial),"legacy pair migration");
        for(var patron:PactCatalog.all().values())if(patron.enabled()&&!data.player(owner).has(patron.id()))data.sign(owner,patron.id());
        var expected=PactCatalog.all().values().stream().filter(PactCatalog.Patron::enabled).mapToInt(p->p.abilities().size()).sum();
        check(data.player(owner).abilitySlots().size()==expected&&new HashSet<>(data.player(owner).abilitySlots().values()).size()==expected,"all direct abilities accessible, no duplicates");
        System.out.println("PASS: persistent contract pair bindings, blank keys, non-overwrite, release, legacy migration and full roster");
    }

}
