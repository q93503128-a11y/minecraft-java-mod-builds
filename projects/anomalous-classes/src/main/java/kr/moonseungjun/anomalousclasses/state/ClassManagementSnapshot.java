package kr.moonseungjun.anomalousclasses.state;
import kr.moonseungjun.anomalousclasses.entity.PuppetEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Mob;

/** Read-only management contract. Missing live data is absent rather than guessed. */
public final class ClassManagementSnapshot{
    private ClassManagementSnapshot(){}
    public static CompoundTag of(ServerPlayer player,ClassId id){
        var server=player.getServer();var owner=player.getUUID();var out=new CompoundTag();
        switch(id){
            case PUPPETEER -> {
                var entries=PuppetRegistrySavedData.get(server).ownedBy(owner);
                out.putInt("total",entries.size());out.putBoolean("truncated",entries.size()>256);
                ListTag rows=new ListTag();
                for(var e:entries.stream().limit(256).toList()){
                    var b=e.blueprint();CompoundTag row=b.save();
                    row.putString("location",e.location().name());row.putInt("revision",e.revision());
                    if(e.location()==PuppetRegistrySavedData.Location.DEPLOYED){
                        for(var world:server.getAllLevels()){
                            if(world.getEntity(b.puppetId()) instanceof PuppetEntity live&&live.revision()==e.revision()){
                                row.putBoolean("loaded",true);row.putFloat("health",live.getHealth());row.putFloat("maximumHealth",live.getMaxHealth());
                                row.putString("dimension",world.dimension().location().toString());row.putDouble("x",live.getX());row.putDouble("y",live.getY());row.putDouble("z",live.getZ());break;
                            }
                        }
                    }
                    rows.add(row);
                }
                out.put("puppets",rows);
            }
            case PARASITE_MORPHER -> {
                var s=ParasiteSavedData.get(server).player(owner);
                out.putInt("revision",s.revision());out.putLong("bd",s.bd());out.putInt("charges",s.charges());
                out.putLong("deathLockUntil",s.deathLockUntil());out.putBoolean("human",s.host()==null);out.putBoolean("traitMode",ParasiteTraitService.mode(player));
                if(s.host()!=null){out.putUUID("host",s.host());out.putString("dimension",s.dimension());}
                Mob live=ParasiteService.activeHost(player);
                if(live!=null){out.putBoolean("loaded",true);out.putString("species",BuiltInRegistries.ENTITY_TYPE.getKey(live.getType()).toString());out.putFloat("health",live.getHealth());out.putFloat("maximumHealth",live.getMaxHealth());}
                CompoundTag mastery=new CompoundTag();s.masteryView().forEach(mastery::putInt);out.put("mastery",mastery);
                String[] species={"minecraft:creeper","minecraft:guardian","minecraft:enderman","minecraft:ravager","mowziesmobs:grottol","mowziesmobs:bluff"};
                String[] abilities={ParasiteTraitService.CREEPER_BLAST,ParasiteTraitService.GUARDIAN_BEAM,ParasiteTraitService.ENDER_BLINK,ParasiteTraitService.RAVAGER_ROAR,ParasiteTraitService.GROTTOL_SCUTTLE,ParasiteTraitService.BLUFF_EARTH_RISE};
                ListTag rows=new ListTag();
                for(int i=0;i<species.length;i++){var row=new CompoundTag();row.putInt("slot",i);row.putString("species",species[i]);row.putString("ability",abilities[i]);row.putBoolean("learned",s.mastery(species[i])>=100);row.putBoolean("native",live!=null&&species[i].equals(BuiltInRegistries.ENTITY_TYPE.getKey(live.getType()).toString()));rows.add(row);}
                out.put("directTraits",rows);
            }
            case BARRIER_CASTER -> out=BarrierCasterService.managementSnapshot(player);
            case PACT_CASTER -> {
                var s=PactSavedData.get(server).player(owner);out=PactCombatService.managementSlots(player);out.putInt("revision",s.revision());
                ListTag rows=new ListTag();
                for(var b:s.bonds()){
                    var row=new CompoundTag();row.putString("id",b.id());row.putInt("relation",b.relation());row.putInt("deepening",b.deepening());row.putInt("progress",b.progress());row.putInt("debt",b.debt());row.putBoolean("vowConflict",b.vowConflict());row.putInt("restitution",b.restitution());row.putInt("faithDebt",b.unresolvedFaithCost());row.putBoolean("sanctumBreach",b.nereaSanctumBreach());row.putInt("affinityDebt",b.nereaAffinityDebt());
                    var patron=PactCatalog.get(b.id());if(patron!=null){row.putString("name",patron.name());row.putInt("tier",patron.tier());row.putDouble("baseHealthBlessing",patron.health());row.putDouble("baseAttackBlessing",patron.attack());row.putDouble("baseSpeedBlessing",patron.speed());row.putDouble("baseMiningBlessing",patron.mining());}
                    rows.add(row);
                }
                out.put("bonds",rows);
            }
            default -> {}
        }
        out.putString("class",id.key());out.putInt("schema",1);return out;
    }
}
