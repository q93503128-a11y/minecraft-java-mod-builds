package kr.moonseungjun.anomalousclasses.client;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kr.moonseungjun.anomalousclasses.network.payload.*;
import kr.moonseungjun.anomalousclasses.state.ClassId;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.network.PacketDistributor;

/** Functional management view using the existing shell. Final presentation is separate. */
public final class ClassManagementScreen extends Screen {
    private static final String K="screen.anomalousclasses.class_management.";
    private static final UUID NONE=new UUID(0,0);
    private record Row(Component title,Component detail,int action,UUID target,int revision,String command,Component label){}
    private ProfileStatePayload profile;
    private CompoundTag serverSnapshot;
    private final ClassId classId;
    private ClassManagementLayout layout;
    private final List<Row> rows=new ArrayList<>();
    private MenuUi.Button backButton,changeButton,previousButton,nextButton,refreshButton,actionButton;
    private int offset,selected=-1,visibleRows=1;
    private boolean pending;
    private int pendingTicks;
    private Component status=Component.empty();

    public ClassManagementScreen(ProfileStatePayload profile){this(profile,new CompoundTag());}
    public ClassManagementScreen(ProfileStatePayload profile,CompoundTag snapshot){
        super(Component.translatable(K+"title"));
        this.profile=profile;this.serverSnapshot=snapshot.copy();
        this.classId=ClassId.fromNetworkIndex(profile.classIndex()).orElse(ClassId.MENTAL_DOMINATOR);
        rebuild();
    }
    public CompoundTag serverSnapshot(){return serverSnapshot.copy();}
    public boolean matches(ProfileStatePayload state){return profile.classIndex()==state.classIndex();}
    public void apply(ProfileStatePayload updated,CompoundTag snapshot){
        int oldPage=serverPage();
        this.profile=updated;this.serverSnapshot=snapshot.copy();pending=false;pendingTicks=0;
        if(oldPage!=serverPage())offset=0;
        status=snapshot.getInt("result")==2?tr("rejected"):Component.empty();
        selected=-1;rebuild();offset=Math.min(offset,Math.max(0,rows.size()-visibleRows));refreshButtons();
    }
    private static Component tr(String k,Object... args){return Component.translatable(K+k,args);}
    private static Component plain(String value){return Component.literal(value);}
    private static String lower(String value){return value.toLowerCase(Locale.ROOT);}
    private static String number(double value){return String.format(Locale.ROOT,"%.1f",value);}
    private static Component entityName(String id){return Component.translatable("entity."+id.replace(':','.'));}
    private void add(Component title,Component detail){rows.add(new Row(title,detail,-1,NONE,0,"",Component.empty()));}
    private void command(Component title,Component detail,String command,Component label){rows.add(new Row(title,detail,-1,NONE,0,command,label));}
    private void rebuild(){
        rows.clear();
        if(!serverSnapshot.contains("schema")){add(tr("unavailable"),Component.empty());return;}
        switch(classId){
            case PUPPETEER -> {
                add(tr("puppet_total",serverSnapshot.getInt("total")),tr("puppet_workshop_hint"));
                var list=serverSnapshot.getList("puppets",Tag.TAG_COMPOUND);
                for(int i=0;i<list.size();i++){
                    var row=list.getCompound(i);
                    Component device=Component.translatable("puppet.anomalousclasses.device."+lower(row.getString("device")));
                    Component frame=Component.translatable("puppet.anomalousclasses.frame."+lower(row.getString("frame")));
                    Component core=Component.translatable("puppet.anomalousclasses.core."+lower(row.getString("core")));
                    Component location=tr("location_"+lower(row.getString("location")));
                    Component detail=tr("puppet_detail",frame,core,location,number(row.getDouble("healthRatio")*100));
                    if(row.getBoolean("loaded"))detail=Component.empty().append(detail).append("  ").append(tr("hp",number(row.getFloat("health")),number(row.getFloat("maximumHealth"))));
                    boolean canRecall=row.getString("location").equals("DEPLOYED")&&row.getBoolean("canRecall")&&row.hasUUID("puppet");
                    rows.add(new Row(device,detail,canRecall?1:-1,canRecall?row.getUUID("puppet"):NONE,row.getInt("revision"),"",tr("recall")));
                }
            }
            case PARASITE_MORPHER -> {
                Component body=serverSnapshot.getBoolean("human")?tr("human"):serverSnapshot.getBoolean("loaded")?entityName(serverSnapshot.getString("species")):tr("unloaded_host");
                Component detail=tr("parasite_detail",serverSnapshot.getLong("bd"),serverSnapshot.getInt("charges"));
                if(serverSnapshot.getBoolean("loaded"))detail=Component.empty().append(detail).append("  ").append(tr("hp",number(serverSnapshot.getFloat("health")),number(serverSnapshot.getFloat("maximumHealth"))));
                add(body,detail);
                rows.add(new Row(tr("trait_mode",tr(serverSnapshot.getBoolean("traitMode")?"on":"off")),tr("trait_hint"),3,NONE,0,"",tr("toggle")));
                var traits=serverSnapshot.getList("directTraits",Tag.TAG_COMPOUND);
                for(int i=0;i<traits.size();i++){
                    var t=traits.getCompound(i);
                    add(tr("trait_slot",t.getInt("slot")+1,entityName(t.getString("species"))),
                        tr(t.getBoolean("learned")?"learned":t.getBoolean("native")?"native_trait":"unlearned"));
                }
                var mastery=serverSnapshot.getCompound("mastery");
                for(String key:mastery.getAllKeys().stream().sorted().toList())
                    add(entityName(key),tr("mastery",mastery.getInt(key)));
            }
            case BARRIER_CASTER -> {
                add(tr("barrier_settings",kind(serverSnapshot.getString("selectedKind")),tr("size_"+lower(serverSnapshot.getString("selectedSize")))),
                    serverSnapshot.contains("lastKind")?tr("last_barrier",kind(serverSnapshot.getString("lastKind")),tr("size_"+lower(serverSnapshot.getString("lastSize")))):tr("no_last_barrier"));
                var list=serverSnapshot.getList("barriers",Tag.TAG_COMPOUND);
                if(list.isEmpty())add(tr("no_barriers"),tr("barrier_hint"));
                for(int i=0;i<list.size();i++){
                    var b=list.getCompound(i);
                    Component detail=tr("barrier_detail",number(b.getDouble("radius")),number(b.getLong("remainingTicks")/20.0),
                        (int)b.getDouble("x"),(int)b.getDouble("y"),(int)b.getDouble("z"));
                    if(b.contains("integrity"))detail=Component.empty().append(detail).append("  ").append(tr("hp",number(b.getDouble("integrity")),number(b.getDouble("maximumIntegrity"))));
                    rows.add(new Row(kind(b.getString("kind")),detail,b.hasUUID("id")?2:-1,b.hasUUID("id")?b.getUUID("id"):NONE,0,"",tr("cancel_barrier")));
                }
            }
            case PACT_CASTER -> {
                var bonds=serverSnapshot.getList("bonds",Tag.TAG_COMPOUND);
                var patrons=serverSnapshot.getList("patrons",Tag.TAG_COMPOUND);
                add(tr("pact_total",bonds.size()),tr("pact_hint"));
                for(int i=0;i<bonds.size();i++){
                    var b=bonds.getCompound(i);String id=b.getString("id");
                    Component name=plain(b.getString("name"));
                    command(name,tr("pact_detail",b.getInt("tier"),b.getInt("relation"),b.getInt("deepening"),b.getInt("debt")),"pact terms "+id,tr("terms"));
                    command(tr("deepen",name),tr("pact_progress",b.getInt("progress")),"pact deepen "+id,tr("quote"));
                    command(tr("release",name),tr("pact_confirm_hint"),"pact release "+id,tr("quote"));
                    command(tr("force_release",name),tr("pact_confirm_hint"),"pact force "+id,tr("quote"));
                    if(id.equals("hastel")&&b.getInt("debt")>0)command(tr("settle"),tr("pact_confirm_hint"),"pact settle",tr("quote"));
                }
                for(int i=0;i<patrons.size();i++){
                    var b=patrons.getCompound(i);String id=b.getString("id");Component name=plain(b.getString("name"));
                    if(b.getBoolean("unpaid"))command(tr("redeem",name),tr("pact_confirm_hint"),"pact redeem "+id,tr("quote"));
                    if(!b.getBoolean("signed")){
                        command(name,tr("tier",b.getInt("tier")),"pact terms "+id,tr("terms"));
                        if(b.getBoolean("accessible")&&b.getBoolean("enabled")&&!b.getBoolean("unpaid"))
                            command(tr("contact",name),tr("pact_confirm_hint"),"pact contact "+id,tr("quote"));
                    }
                }
                var slots=serverSnapshot.getList("slots",Tag.TAG_COMPOUND);
                for(int i=0;i<slots.size();i++){
                    var slot=slots.getCompound(i);
                    add(tr("pact_slot",slot.getInt("page")+1,slot.getInt("slot")+1),
                        plain(slot.getString("patron")+" / "+slot.getString("ability")));
                }
            }
            default -> add(tr("unavailable"),Component.empty());
        }
    }
    private static Component kind(String value){return Component.translatable("message.anomalousclasses.barrier.kind."+lower(value));}
    @Override protected void init(){
        layout=ClassManagementLayout.calculate(width,height,ClassManagementNavigation.shouldReturnToProfile());
        if(ClassManagementNavigation.shouldReturnToProfile())backButton=addRenderableWidget(new MenuUi.Button(layout.backButton(),tr("back_to_profile"),button->{
            if(pending)return;start();ClassManagementNavigation.clearReturnToProfile();PacketDistributor.sendToServer(RequestProfilePayload.INSTANCE);
        }));
        changeButton=addRenderableWidget(new MenuUi.Button(layout.changeButton(),tr("change_class"),button->{
            if(pending)return;start();PacketDistributor.sendToServer(RequestClassMenuPayload.INSTANCE);
        }));
        var c=layout.content();int buttonY=c.bottom()-18,bw=Math.max(1,c.width()/4-3);
        previousButton=addRenderableWidget(new MenuUi.Button(new MenuUi.Box(c.x(),buttonY,bw,16),plain("<"),b->move(-1)));
        nextButton=addRenderableWidget(new MenuUi.Button(new MenuUi.Box(c.x()+bw+3,buttonY,bw,16),plain(">"),b->move(1)));
        refreshButton=addRenderableWidget(new MenuUi.Button(new MenuUi.Box(c.x()+2*(bw+3),buttonY,bw,16),tr("refresh"),b->request(0,NONE,0,serverPage())));
        actionButton=addRenderableWidget(new MenuUi.Button(new MenuUi.Box(c.x()+3*(bw+3),buttonY,bw,16),tr("select"),b->act()));
        visibleRows=Math.max(1,(c.height()-39)/24);offset=Math.min(offset,Math.max(0,rows.size()-visibleRows));refreshButtons();
    }
    private int serverPage(){return classId==ClassId.PUPPETEER?serverSnapshot.getInt("page"):0;}
    private int serverPages(){return classId==ClassId.PUPPETEER?Math.max(1,serverSnapshot.getInt("pages")):1;}
    private void start(){pending=true;pendingTicks=0;refreshButtons();}
    private void request(int action,UUID target,int revision,int page){
        if(pending)return;start();
        PacketDistributor.sendToServer(new ClassManagementActionPayload(profile.classIndex(),profile.revision(),action,page,target,revision));
    }
    private void move(int direction){
        if(pending)return;
        if(direction<0&&offset==0&&serverPage()>0){request(0,NONE,0,serverPage()-1);return;}
        if(direction>0&&offset+visibleRows>=rows.size()&&serverPage()+1<serverPages()){request(0,NONE,0,serverPage()+1);return;}
        offset=Math.clamp(offset+direction*visibleRows,0,Math.max(0,rows.size()-visibleRows));selected=-1;refreshButtons();
    }
    private void act(){
        if(pending||selected<0||selected>=rows.size())return;
        Row row=rows.get(selected);
        if(row.action()>=0){request(row.action(),row.target(),row.revision(),serverPage());return;}
        if(!row.command().isEmpty()&&minecraft!=null&&minecraft.getConnection()!=null){
            minecraft.getConnection().sendCommand(row.command());onClose();
        }
    }
    @Override public void tick(){
        if(pending&&++pendingTicks>=100){pending=false;status=tr("rejected");refreshButtons();}
    }
    @Override public boolean mouseClicked(double x,double y,int button){
        if(super.mouseClicked(x,y,button))return true;
        if(button!=0||pending||layout==null)return false;
        var c=layout.content();
        if(x<c.x()||x>=c.right()||y<c.y()+15||y>=c.bottom()-20)return false;
        int row=offset+(int)(y-c.y()-15)/24;
        if(row>=offset&&row<rows.size()&&row<offset+visibleRows){selected=row;refreshButtons();return true;}
        return false;
    }
    @Override public boolean mouseScrolled(double x,double y,double horizontal,double vertical){
        if(vertical!=0){move(vertical<0?1:-1);return true;}return super.mouseScrolled(x,y,horizontal,vertical);
    }
    @Override public void render(GuiGraphics graphics,int mouseX,int mouseY,float partialTick){
        renderBackground(graphics,mouseX,mouseY,partialTick);
        graphics.fill(0,0,width,height,0x70201D25);
        MenuUi.drawPanel(graphics,layout.outer());MenuUi.drawTitle(graphics,font,title,layout.outer(),width,height);
        var c=layout.content();Component className=Component.translatable("class.anomalousclasses."+classId.key());
        MenuUi.drawFit(graphics,font,Component.empty().append(className).append("   ").append(status),c.x(),c.y(),c.width(),0xFFF1E7D7);
        for(int index=offset;index<rows.size()&&index<offset+visibleRows;index++){
            int y=c.y()+15+(index-offset)*24;if(y+22>c.bottom()-20)break;
            Row row=rows.get(index);
            if(index==selected)graphics.fill(c.x(),y,c.right(),y+23,0x403F6555);
            MenuUi.drawFit(graphics,font,row.title(),c.x()+3,y+1,c.width()-6,0xFFF1E7D7);
            MenuUi.drawFit(graphics,font,row.detail(),c.x()+3,y+12,c.width()-6,0xFFBEB7AD);
        }
        for(Renderable renderable:renderables)renderable.render(graphics,mouseX,mouseY,partialTick);
    }
    private void refreshButtons(){
        if(backButton!=null)backButton.active=!pending;
        if(changeButton!=null)changeButton.active=!pending;
        if(previousButton!=null)previousButton.active=!pending&&(offset>0||serverPage()>0);
        if(nextButton!=null)nextButton.active=!pending&&(offset+visibleRows<rows.size()||serverPage()+1<serverPages());
        if(refreshButton!=null)refreshButton.active=!pending;
        if(actionButton!=null){
            Row row=selected>=0&&selected<rows.size()?rows.get(selected):null;
            boolean actionable=row!=null&&(row.action()>=0||!row.command().isEmpty());
            actionButton.active=!pending&&actionable;actionButton.setMessage(actionable?row.label():tr("select"));
        }
    }
    @Override public boolean isPauseScreen(){return false;}
}
