package kr.moonseungjun.anomalousclasses.network.payload;

import kr.moonseungjun.anomalousclasses.AnomalousClasses;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;

public record ClassManagementStatePayload(ProfileStatePayload profile,net.minecraft.nbt.CompoundTag snapshot) implements CustomPacketPayload {
    public ClassManagementStatePayload{snapshot=snapshot==null?new net.minecraft.nbt.CompoundTag():snapshot.copy();}
    public ClassManagementStatePayload(ProfileStatePayload profile){this(profile,new net.minecraft.nbt.CompoundTag());}
    public static final Type<ClassManagementStatePayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(AnomalousClasses.MOD_ID, "class_management_state"));
    public static final StreamCodec<RegistryFriendlyByteBuf, ClassManagementStatePayload> STREAM_CODEC =
            StreamCodec.of(
                    (buffer,payload)->{ProfileStatePayload.STREAM_CODEC.encode(buffer,payload.profile());buffer.writeNbt(payload.snapshot());},
                    buffer->new ClassManagementStatePayload(ProfileStatePayload.STREAM_CODEC.decode(buffer),buffer.readNbt()));

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
