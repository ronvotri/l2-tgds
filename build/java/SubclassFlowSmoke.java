package custom.SubclassFlowSmoke;
import java.lang.reflect.*;import java.nio.file.*;import java.util.*;import java.util.regex.*;
import org.l2jmobius.commons.threads.ThreadPool;
import org.l2jmobius.gameserver.data.xml.*;
import org.l2jmobius.gameserver.managers.ScriptManager;
import org.l2jmobius.gameserver.model.World;
import org.l2jmobius.gameserver.model.actor.*;
import org.l2jmobius.gameserver.model.actor.instance.*;
import org.l2jmobius.gameserver.model.actor.appearance.PlayerAppearance;
import org.l2jmobius.gameserver.model.actor.templates.PlayerTemplate;
import org.l2jmobius.gameserver.model.actor.enums.player.PlayerClass;
import org.l2jmobius.gameserver.model.script.*;
import org.l2jmobius.gameserver.network.serverpackets.*;
import org.l2jmobius.gameserver.network.clientpackets.RequestBypassToServer;
public class SubclassFlowSmoke {
 public static class Client extends org.l2jmobius.gameserver.network.GameClient {
  org.l2jmobius.gameserver.util.FloodProtectors flood;Player actor;
  Client(){super(null);}
  @Override public void setPlayer(Player p){actor=p;}
  @Override public Player getPlayer(){return actor;}
  @Override public org.l2jmobius.gameserver.util.FloodProtectors getFloodProtectors(){if(flood==null)flood=new org.l2jmobius.gameserver.util.FloodProtectors(this);return flood;}
  @Override public org.l2jmobius.gameserver.network.protocol.ProtocolProfile getProtocolProfile(){return org.l2jmobius.gameserver.network.protocol.ProtocolProfile.INTERLUDE_746;}
  @Override public String getIp(){return "127.0.0.1";}
  public String html="";
  @Override public void sendPacket(ServerPacket packet){if(packet instanceof AbstractHtmlPacket){AbstractHtmlPacket h=(AbstractHtmlPacket)packet;html=h.getHtml();h.runImpl(getPlayer());}}
 }
 static void check(boolean ok,String text){if(!ok)throw new AssertionError(text);}
 static Field field(Class<?> c,String n)throws Exception{Field f=c.getDeclaredField(n);f.setAccessible(true);return f;}
 static Player player(int cls,int id)throws Exception {
  Constructor<Player> ctor=Player.class.getDeclaredConstructor(int.class,PlayerTemplate.class,String.class,PlayerAppearance.class);ctor.setAccessible(true);
  Player p=ctor.newInstance(id,PlayerTemplateData.getInstance().getTemplate(cls),"__investigation_unregistered",new PlayerAppearance((byte)0,(byte)0,(byte)0,false));p.setName("SubclassFlowQA");p.setBaseClass(cls);p.setPlayerClass(cls);p.getStat().setLevel((byte)78);p.setLang("vi");
  sun.misc.Unsafe u=(sun.misc.Unsafe)field(sun.misc.Unsafe.class,"theUnsafe").get(null);Client client=(Client)u.allocateInstance(Client.class);client.setPlayer(p);p.setClient(client);p.setXYZ(164650,-74121,-2871);return p;
 }
 static void click(Player p,String command)throws Exception {
  check(p.validateHtmlAction(command)!=-1,"HTML bypass was not registered: "+command);
  Thread.sleep(450);
  RequestBypassToServer req=new RequestBypassToServer();req.init(p.getClient(),null);field(req.getClass(),"_command").set(req,command);Method run=req.getClass().getDeclaredMethod("runImpl");run.setAccessible(true);run.invoke(req);
 }
 static String action(String html,String suffix){Matcher m=Pattern.compile("action=[\"']bypass (?:-h )?([^\"']+)[\"']").matcher(html);while(m.find())if(m.group(1).endsWith(suffix))return m.group(1);throw new AssertionError("Missing action "+suffix+": "+html);}
 static void run(){String error="";int classes=0,flows=0;List<Player> actors=new ArrayList<>();VillageMasterFighter npc=null;
  try {
   npc=new VillageMasterFighter(NpcData.getInstance().getTemplate(30109));npc.setXYZ(164650,-74121,-2871);World.getInstance().addObject(npc);
   for(PlayerClass cls:PlayerClass.values()){
    if(cls.getId()>118||cls.level()<2)continue;
    Player p=player(cls.getId(),2147479000+cls.getId());actors.add(p);
    Set<PlayerClass> choices=npc.getSubclasses(p,cls.getId());check(choices!=null&&!choices.isEmpty(),"No subclasses for "+cls);classes++;
   }
   for(int base:new int[]{2,88}){
    Player p=player(base,2147479200+base);actors.add(p);World.getInstance().addObject(p);
    QuestState fate=new QuestState(ScriptManager.getInstance().getQuest(234),p,(byte)2);QuestState mimir=new QuestState(ScriptManager.getInstance().getQuest(235),p,(byte)2);
    check(fate.isCompleted()&&mimir.isCompleted(),"Completed flags fixture");
    npc.showChatWindow(p,0);Client client=(Client)p.getClient();
    click(p,action(client.html,"Subclass 0"));
    check(client.html.contains("Học Subclass mới"),"Vietnamese menu not loaded: "+client.html);
    click(p,action(client.html,"Subclass 1"));
    String choose=action(client.html,"Subclass 4 9");click(p,choose);
    check(p.getClassIndex()==1&&p.getPlayerClass().getId()==9,"Real menu/packet add failed for base "+base+": "+client.html);flows++;
   }
   Player restored=player(88,2147480800);actors.add(restored);Quest.playerEnter(restored);
   check(restored.getQuestState("Q00234_FatesWhisper")!=null&&restored.getQuestState("Q00234_FatesWhisper").isCompleted(),"Reorin completion lost when loading DB");
   check(restored.getQuestState("Q00235_MimirsElixir")!=null&&restored.getQuestState("Q00235_MimirsElixir").isCompleted(),"Ladd completion lost when loading DB");
   custom.PlayerGuide.PlayerGuide.main(new String[0]);custom.PlayerGuide.PlayerGuide guide=new custom.PlayerGuide.PlayerGuide();guide.onCommand("lenhgame",restored,"");Client rc=(Client)restored.getClient();
   click(restored,action(rc.html,"vi_gamer quests"));click(restored,action(rc.html,"vi_gamer subcheck"));
   check(rc.html.contains("Fate's Whisper (Reorin): đã hoàn thành")&&rc.html.contains("Mimir's Elixir (Ladd): đã hoàn thành"),"Live quest diagnostic not truthful: "+rc.html);
   check(rc.html.length()<8192,"Subclass diagnostic too long for client");
   org.l2jmobius.gameserver.handler.IBypassHandler handler=org.l2jmobius.gameserver.handler.BypassHandler.getInstance().getHandler("vi_gamer");
   for(String section:new String[]{"items","hunting","custombots","quests","craft","subcheck","sagacheck","shots"})check(handler.onCommand("vi_gamer "+section,restored,null),"Handbook route blocked: "+section);
   check(!handler.onCommand("vi_gamer unknown",restored,null),"Unexpected route allowed");
  }catch(Throwable t){t.printStackTrace();error=t.toString().replace("\\","/").replace("\"","'");}
  finally {for(Player p:actors){World.getInstance().removeObject(p);p.setClient(null);}if(npc!=null)World.getInstance().removeObject(npc);}
  try{Files.writeString(Path.of("log/SubclassFlowSmoke.json"),"{\"passed\":"+error.isEmpty()+",\"class_matrix\":"+classes+",\"packet_flows\":"+flows+",\"error\":\""+error+"\"}");}catch(Exception e){e.printStackTrace();}
 }
 public static void main(String[] args){ThreadPool.schedule(SubclassFlowSmoke::run,27000);}
}
