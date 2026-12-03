package kr.moonseungjun.anomalousclasses.client;

import kr.moonseungjun.anomalousclasses.network.payload.ClassManagementStatePayload;
import kr.moonseungjun.anomalousclasses.network.payload.ClassFocusStatePayload;
import kr.moonseungjun.anomalousclasses.network.payload.ClassSelectionStatePayload;
import kr.moonseungjun.anomalousclasses.network.payload.ProfileStatePayload;
import kr.moonseungjun.anomalousclasses.network.payload.SkillTreeStatePayload;
import kr.moonseungjun.anomalousclasses.network.payload.MentalDominatorStatePayload;
import kr.moonseungjun.anomalousclasses.network.payload.PuppetWorkshopStatePayload;
import kr.moonseungjun.anomalousclasses.network.payload.SwarmTacticStatePayload;
import kr.moonseungjun.anomalousclasses.network.payload.RequestSwarmTacticsPayload;
import net.minecraft.client.Minecraft;

public final class ClassSelectionClient {
    private ClassSelectionClient() {}

    public static void receive(ClassSelectionStatePayload state) {
        ParasiteTraitClientControls.updateClass(state.currentClassIndex());
        Minecraft minecraft = Minecraft.getInstance();
        if (state.result() == ClassSelectionStatePayload.Result.OPEN) {
            if (minecraft.screen instanceof ClassSelectionScreen screen) {
                screen.applyServerState(state);
            } else {
                minecraft.setScreen(new ClassSelectionScreen(state));
            }
            return;
        }
        if (minecraft.screen instanceof ClassSelectionScreen screen) screen.applyServerState(state);
    }

    public static void receive(ProfileStatePayload state) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.screen instanceof ProfileScreen screen) screen.applyServerState(state);
        else minecraft.setScreen(new ProfileScreen(state));
    }

    public static void receive(ClassManagementStatePayload state) {
        Minecraft minecraft=Minecraft.getInstance();
        if(minecraft.screen instanceof ClassManagementScreen screen && screen.matches(state.profile()))screen.apply(state.profile(),state.snapshot());
        else if(minecraft.screen==null||minecraft.screen instanceof ProfileScreen||minecraft.screen instanceof ClassManagementScreen)
            minecraft.setScreen(new ClassManagementScreen(state.profile(),state.snapshot()));
    }

    public static void receive(ClassFocusStatePayload state) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.screen instanceof ClassFocusScreen screen) screen.applyServerState(state);
        else minecraft.setScreen(new ClassFocusScreen(state));
    }

    public static void receive(SkillTreeStatePayload state) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.screen instanceof SkillTreeScreen screen) screen.applyServerState(state);
        else {
            SkillTreeNavigation.ReturnTarget returnTarget = SkillTreeNavigation.consumeForResponse(minecraft);
            if (returnTarget != null) minecraft.setScreen(new SkillTreeScreen(state, returnTarget));
        }
    }

    public static void receive(PuppetWorkshopStatePayload state) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.screen instanceof PuppetWorkshopScreen screen) {
            if (screen.matches(state)) screen.applyServerState(state);
        } else if (state.result() == PuppetWorkshopStatePayload.OPEN
                && minecraft.player != null && minecraft.level != null) {
            minecraft.setScreen(new PuppetWorkshopScreen(state));
        }
    }

    public static void receive(SwarmTacticStatePayload state) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.screen instanceof SwarmTacticsScreen screen) {
            screen.applyServerState(state);
            return;
        }
        if (state.result() != SwarmTacticStatePayload.OPEN) return;
        if (state.view() == RequestSwarmTacticsPayload.QUICK && minecraft.screen != null) return;
        if (state.view() == RequestSwarmTacticsPayload.MANAGEMENT
                && minecraft.screen != null
                && !(minecraft.screen instanceof ProfileScreen)
                && !(minecraft.screen instanceof ClassManagementScreen)) return;
        minecraft.setScreen(new SwarmTacticsScreen(state));
    }

    public static void receive(MentalDominatorStatePayload state) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.screen instanceof MentalDominatorScreen screen) screen.applyServerState(state);
        else if (state.openScreen() && (minecraft.screen == null
                || minecraft.screen instanceof ProfileScreen
                || minecraft.screen instanceof ClassFocusScreen
                || minecraft.screen instanceof ClassManagementScreen)) {
            minecraft.setScreen(new MentalDominatorScreen(state));
        }
    }
}
