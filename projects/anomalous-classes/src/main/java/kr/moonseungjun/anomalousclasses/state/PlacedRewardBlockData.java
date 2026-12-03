package kr.moonseungjun.anomalousclasses.state;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.*;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.datafix.DataFixTypes;
import net.minecraft.world.level.saveddata.SavedData;
public final class PlacedRewardBlockData extends SavedData {
    private static final Factory<PlacedRewardBlockData> FACTORY=new Factory<>(PlacedRewardBlockData::new,PlacedRewardBlockData::load,DataFixTypes.LEVEL);
    private final Set<String> placed=new HashSet<>();
    public static PlacedRewardBlockData get(MinecraftServer s){return s.overworld().getDataStorage().computeIfAbsent(FACTORY,"anomalousclasses_placed_reward_blocks");}
    public void mark(String key){if(placed.add(key))setDirty();}
    public boolean take(String key){if(!placed.remove(key))return false;setDirty();return true;}
    @Override public CompoundTag save(CompoundTag out,HolderLookup.Provider registries){
        ListTag rows=new ListTag();for(String key:placed)rows.add(StringTag.valueOf(key));out.put("placed",rows);return out;
    }
    private static PlacedRewardBlockData load(CompoundTag in,HolderLookup.Provider registries){
        var data=new PlacedRewardBlockData();ListTag rows=in.getList("placed",Tag.TAG_STRING);
        for(int i=0;i<rows.size();i++){String key=rows.getString(i);if(!key.isBlank()&&key.length()<=256)data.placed.add(key);}return data;
    }
}
