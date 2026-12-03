package kr.moonseungjun.anomalousclasses.state;

import java.util.*;

/** Stable server-owned direct ability assignment. Indexes 0..5 are Z/X/C/V/B/G. */
public final class PactSlotLayout {
    public static final int LIMIT=32;
    private PactSlotLayout(){}
    public static Map<Integer,String> reconcile(Map<Integer,String> previous,List<String> signed){
        Map<String,List<String>> legal=new LinkedHashMap<>();
        for(String id:signed){
            var patron=PactCatalog.get(id);
            if(patron!=null&&patron.enabled())legal.put(id,patron.abilities().stream().map(a->id+":"+a.id()).toList());
        }
        Set<String> valid=new HashSet<>();legal.values().forEach(valid::addAll);
        Map<Integer,String> result=new TreeMap<>();Set<String> assigned=new HashSet<>();
        previous.entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach(entry->{
            int index=entry.getKey();String key=entry.getValue();
            if(index>=0&&index<LIMIT&&valid.contains(key)&&assigned.add(key))result.put(index,key);
        });
        int order=0;
        for(var group:legal.entrySet()){
            var abilities=group.getValue();
            int preferred=-1;
            if(order<3&&abilities.stream().noneMatch(assigned::contains)){
                // Original contract pairs: one direct ability leaves its second key unused.
                for(int start=0;start<6;start+=2)
                    if(!result.containsKey(start)&&!result.containsKey(start+1)){preferred=start;break;}
            }
            order++;
            int offset=0;
            for(String key:abilities){
                if(assigned.contains(key)){offset++;continue;}
                int index=preferred>=0&&offset<2&&!result.containsKey(preferred+offset)?preferred+offset:-1;
                if(index<0)for(int i=0;i<LIMIT;i++)if(!result.containsKey(i)){index=i;break;}
                if(index<0)throw new IllegalStateException("Pact direct slot capacity exceeded");
                result.put(index,key);assigned.add(key);offset++;
            }
        }
        return Collections.unmodifiableMap(result);
    }
}
