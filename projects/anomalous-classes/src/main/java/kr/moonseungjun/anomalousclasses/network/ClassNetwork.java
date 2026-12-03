package kr.moonseungjun.anomalousclasses.network;

import kr.moonseungjun.anomalousclasses.network.payload.RequestClassManagementPayload;
import kr.moonseungjun.anomalousclasses.network.payload.RequestClassMenuPayload;
import kr.moonseungjun.anomalousclasses.network.payload.RequestClassStatusPayload;
import kr.moonseungjun.anomalousclasses.network.payload.SelectClassPayload;
import kr.moonseungjun.anomalousclasses.network.payload.ClassSelectionStatePayload;
import kr.moonseungjun.anomalousclasses.network.payload.ProfileStatePayload;
import kr.moonseungjun.anomalousclasses.network.payload.RequestProfilePayload;
import kr.moonseungjun.anomalousclasses.network.payload.RequestSkillTreePayload;
import kr.moonseungjun.anomalousclasses.network.payload.RequestClassFocusPayload;
import kr.moonseungjun.anomalousclasses.network.payload.ClassFocusActionPayload;
import kr.moonseungjun.anomalousclasses.network.payload.SkillTreeActionPayload;
import kr.moonseungjun.anomalousclasses.network.payload.SkillTreeStatePayload;
import kr.moonseungjun.anomalousclasses.network.payload.MentalDominatorActionPayload;
import kr.moonseungjun.anomalousclasses.network.payload.MentalDominatorStatePayload;
import kr.moonseungjun.anomalousclasses.network.payload.MentalIntrusionPayload;
import kr.moonseungjun.anomalousclasses.network.payload.MentalSpellPayload;
import kr.moonseungjun.anomalousclasses.network.payload.PuppetTargetPayload;
import kr.moonseungjun.anomalousclasses.network.payload.PuppetAbilityPayload;
import kr.moonseungjun.anomalousclasses.state.PuppetAbilityService;
import kr.moonseungjun.anomalousclasses.network.payload.PuppetWorkshopActionPayload;
import kr.moonseungjun.anomalousclasses.state.PuppetService;
import kr.moonseungjun.anomalousclasses.state.ParasiteService;
import kr.moonseungjun.anomalousclasses.network.payload.ParasiteInputPayload;
import kr.moonseungjun.anomalousclasses.network.payload.ParasiteMovePayload;
import kr.moonseungjun.anomalousclasses.network.payload.ParasiteAbilityPayload;
import kr.moonseungjun.anomalousclasses.state.ParasiteAbilityService;
import kr.moonseungjun.anomalousclasses.state.ParasiteTraitService;
import kr.moonseungjun.anomalousclasses.network.payload.ParasiteTraitInputPayload;
import kr.moonseungjun.anomalousclasses.network.payload.ParasiteHostAttackPayload;
import kr.moonseungjun.anomalousclasses.state.ParasiteHostCombatService;
import kr.moonseungjun.anomalousclasses.network.payload.RequestMentalDominatorPayload;
import kr.moonseungjun.anomalousclasses.state.ClassSelectionService;
import kr.moonseungjun.anomalousclasses.state.ProfileService;
import kr.moonseungjun.anomalousclasses.state.SkillTreeService;
import kr.moonseungjun.anomalousclasses.state.ClassFocusService;
import kr.moonseungjun.anomalousclasses.state.MentalDominatorService;
import kr.moonseungjun.anomalousclasses.state.MentalDominatorCombatService;
import kr.moonseungjun.anomalousclasses.network.payload.BarrierInputPayload;
import kr.moonseungjun.anomalousclasses.state.BarrierCasterService;
import kr.moonseungjun.anomalousclasses.network.payload.PactAbilityPayload;
import kr.moonseungjun.anomalousclasses.state.PactCombatService;
import kr.moonseungjun.anomalousclasses.state.SwarmCasterService;
import kr.moonseungjun.anomalousclasses.state.SwarmTacticService;
import kr.moonseungjun.anomalousclasses.network.payload.RequestSwarmTacticsPayload;
import kr.moonseungjun.anomalousclasses.network.payload.SwarmTacticActionPayload;
import kr.moonseungjun.anomalousclasses.state.SwarmFlightService;
import kr.moonseungjun.anomalousclasses.network.payload.SwarmFlightPayload;
import kr.moonseungjun.anomalousclasses.network.payload.SwarmCombatPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.neoforged.neoforge.network.PacketDistributor;

public final class ClassNetwork {
    private ClassNetwork() {}

    public static void register(IEventBus modEventBus) {
        modEventBus.addListener(ClassNetwork::registerPayloads);
    }

