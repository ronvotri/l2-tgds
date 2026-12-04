package custom.SagaSpawnSmoke;
import java.lang.reflect.*;
import java.nio.file.*;
import java.util.*;
import org.l2jmobius.commons.threads.ThreadPool;
import org.l2jmobius.gameserver.data.xml.*;
import org.l2jmobius.gameserver.managers.*;
import org.l2jmobius.gameserver.model.*;
import org.l2jmobius.gameserver.model.actor.*;
import org.l2jmobius.gameserver.model.actor.appearance.PlayerAppearance;
import org.l2jmobius.gameserver.model.actor.templates.PlayerTemplate;
import org.l2jmobius.gameserver.model.script.*;
import quests.AbstractSagaQuest;
/** Isolated DB only; synthetic actors never saved. Never shipped in the patch. */
public class SagaSpawnSmoke {
 static Field field(String name)throws Exception{Field f=AbstractSagaQuest.class.getDeclaredField(name);f.setAccessible(true);return f;}
 static void check(boolean ok,String msg){if(!ok)throw new AssertionError(msg);}
 static class MemoryState extends QuestState {
  final Map<String,String> vars=new HashMap<>();int cond;
  MemoryState(Quest q,Player p,int c){super(q,p,(byte)1);cond=c;}
  @Override public int getCond(){return cond;}
  @Override public void setCond(int c){cond=c;}
  @Override public void setCond(int c,boolean update){cond=c;}
  @Override public boolean isCond(int c){return cond==c;}
  @Override public int getInt(String k){return Integer.parseInt(vars.getOrDefault(k,"0"));}
  @Override public void set(String k,String v){vars.put(k,v);}
  @Override public void set(String k,int v){set(k,Integer.toString(v));}
  @Override public void unset(String k){vars.remove(k);}
 }
 static Player player(int id)throws Exception{
  Constructor<Player> c=Player.class.getDeclaredConstructor(int.class,PlayerTemplate.class,String.class,PlayerAppearance.class);c.setAccessible(true);
  Player p=c.newInstance(id,PlayerTemplateData.getInstance().getTemplate(0),"__saga_test_unregistered",new PlayerAppearance((byte)0,(byte)0,(byte)0,false));p.setName("SagaQA"+id);p.setLang("vi");return p;
 }
 static Map<Npc,Integer> spawns;
 static List<Npc> owned(Player p,int id){return spawns.entrySet().stream().filter(e->e.getValue()==p.getObjectId()&&e.getKey().getId()==id&&e.getKey().isSpawned()&&!e.getKey().isDead()).map(Map.Entry::getKey).toList();}
 static void cleanup(Quest q,Player p){for(String timer:List.of("Mob_1 Timer 1","Mob_1 has despawned","Archon Hellisha has despawned","Mob_3 Timer 1","Mob_3 has despawned","Mob_2 Timer 1","Mob_2 has despawned"))q.cancelQuestTimers(timer);for(Npc n:new ArrayList<>(spawns.keySet()))if(spawns.get(n)==p.getObjectId()){spawns.remove(n);n.deleteMe();}}
 static void run(){int quests=0,cases=0;String error="";
  try{
   spawns=(Map<Npc,Integer>)field("SPAWN_LIST").get(null);
   List<Quest> sagas=new ArrayList<>();for(int id=1;id<=100;id++){Quest q=ScriptManager.getInstance().getQuest(id);if(q instanceof AbstractSagaQuest)sagas.add(q);}
   check(sagas.size()>=31,"Missing Saga scripts");
   for(Quest q:sagas){Player p=player(2147482000+quests);int[] npcs=(int[])field("_npc").get(q),mobs=(int[])field("_mob").get(q),items=(int[])field("_items").get(q);Npc tablet=new Npc(NpcData.getInstance().getTemplate(npcs[7]));p.setPlayerClass(((int[])field("_prevClass").get(q))[0]);p.setBaseClass(((int[])field("_prevClass").get(q))[0]);MemoryState st=new MemoryState(q,p,8);World.getInstance().addObject(p);
    try{
     // Reproduce saved flag after restart: no ephemeral NPC but spawned=1.
     st.set("spawned",1);check("7-02.htm".equals(q.onEvent("7-1",tablet,p)),q.getName()+": stale Iron/guardian flag did not recover");cases++;
     check(owned(p,mobs[0]).size()==1,"Guardian not spawned");check("7-03.htm".equals(q.onEvent("7-1",tablet,p))&&owned(p,mobs[0]).size()==1,"Duplicate guardian");cases++;
     st.set("spawned",0);check("7-03.htm".equals(q.onEvent("7-1",tablet,p))&&owned(p,mobs[0]).size()==1,"Old timer flag cleared during a live encounter");cases++;
     Player other=player(2147481000+quests);MemoryState otherState=new MemoryState(q,other,8);otherState.set("spawned",1);
     try{check("7-02.htm".equals(q.onEvent("7-1",tablet,other))&&owned(p,mobs[0]).size()==1&&owned(other,mobs[0]).size()==1,"Other player blocked or stole guardian");cases++;}finally{cleanup(q,other);}
     owned(p,mobs[0]).get(0).deleteMe();check("7-02.htm".equals(q.onEvent("7-1",tablet,p)),"Deleted guardian did not recover");cases++;
     Npc wrong=new Npc(NpcData.getInstance().getTemplate(npcs[0]));check(q.onEvent("7-1",wrong,p)==null,"Wrong NPC bypass");cases++;
     cleanup(q,p);st.cond=9;st.set("spawned",1);check(q.onEvent("7-1",tablet,p)==null,"Completed stage respawned");cases++;
     st.cond=8;st.set("spawned",0);q.onEvent("7-1",tablet,p);Npc duel=owned(p,mobs[0]).get(0);q.onKill(duel,p,false);check(st.cond==9&&p.getInventory().getItemByItemId(items[6])!=null,"Solo kill did not grant amulet/cond9");cases++;
     check("7-05.htm".equals(q.onTalk(tablet,p)),"Tablet did not recognize legitimate kill");q.onEvent("7-2",tablet,p);check(st.cond==10&&p.getInventory().getItemByItemId(items[6])==null,"Tablet did not consume amulet/advance");cases++;
     st.cond=8;org.l2jmobius.gameserver.model.groups.Party party=new org.l2jmobius.gameserver.model.groups.Party(p,org.l2jmobius.gameserver.model.groups.PartyDistributionType.FINDERS_KEEPERS);p.setParty(party);check("7-01.htm".equals(q.onEvent("7-1",tablet,p))&&owned(p,mobs[0]).isEmpty(),"Party should receive solo-trial feedback before summoning");cases++;p.setParty(null);q.onEvent("7-1",tablet,p);Npc grouped=owned(p,mobs[0]).get(0);p.setParty(party);q.onKill(grouped,p,false);check(st.cond==8&&p.getInventory().getItemByItemId(items[6])==null,"Native solo requirement bypassed");cases++;p.setParty(null);cleanup(q,p);
     p.setXYZ(164650,-74121,-2871);st.cond=15;st.set("spawned",1);Quest.giveItems(p,items[3],700);Method halisha=AbstractSagaQuest.class.getDeclaredMethod("giveHalishaMark",QuestState.class);halisha.setAccessible(true);halisha.invoke(q,st);check(owned(p,mobs[1]).size()==1,"Stale Halisha flag did not recover");cases++;
     int marks=p.getInventory().getItemByItemId(items[3]).getCount();halisha.invoke(q,st);check(owned(p,mobs[1]).size()==1&&p.getInventory().getItemByItemId(items[3]).getCount()==marks,"Repeated Halisha took more marks");cases++;cleanup(q,p);Quest.takeItems(p,items[3],-1);
     st.cond=17;st.set("Quest0",5);st.set("Quest1",45);st.set("Tab",1);st.set("Mob_2",123456789);Npc last=new Npc(NpcData.getInstance().getTemplate(npcs[10]));check("10-02.htm".equals(q.onEvent("10-1",last,p)),"Final encounter stale state");check(owned(p,mobs[2]).size()==1&&owned(p,npcs[4]).size()==1,"Final pair missing");cases++;
     check("10-03.htm".equals(q.onEvent("10-1",last,p))&&owned(p,mobs[2]).size()==1,"Final duplicate");cases++;
     Npc enemy=owned(p,mobs[2]).get(0);spawns.remove(enemy);enemy.deleteMe();check("10-03.htm".equals(q.onEvent("10-1",last,p)),"Live ally encounter reset");cases++;
     st.cond=18;check(q.onEvent("10-1",last,p)==null,"Reward stage encounter respawned");cases++;
     quests++;
    }finally{p.setParty(null);cleanup(q,p);Quest.takeItems(p,items[3],-1);Quest.takeItems(p,items[6],-1);World.getInstance().removeObject(p);}
   }
  }catch(Throwable t){t.printStackTrace();error=t.toString().replace("\\","/").replace("\"","'");}
  try{Files.writeString(Path.of("log/SagaSpawnSmoke.json"),"{\"passed\":"+error.isEmpty()+",\"saga_quests\":"+quests+",\"cases\":"+cases+",\"error\":\""+error+"\"}");}catch(Exception t){t.printStackTrace();}
 }
 public static void main(String[] args){ThreadPool.schedule(SagaSpawnSmoke::run,20000);}
}
