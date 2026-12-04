package custom.ShotCycleSmoke;
import java.lang.reflect.*;import java.nio.file.*;import java.util.*;
import org.l2jmobius.commons.threads.ThreadPool;
import org.l2jmobius.gameserver.data.xml.*;
import org.l2jmobius.gameserver.managers.ItemManager;
import org.l2jmobius.gameserver.model.actor.*;
import org.l2jmobius.gameserver.model.actor.appearance.PlayerAppearance;
import org.l2jmobius.gameserver.model.actor.templates.PlayerTemplate;
import org.l2jmobius.gameserver.model.item.enums.*;
import org.l2jmobius.gameserver.model.item.instance.Item;
import org.l2jmobius.gameserver.model.script.Quest;
import org.l2jmobius.gameserver.model.skill.Skill;
/** Native activation/reload path, synthetic actors in the isolated CI world only. */
public class ShotCycleSmoke {
 static void check(boolean b,String msg){if(!b)throw new AssertionError(msg);}
 static Player player()throws Exception{Constructor<Player> c=Player.class.getDeclaredConstructor(int.class,PlayerTemplate.class,String.class,PlayerAppearance.class);c.setAccessible(true);Player p=c.newInstance(2147480900,PlayerTemplateData.getInstance().getTemplate(0),"__shot_test_unregistered",new PlayerAppearance((byte)0,(byte)0,(byte)0,false));p.setName("ShotQA");p.setXYZ(164650,-74121,-2871);return p;}
 static int count(Player p,int id){Item i=p.getInventory().getItemByItemId(id);return i==null?0:i.getCount();}
 static void toggle(Player p,int id,int state)throws Exception {
  org.l2jmobius.gameserver.network.clientpackets.RequestAutoSoulShot packet=new org.l2jmobius.gameserver.network.clientpackets.RequestAutoSoulShot();packet.init(p.getClient(),null);
  for(String name:new String[]{"_itemId","_type"}){Field f=packet.getClass().getDeclaredField(name);f.setAccessible(true);f.setInt(packet,name.equals("_itemId")?id:state);}
  Method run=packet.getClass().getDeclaredMethod("runImpl");run.setAccessible(true);run.invoke(packet);
 }
 static void run(){String error="";int cycles=0,combinations=0;Player p=null;
  try{p=player();custom.SubclassSmoke.SubclassSmoke.Client client=custom.SubclassSmoke.SubclassSmoke.client();client.setPlayer(p);p.setClient(client);int[] weapons={69,71,78,80,6364};ShotType[] types={ShotType.SOULSHOTS,ShotType.SPIRITSHOTS,ShotType.BLESSED_SPIRITSHOTS};
   for(int grade=0;grade<5;grade++)for(int kind=0;kind<3;kind++){
    int shotId=(kind==0?1463:kind==1?2510:3948)+grade;Quest.giveItems(p,weapons[grade],1);Quest.giveItems(p,shotId,1000);Item weapon=p.getInventory().getItemByItemId(weapons[grade]);p.getInventory().equipItem(weapon);check(p.getActiveWeaponInstance()==weapon,"Equip");
    Skill skill=SkillData.getInstance().getSkill(kind==0?3:1177,1);check(kind==0?skill.useSoulShot():skill.useSpiritShot(),"Probe skill shot flag");int cost=kind==0?p.getActiveWeaponItem().getSoulShotCount():p.getActiveWeaponItem().getSpiritShotCount();check(cost>0,"Shot cost");int before=count(p,shotId);toggle(p,shotId,1);check(p.getAutoSoulShot().contains(shotId),"Auto packet did not enable item");check(p.isChargedShot(types[kind])&&count(p,shotId)==before-cost,"Initial charge grade="+grade+" kind="+kind);
    if(kind==2){int unchanged=count(p,shotId);SkillData.getInstance().getSkill(3,1).activateSkill(p,List.of());p.rechargeShots(false,true);check(p.isChargedShot(types[kind])&&count(p,shotId)==unchanged,"Physical skill should leave blessed spiritshot charged");}
    for(int n=0;n<10;n++){before=count(p,shotId);skill.activateSkill(p,List.of());check(!p.isChargedShot(types[kind]),"Skill did not consume charge");org.l2jmobius.gameserver.model.actor.tasks.creature.MagicUseTask task=new org.l2jmobius.gameserver.model.actor.tasks.creature.MagicUseTask(p,new ArrayList<>(),skill,100,false);task.setCount(1);p.onMagicFinalizer(task);check(p.isChargedShot(types[kind])&&count(p,shotId)==before-cost,"Repeat charge grade="+grade+" kind="+kind+" cycle="+n);p.rechargeShots(kind==0,kind!=0);check(count(p,shotId)==before-cost,"Double consume while already charged");cycles++;}
    toggle(p,shotId,0);check(!p.getAutoSoulShot().contains(shotId),"Auto packet did not disable item");weapon.unChargeAllShots();p.getInventory().unEquipItemInBodySlot(weapon.getTemplate().getBodyPart());for(Item i:new ArrayList<>(p.getInventory().getItems()))ItemManager.destroyItem(ItemProcessType.NONE,i,p,"ShotCycleSmoke cleanup");combinations++;
   }
  }catch(Throwable t){t.printStackTrace();error=t.toString().replace("\\","/").replace("\"","'");}
  finally{if(p!=null)p.setClient(null);if(p!=null)for(Item i:new ArrayList<>(p.getInventory().getItems()))ItemManager.destroyItem(ItemProcessType.NONE,i,p,"ShotCycleSmoke cleanup");}
  try{Files.writeString(Path.of("log/ShotCycleSmoke.json"),"{\"passed\":"+error.isEmpty()+",\"grade_kind_combinations\":"+combinations+",\"native_repeat_cycles\":"+cycles+",\"error\":\""+error+"\"}");}catch(Exception t){t.printStackTrace();}
 }
 public static void main(String[] args){ThreadPool.schedule(ShotCycleSmoke::run,22000);}
}
