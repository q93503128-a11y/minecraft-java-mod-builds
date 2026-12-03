package kr.moonseungjun.anomalousclasses.state;

import kr.moonseungjun.anomalousclasses.network.ClassNetwork;
import kr.moonseungjun.anomalousclasses.network.payload.ClassManagementStatePayload;
import kr.moonseungjun.anomalousclasses.network.payload.ProfileStatePayload;
import net.minecraft.server.level.ServerPlayer;

public final class ProfileService {
    private ProfileService() {}

    public static void open(ServerPlayer player) {
        PlayerClassProfile profile = ClassProfileSavedData.get(player.getServer()).profile(player.getUUID());
        profile.currentClass().ifPresentOrElse(id ->
                ClassNetwork.sendToPlayer(player, ProfileStatePayload.from(player, profile, id)),
                () -> ClassSelectionService.openMenu(player));
    }

    public static void openManagement(ServerPlayer player) {
        PlayerClassProfile profile = ClassProfileSavedData.get(player.getServer()).profile(player.getUUID());
        if (profile.currentClass().filter(id -> id == ClassId.MENTAL_DOMINATOR).isPresent()) {
            MentalDominatorService.openManagement(player);
            return;
        }
        if (profile.currentClass().filter(id -> id == ClassId.SWARM_CASTER).isPresent()) {
            SwarmTacticService.open(player,
                    kr.moonseungjun.anomalousclasses.network.payload.RequestSwarmTacticsPayload.MANAGEMENT);
            return;
        }
        profile.currentClass().ifPresentOrElse(id ->
                ClassNetwork.sendToPlayer(player, new ClassManagementStatePayload(
                        ProfileStatePayload.from(player, profile, id),ClassManagementSnapshot.of(player,id))),
                () -> ClassSelectionService.openMenu(player));
    }

    public static void managementAction(ServerPlayer player,kr.moonseungjun.anomalousclasses.network.payload.ClassManagementActionPayload request){
        if(player.getServer()==null||!player.isAlive()||player.isSpectator())return;
        var profile=ClassProfileSavedData.get(player.getServer()).profile(player.getUUID());
        ClassId id=profile.currentClass().orElse(null);
        if(id==null||id.networkIndex()!=request.classIndex())return;
        if(id==ClassId.MENTAL_DOMINATOR||id==ClassId.SWARM_CASTER)return;
        int action=request.action();boolean success=false;
        if(action==0)success=true;
        else if(profile.revision()==request.profileRevision()){
            if(action==1&&id==ClassId.PUPPETEER)success=PuppetService.recallFromManagement(player,request.target(),request.targetRevision());
            else if(action==2&&id==ClassId.BARRIER_CASTER)success=BarrierCasterService.cancelOwned(player,request.target());
            else if(action==3&&id==ClassId.PARASITE_MORPHER){
                ParasiteTraitService.input(player,-1);success=true;
            }
        }
        var snapshot=ClassManagementSnapshot.of(player,id,request.page());
        snapshot.putInt("result",success?1:2);
        ClassNetwork.sendToPlayer(player,new ClassManagementStatePayload(ProfileStatePayload.from(player,profile,id),snapshot));
    }
    public static boolean grantLevelsForTesting(ServerPlayer player, int levels) {
        if (levels < 1 || levels > 100_000 || player.getServer() == null) return false;
        ClassProfileSavedData savedData = ClassProfileSavedData.get(player.getServer());
        PlayerClassProfile profile = savedData.profile(player.getUUID());
        ClassId active = profile.currentClass().orElse(null);
        if (active == null) return false;
        ClassProgress current = profile.progress(active);
        long nextLevel = (long) current.level() + levels;
        long nextPoints = (long) current.skillPoints() + (long) levels * 3L;
        if (nextLevel > Integer.MAX_VALUE || nextPoints > Integer.MAX_VALUE) return false;
        profile.updateProgress(active, current.withLevelAndExperience((int) nextLevel, current.experience(), (int) nextPoints));
        savedData.setDirty();
        SkillTreeAttributeService.apply(player,active,profile.progress(active));
        if(active==ClassId.PARASITE_MORPHER)ParasiteService.refreshGrowth(player);
        if(active==ClassId.PACT_CASTER)PactBlessingService.apply(player);
        open(player);
        return true;
    }
}