    private static void registerPayloads(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("4");
        registrar.playToServer(RequestClassMenuPayload.TYPE, RequestClassMenuPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player) ClassSelectionService.openMenu(player);
                }));
        registrar.playToServer(RequestClassStatusPayload.TYPE, RequestClassStatusPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player) ClassSelectionService.sendStatus(player);
                }));
        registrar.playToServer(SelectClassPayload.TYPE, SelectClassPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player && player.isAlive() && !player.isSpectator()) ClassSelectionService.select(player, payload);
                }));
        registrar.playToServer(RequestProfilePayload.TYPE, RequestProfilePayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player) ProfileService.open(player);
                }));
        registrar.playToServer(RequestClassManagementPayload.TYPE, RequestClassManagementPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player) ProfileService.openManagement(player);
                }));
        registrar.playToServer(kr.moonseungjun.anomalousclasses.network.payload.ClassManagementActionPayload.TYPE,
                kr.moonseungjun.anomalousclasses.network.payload.ClassManagementActionPayload.STREAM_CODEC,
                (payload,context)->context.enqueueWork(()->{
                    if(context.player() instanceof ServerPlayer player && player.isAlive() && !player.isSpectator())ProfileService.managementAction(player,payload);
                }));
        registrar.playToServer(RequestSkillTreePayload.TYPE, RequestSkillTreePayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player) SkillTreeService.open(player);
                }));
        registrar.playToServer(SkillTreeActionPayload.TYPE, SkillTreeActionPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player && player.isAlive() && !player.isSpectator()) SkillTreeService.handle(player, payload);
                }));
        registrar.playToServer(RequestClassFocusPayload.TYPE, RequestClassFocusPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player) ClassFocusService.open(player);
                }));
        registrar.playToServer(ClassFocusActionPayload.TYPE, ClassFocusActionPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player && player.isAlive() && !player.isSpectator()) ClassFocusService.handle(player, payload);
                }));
        registrar.playToServer(RequestMentalDominatorPayload.TYPE, RequestMentalDominatorPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player) MentalDominatorService.refreshManagement(player);
                }));
        registrar.playToServer(MentalDominatorActionPayload.TYPE, MentalDominatorActionPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player && player.isAlive() && !player.isSpectator()) MentalDominatorService.handleAction(player, payload);
                }));
        registrar.playToServer(PuppetWorkshopActionPayload.TYPE, PuppetWorkshopActionPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player && player.isAlive() && !player.isSpectator())
                        PuppetService.workshopAction(player, payload);
                }));
        registrar.playToServer(PuppetAbilityPayload.TYPE, PuppetAbilityPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player && player.isAlive() && !player.isSpectator())
                        PuppetAbilityService.use(player, payload.skill());
                }));
        registrar.playToServer(PuppetTargetPayload.TYPE, PuppetTargetPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player && player.isAlive() && !player.isSpectator()) PuppetService.designateTarget(player);
                }));
        registrar.playToServer(SwarmCombatPayload.TYPE, SwarmCombatPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player && player.isAlive() && !player.isSpectator())
                        SwarmCasterService.input(player, payload.action());
                }));
        registrar.playToServer(SwarmFlightPayload.TYPE, SwarmFlightPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player && player.isAlive() && !player.isSpectator()) SwarmFlightService.toggle(player);
                }));
        registrar.playToServer(RequestSwarmTacticsPayload.TYPE, RequestSwarmTacticsPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player)
                        SwarmTacticService.open(player, payload.view());
                }));
        registrar.playToServer(SwarmTacticActionPayload.TYPE, SwarmTacticActionPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player && player.isAlive() && !player.isSpectator())
                        SwarmTacticService.act(player, payload);
                }));
        registrar.playToServer(MentalSpellPayload.TYPE, MentalSpellPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player && player.isAlive() && !player.isSpectator()) MentalDominatorCombatService.use(player, payload.ability());
                }));
        registrar.playToServer(ParasiteAbilityPayload.TYPE, ParasiteAbilityPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player && player.isAlive() && !player.isSpectator())
                        ParasiteAbilityService.use(player, payload.slot());
                }));
        registrar.playToServer(ParasiteHostAttackPayload.TYPE, ParasiteHostAttackPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player && player.isAlive() && !player.isSpectator())
                        ParasiteHostCombatService.input(player);
                }));
        registrar.playToServer(ParasiteTraitInputPayload.TYPE, ParasiteTraitInputPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player && player.isAlive() && !player.isSpectator())
                        ParasiteTraitService.input(player, payload.slot());
                }));
        registrar.playToServer(ParasiteInputPayload.TYPE, ParasiteInputPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player && player.isAlive() && !player.isSpectator())
                        ParasiteService.input(player, payload.action());
                }));
        registrar.playToServer(ParasiteMovePayload.TYPE, ParasiteMovePayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player && player.isAlive() && !player.isSpectator())
                        ParasiteService.movement(player, payload.mask(), payload.yaw(), payload.pitch());
                }));
        registrar.playToServer(PactAbilityPayload.TYPE, PactAbilityPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player && player.isAlive() && !player.isSpectator())
                        PactCombatService.input(player, payload.action());
                }));
        registrar.playToServer(BarrierInputPayload.TYPE, BarrierInputPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player && player.isAlive() && !player.isSpectator())
                        BarrierCasterService.input(player, payload.action());
                }));
        registrar.playToServer(MentalIntrusionPayload.TYPE, MentalIntrusionPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {
                    if (context.player() instanceof ServerPlayer player && player.isAlive() && !player.isSpectator()) MentalDominatorService.intrusionInput(player, payload.action());
                }));
    }

    public static void sendToPlayer(ServerPlayer player, CustomPacketPayload payload) {
        PacketDistributor.sendToPlayer(player, payload);
    }
}
