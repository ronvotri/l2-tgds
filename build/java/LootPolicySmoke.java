package custom.LootPolicySmoke;
import java.lang.reflect.*;import java.nio.file.*;import java.util.*;
import org.l2jmobius.commons.threads.ThreadPool;
import org.l2jmobius.gameserver.custom.LootToPlayers;
import org.l2jmobius.gameserver.data.xml.PlayerTemplateData;
import org.l2jmobius.gameserver.data.xml.NpcData;
import org.l2jmobius.gameserver.managers.PhantomManager;
import org.l2jmobius.gameserver.managers.ItemManager;
import org.l2jmobius.gameserver.model.Location;
import org.l2jmobius.gameserver.model.World;
import org.l2jmobius.gameserver.model.actor.Player;
import org.l2jmobius.gameserver.model.actor.appearance.PlayerAppearance;
import org.l2jmobius.gameserver.model.actor.instance.Monster;
import org.l2jmobius.gameserver.model.actor.templates.PlayerTemplate;
import org.l2jmobius.gameserver.model.groups.*;
import org.l2jmobius.gameserver.model.item.instance.Item;
import org.l2jmobius.gameserver.model.item.enums.ItemProcessType;
import org.l2jmobius.gameserver.model.script.Script;
/** One-shot QA only. Never creates an account or saves a character; removed after verification. */
public class LootPolicySmoke extends Script {
 static Field field(Class<?> c,String n)throws Exception{Field f=c.getDeclaredField(n);f.setAccessible(true);return f;}
 static void check(boolean b,String msg){if(!b)throw new AssertionError(msg);}
 static Player player(int id,String name)throws Exception{
  Constructor<Player> c=Player.class.getDeclaredConstructor(int.class,PlayerTemplate.class,String.class,PlayerAppearance.class);c.setAccessible(true);
  Player p=c.newInstance(id,PlayerTemplateData.getInstance().getTemplate(0),"__loot_test_unregistered",new PlayerAppearance((byte)0,(byte)0,(byte)0,false));p.setName(name);p.setXYZ(0,0,-3000);return p;
 }
 static int count(Player p,int id){Item i=p.getInventory().getItemByItemId(id);return i==null?0:i.getCount();}
 static void run(){List<Player> actors=new ArrayList<>();List<Item> loose=new ArrayList<>();Map<Integer,Object> phantoms=null;Field enabled=null;boolean old=false;String result;
  try{
   enabled=field(LootToPlayers.class,"enabled");old=enabled.getBoolean(null);enabled.setBoolean(null,true);
   Player human=player(2147483001,"LootQA_Human"),bot=player(2147483002,"LootQA_Bot");actors.add(human);actors.add(bot);
   PhantomManager pm=PhantomManager.getInstance();phantoms=(Map<Integer,Object>)field(PhantomManager.class,"_phantoms").get(pm);
   Class<?> dc=Class.forName("org.l2jmobius.gameserver.managers.PhantomManager$PhantomData");Constructor<?> ctor=dc.getDeclaredConstructors()[0];ctor.setAccessible(true);
   Object data=ctor.newInstance(bot,new Location(0,0,-3000),null,false,null);field(dc,"dormant").setBoolean(data,true);phantoms.put(bot.getObjectId(),data);
   Party party=new Party(human,PartyDistributionType.FINDERS_KEEPERS);party.getMembers().add(bot);human.setParty(party);bot.setParty(party);
   Monster source=new Monster(NpcData.getInstance().getTemplate(20001));source.setXYZ(0,0,-3000);
   int expected=0,cases=0;
   for(boolean living:new boolean[]{false,true}){
    field(dc,"livingBotId").setLong(data,living?99999999L:0L);
    check(pm.isPhantom(bot)&&pm.isLivingPopulation(bot)==living,"Real bot classification");
    for(PartyDistributionType mode:PartyDistributionType.values()){
     field(Party.class,"_distributionType").set(party,mode);
     Item item=ItemManager.createItem(ItemProcessType.LOOT,17,3,bot);loose.add(item);party.distributeItem(bot,item);expected+=3;cases++;
     check(count(human,17)==expected&&count(bot,17)==0,"Ground pickup "+mode+" living="+living);
     party.distributeItem(bot,17,2,true,source);expected+=2;cases++;
     check(count(human,17)==expected&&count(bot,17)==0,"Spoil "+mode+" living="+living);
    }
   }
   int coins=count(human,57);Item adena=ItemManager.createItem(ItemProcessType.LOOT,57,101,bot);loose.add(adena);party.distributeItem(bot,adena);cases++;
   check(count(human,57)==coins+101&&count(bot,57)==0,"Adena split real inventory");
   java.util.concurrent.atomic.AtomicBoolean denied=new java.util.concurrent.atomic.AtomicBoolean(true);
   Constructor<org.l2jmobius.gameserver.modules.ModuleLoot> moduleCtor=org.l2jmobius.gameserver.modules.ModuleLoot.class.getDeclaredConstructor(org.l2jmobius.gameserver.modules.ModuleHandles.class);moduleCtor.setAccessible(true);
   org.l2jmobius.gameserver.modules.ModuleLoot module=moduleCtor.newInstance(new org.l2jmobius.gameserver.modules.ModuleHandles("LootPolicySmoke"));
   module.onLootShare((receiver,team,id)->denied.get()&&receiver==human?Boolean.FALSE:null);
   for(int id:new int[]{17,57}){
    int before=count(human,id);Item blocked=ItemManager.createItem(ItemProcessType.LOOT,id,7,bot);loose.add(blocked);party.distributeItem(bot,blocked);
    check(blocked.isSpawned()&&blocked.getCount()==7&&count(human,id)==before&&count(bot,id)==0,"Module denial ignored for "+id);blocked.decayMe();cases++;
   }
   denied.set(false);
   human.setXYZ(5000,0,-3000);Item far=ItemManager.createItem(ItemProcessType.LOOT,17,7,bot);loose.add(far);party.distributeItem(bot,far);cases++;
   check(far.isSpawned()&&far.getCount()==7&&count(bot,17)==0,"No receiver: restored ground item");far.decayMe();
   human.setXYZ(0,0,-3000);enabled.setBoolean(null,false);field(Party.class,"_distributionType").set(party,PartyDistributionType.FINDERS_KEEPERS);
   Item off=ItemManager.createItem(ItemProcessType.LOOT,17,4,bot);loose.add(off);party.distributeItem(bot,off);cases++;
   check(count(bot,17)==4&&count(human,17)==expected,"OFF native finder behavior");
   result="{\"passed\":true,\"native_inventory_cases\":"+cases+",\"phantom_and_living\":true,\"all_modes_and_spoil\":true,\"adena_and_no_receiver\":true,\"off_restores_native\":true}";
  }catch(Throwable e){e.printStackTrace();result="{\"passed\":false,\"error\":\""+e.toString().replace("\\","/").replace("\"","'")+"\"}";}
  finally{
   try{if(enabled!=null)enabled.setBoolean(null,old);if(phantoms!=null)for(Player p:actors)phantoms.remove(p.getObjectId());
    Set<Integer> seen=new HashSet<>();for(Player p:actors){p.setParty(null);for(Item i:p.getInventory().getItems())if(seen.add(i.getObjectId()))ItemManager.destroyItem(ItemProcessType.LOOT,i,p,"LootPolicySmoke cleanup");}
    for(Item i:loose)if(seen.add(i.getObjectId())&&World.getInstance().findObject(i.getObjectId())==i){if(i.isSpawned())i.decayMe();ItemManager.destroyItem(ItemProcessType.LOOT,i,null,"LootPolicySmoke cleanup");}
   }catch(Throwable e){e.printStackTrace();}
  }
  try{Files.writeString(Path.of("log/LootPolicySmoke.json"),result);}catch(Exception e){e.printStackTrace();}
 }
 public static void main(String[] args){ThreadPool.schedule(LootPolicySmoke::run,15000);}
}
