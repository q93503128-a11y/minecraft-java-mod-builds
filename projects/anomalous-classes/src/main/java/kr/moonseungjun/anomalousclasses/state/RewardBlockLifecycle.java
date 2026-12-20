package kr.moonseungjun.anomalousclasses.state;
import java.util.*;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.neoforge.event.level.PistonEvent;
import net.neoforged.neoforge.event.level.ExplosionEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
/** Pre captures the original piston chain; Post commits only successful movement. */
public final class RewardBlockLifecycle{
    private record Move(Map<String,String> moves,Set<String> destroyed){}
    private record Broken(ServerLevel level,BlockPos pos){}
    private static final Map<String,Move> PENDING=new HashMap<>();
    private static final Set<Broken> EXPLOSIONS=new HashSet<>();
    private static MinecraftServer server;
    private RewardBlockLifecycle(){}
    private static void ensure(MinecraftServer s){if(server!=s){PENDING.clear();EXPLOSIONS.clear();server=s;}}
    private static String pistonKey(ServerLevel level,PistonEvent event){
        return RpgExperienceService.blockKey(level,event.getPos())+":"+event.getPistonMoveType();
    }
    public static void beforePiston(PistonEvent.Pre event){
        if(event.isCanceled()||!(event.getLevel() instanceof ServerLevel level))return;
        ensure(level.getServer());
        var helper=event.getStructureHelper();String key=pistonKey(level,event);PENDING.remove(key);
        if(helper==null||!helper.resolve())return;
        Map<String,String> moves=new HashMap<>();Set<String> destroyed=new HashSet<>();
        for(BlockPos pos:helper.getToPush())moves.put(RpgExperienceService.blockKey(level,pos),
            RpgExperienceService.blockKey(level,pos.relative(helper.getPushDirection())));
        for(BlockPos pos:helper.getToDestroy())destroyed.add(RpgExperienceService.blockKey(level,pos));
        PENDING.put(key,new Move(moves,destroyed));
    }
    public static void afterPiston(PistonEvent.Post event){
        if(!(event.getLevel() instanceof ServerLevel level))return;
        ensure(level.getServer());Move move=PENDING.remove(pistonKey(level,event));
        if(move!=null)PlacedRewardBlockData.get(level.getServer()).move(move.moves(),move.destroyed());
    }
    public static void onExplosion(ExplosionEvent.Detonate event){
        if(!(event.getLevel() instanceof ServerLevel level))return;
        ensure(level.getServer());var data=PlacedRewardBlockData.get(level.getServer());
        for(BlockPos pos:event.getAffectedBlocks())if(data.contains(RpgExperienceService.blockKey(level,pos)))
            EXPLOSIONS.add(new Broken(level,pos.immutable()));
    }
    public static void tick(ServerTickEvent.Post event){
        ensure(event.getServer());PENDING.clear();
        for(var broken:EXPLOSIONS){
            var level=broken.level();var pos=broken.pos();
            if(level.hasChunkAt(pos)&&!RpgExperienceService.rewardBlock(level.getBlockState(pos)))
                PlacedRewardBlockData.get(level.getServer()).take(RpgExperienceService.blockKey(level,pos));
        }
        EXPLOSIONS.clear();
        RpgExperienceService.finishMines(event.getServer());
    }
}
