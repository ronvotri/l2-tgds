package custom.SubclassSmoke;
import java.lang.reflect.*;import java.nio.file.*;import java.util.*;
import org.l2jmobius.commons.threads.ThreadPool;
import org.l2jmobius.gameserver.data.xml.*;
import org.l2jmobius.gameserver.managers.*;
import org.l2jmobius.gameserver.model.actor.*;
import org.l2jmobius.gameserver.model.actor.instance.*;
import org.l2jmobius.gameserver.model.actor.appearance.PlayerAppearance;
import org.l2jmobius.gameserver.model.actor.templates.PlayerTemplate;
import org.l2jmobius.gameserver.model.item.enums.ItemProcessType;
import org.l2jmobius.gameserver.model.item.instance.Item;
import org.l2jmobius.gameserver.model.script.*;
import org.l2jmobius.gameserver.network.GameClient;
import org.l2jmobius.gameserver.network.serverpackets.ServerPacket;
/** Real quest turn-ins and NPC subclass bypass in a throwaway DB; no real account loaded. */
public class SubclassSmoke {
 public static class Client extends GameClient {
  org.l2jmobius.gameserver.util.FloodProtectors flood;
  Player actor;
  @Override public void setPlayer(Player p){actor=p;}
  @Override public Player getPlayer(){return actor;}
  Client(){super(null);}
  @Override public void sendPacket(ServerPacket p){}
  @Override public org.l2jmobius.gameserver.util.FloodProtectors getFloodProtectors(){if(flood==null)flood=new org.l2jmobius.gameserver.util.FloodProtectors(this);return flood;}
  @Override public org.l2jmobius.gameserver.network.protocol.ProtocolProfile getProtocolProfile(){return org.l2jmobius.gameserver.network.protocol.ProtocolProfile.INTERLUDE_746;}
  @Override public String getIp(){return "127.0.0.1";}
 }
 public static Client client()throws Exception{Field f=sun.misc.Unsafe.class.getDeclaredField("theUnsafe");f.setAccessible(true);return (Client)((sun.misc.Unsafe)f.get(null)).allocateInstance(Client.class);}
 static void check(boolean b,String m){if(!b)throw new AssertionError(m);}
 static Player player()throws Exception{Constructor<Player> c=Player.class.getDeclaredConstructor(int.class,PlayerTemplate.class,String.class,PlayerAppearance.class);c.setAccessible(true);Player p=c.newInstance(2147480800,PlayerTemplateData.getInstance().getTemplate(0),"__subclass_test_unregistered",new PlayerAppearance((byte)0,(byte)0,(byte)0,false));p.setName("SubclassQA");p.setBaseClass(2);p.setPlayerClass(2);p.getStat().setLevel((byte)75);Client client=client();client.setPlayer(p);p.setClient(client);return p;}
 static void run(){Player p=null;String error="";int cases=0;
  try{
   p=player();VillageMasterFighter master=new VillageMasterFighter(NpcData.getInstance().getTemplate(30109));Method gate=VillageMaster.class.getDeclaredMethod("checkQuests",Player.class);gate.setAccessible(true);
   check(!(Boolean)gate.invoke(master,p),"Unfinished quests accepted");cases++;
   Quest q234=ScriptManager.getInstance().getQuest(234);QuestState fate=new QuestState(q234,p,(byte)0);fate.startQuest();fate.setInternal("weaponId","78");fate.setInternal("bypass","1");Quest.giveItems(p,78,1);
   q234.onEvent("selectAGrade_80",new Npc(NpcData.getInstance().getTemplate(31002)),p);check(fate.isCompleted()&&p.getInventory().getItemByItemId(5011)!=null,"Reorin turn-in did not complete");cases++;
   check(!(Boolean)gate.invoke(master,p),"One quest only accepted");cases++;
   Quest q235=ScriptManager.getInstance().getQuest(235);QuestState mimir=new QuestState(q235,p,(byte)0);mimir.startQuest();Quest.giveItems(p,6319,1);Quest.giveItems(p,5905,1);
   check(!(Boolean)gate.invoke(master,p),"Elixir in bag incorrectly counts as completed quest");cases++;
   q235.onEvent("30721-16.htm",new Npc(NpcData.getInstance().getTemplate(30721)),p);check(mimir.isCompleted()&&p.getInventory().getItemByItemId(6319)==null,"Ladd final turn-in did not complete");cases++;
   check((Boolean)gate.invoke(master,p),"Both completed quests rejected");cases++;
   master.onBypassFeedback(p,"Subclass 4 9");check(p.getTotalSubClasses()==1&&p.getClassIndex()==1&&p.getPlayerClass().getId()==9,"NPC failed to add/switch valid subclass");cases++;
   p.setActiveClass(0);check(p.getClassIndex()==0&&p.getPlayerClass().getId()==2,"Return to main class");cases++;
  }catch(Throwable t){t.printStackTrace();error=t.toString().replace("\\","/").replace("\"","'");}
  finally{if(p!=null){p.setClient(null);for(Item i:new ArrayList<>(p.getInventory().getItems()))ItemManager.destroyItem(ItemProcessType.NONE,i,p,"SubclassSmoke cleanup");}}
  try{Files.writeString(Path.of("log/SubclassSmoke.json"),"{\"passed\":"+error.isEmpty()+",\"native_cases\":"+cases+",\"error\":\""+error+"\"}");}catch(Exception t){t.printStackTrace();}
 }
 public static void main(String[] args){ThreadPool.schedule(SubclassSmoke::run,24000);}
}
