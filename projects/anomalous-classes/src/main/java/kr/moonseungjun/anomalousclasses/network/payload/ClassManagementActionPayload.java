package kr.moonseungjun.anomalousclasses.network.payload;
import java.util.UUID;
import kr.moonseungjun.anomalousclasses.AnomalousClasses;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

/** Requests only; all ownership, current-class and revision checks run on the server. */
public record ClassManagementActionPayload(int classIndex,int profileRevision,int action,int page,UUID target,int targetRevision) implements CustomPacketPayload{
    public static final int REFRESH=0,RECALL=1,CANCEL_BARRIER=2,TOGGLE_TRAIT=3;
    public static final Type<ClassManagementActionPayload> TYPE=new Type<>(ResourceLocation.fromNamespaceAndPath(AnomalousClasses.MOD_ID,"management_action"));
    public static final StreamCodec<RegistryFriendlyByteBuf,ClassManagementActionPayload> STREAM_CODEC=StreamCodec.of(
        (b,p)->{b.writeVarInt(p.classIndex());b.writeVarInt(p.profileRevision());b.writeVarInt(p.action());b.writeVarInt(p.page());b.writeUUID(p.target());b.writeVarInt(p.targetRevision());},
        b->new ClassManagementActionPayload(b.readVarInt(),b.readVarInt(),b.readVarInt(),b.readVarInt(),b.readUUID(),b.readVarInt()));
    @Override public Type<? extends CustomPacketPayload> type(){return TYPE;}
}
