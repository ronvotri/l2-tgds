package custom.ShotFlowSmoke;
import java.lang.reflect.*;import java.nio.file.*;import java.util.*;
import org.l2jmobius.commons.threads.ThreadPool;
import org.l2jmobius.gameserver.data.xml.*;
import org.l2jmobius.gameserver.model.actor.*;
import org.l2jmobius.gameserver.model.actor.instance.Monster;
import org.l2jmobius.gameserver.model.item.enums.*;
import org.l2jmobius.gameserver.model.item.instance.Item;
import org.l2jmobius.gameserver.managers.ItemManager;
import org.l2jmobius.gameserver.model.script.Quest;
import org.l2jmobius.gameserver.model.skill.Skill;
import org.l2jmobius.gameserver.model.actor.tasks.creature.MagicUseTask;
public class ShotFlowSmoke {
 static void check(boolean b,String s){if(!b)throw new AssertionError(s);}
 static int count(Player p,int id){Item item=p.getInventory().getItemByItemId(id);return item==null?0:item.getCount();}
 static void run(){String error="";Player p=null;Monster target=null;int casts=0;
  try{
   Method create=custom.SubclassFlowSmoke.SubclassFlowSmoke.class.getDeclaredMethod("player",int.class,int.class);create.setAccessible(true);p=(Player)create.invoke(null,13,2147479500);p.spawnMe();
   target=new Monster(NpcData.getInstance().getTemplate(20001));target.setXYZ(p.getX()+20,p.getY(),p.getZ());target.setInvul(true);target.spawnMe();
   Method toggle=custom.ShotCycleSmoke.ShotCycleSmoke.class.getDeclaredMethod("toggle",Player.class,int.class,int.class);toggle.setAccessible(true);
   int[] weapons={69,71,78,80,6364};
   for(int grade=0;grade<5;grade++){
    int id=3948+grade;Quest.giveItems(p,weapons[grade],1);Quest.giveItems(p,id,500);Item w=p.getInventory().getItemByItemId(weapons[grade]);p.getInventory().equipItem(w);int cost=p.getActiveWeaponItem().getSpiritShotCount();toggle.invoke(null,p,id,1);
    for(int skillId:new int[]{1177,1011})for(int cycle=0;cycle<5;cycle++){
     p.setCurrentMp(p.getMaxMp());p.setCurrentHp(p.getMaxHp());p.setTarget(skillId==1011?p:target);Skill skill=SkillData.getInstance().getSkill(skillId,1);int before=count(p,id);
     MagicUseTask task=new MagicUseTask(p,new ArrayList<>(List.of(skillId==1011?p:target)),skill,1,false);
     p.onMagicHitTimer(task);Thread.sleep(80);
     check(task.getCount()==1,"Cast did not execute");check(p.isChargedShot(ShotType.BLESSED_SPIRITSHOTS),"No recharge after actual hit/finalizer skill="+skillId+" grade="+grade);check(count(p,id)==before-cost,"Unexpected ammo count grade="+grade+" skill="+skillId+" cycle="+cycle+" before="+before+" after="+count(p,id));casts++;
    }
    toggle.invoke(null,p,id,0);w.unChargeAllShots();p.getInventory().unEquipItemInBodySlot(w.getTemplate().getBodyPart());for(Item item:new ArrayList<>(p.getInventory().getItems()))ItemManager.destroyItem(ItemProcessType.NONE,item,p,"ShotFlowSmoke cleanup");
   }
  }catch(Throwable t){t.printStackTrace();error=t.toString().replace("\\","/").replace("\"","'");}
  finally{if(target!=null)target.deleteMe();if(p!=null){p.decayMe();p.setClient(null);for(Item item:new ArrayList<>(p.getInventory().getItems()))ItemManager.destroyItem(ItemProcessType.NONE,item,p,"ShotFlowSmoke cleanup");}}
  try{Files.writeString(Path.of("log/ShotFlowSmoke.json"),"{\"passed\":"+error.isEmpty()+",\"casts\":"+casts+",\"error\":\""+error+"\"}");}catch(Exception e){e.printStackTrace();}
 }
 public static void main(String[] args){ThreadPool.schedule(ShotFlowSmoke::run,31000);}
}
