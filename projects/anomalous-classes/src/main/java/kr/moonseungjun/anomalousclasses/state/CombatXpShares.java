package kr.moonseungjun.anomalousclasses.state;
import java.util.*;
/** Conserves the single mob reward across validated contributors. */
public final class CombatXpShares{
    private CombatXpShares(){}
    public static Map<UUID,Long> split(long reward,UUID finisher,Map<UUID,Double> damage){
        if(reward<=0||finisher==null)return Map.of();
        double total=damage.values().stream().filter(v->v!=null&&Double.isFinite(v)&&v>0).mapToDouble(Double::doubleValue).sum();
        if(!Double.isFinite(total)||total<=0)return Map.of(finisher,reward);
        Map<UUID,Long> shares=new HashMap<>();long remaining=reward;
        for(UUID id:damage.keySet().stream().sorted().toList()){
            Double value=damage.get(id);if(value==null||!Double.isFinite(value)||value<=0)continue;
            long share=Math.min(remaining,(long)Math.floor(reward*(value/total)));
            if(share>0){shares.put(id,share);remaining-=share;}
        }
        if(remaining>0)shares.merge(finisher,remaining,Long::sum);
        return Map.copyOf(shares);
    }
}
