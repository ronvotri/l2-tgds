package custom.Update12Smoke;
import java.nio.file.*;import java.lang.reflect.*;import java.util.*;
import org.l2jmobius.commons.threads.ThreadPool;
import org.l2jmobius.gameserver.data.xml.SkillData;
import org.l2jmobius.gameserver.model.stats.*;
import org.l2jmobius.gameserver.model.skill.Skill;
import org.l2jmobius.gameserver.livingpop.*;
import org.l2jmobius.gameserver.modules.LootShareRules;
/** Actual 0.5.19 combat and class-weapon rules in a fresh test world only. */
public class Update12Smoke {
 static void check(boolean ok,String why){if(!ok)throw new AssertionError(why);}
 static void run(){int cases=0;String error="";
  try{
   check(HitChance.permille(0,1.0)==880,"Equal accuracy");cases++;
   check(HitChance.permille(-1000,1.0)==275,"Accuracy floor");cases++;
   check(HitChance.permille(1000,1.0)==980,"Accuracy ceiling");cases++;
   for(int id:new int[]{1,3,101,260}){Skill s=SkillData.getInstance().getSkill(id,1);check(s!=null&&Formulas.soulshotDoublesSkillPower(s),"Retail shot skill "+id);cases++;}
   for(int id:new int[]{36,1177,4001}){Skill s=SkillData.getInstance().getSkill(id,1);check(s!=null&&!Formulas.soulshotDoublesSkillPower(s),"Unintended shot power boost "+id);cases++;}
   check(!Formulas.soulshotDoublesSkillPower(null),"Null skill");cases++;
   check(WeaponRules.load(Paths.get("modules/living-population/data/class_weapons.tsv")),"Delivered weapon table");
   Method path=WeaponRules.class.getDeclaredMethod("pathAllows",int.class,int.class,String.class);path.setAccessible(true);
   for(int[] row:new int[][]{{0,2},{0,3},{7,8},{22,23},{35,36}}){check(!(Boolean)path.invoke(null,row[0],row[1],"BOW"),"Melee path offered bow "+row[1]);cases++;}
   for(int[] row:new int[][]{{7,9},{22,24},{35,37}}){check((Boolean)path.invoke(null,row[0],row[1],"BOW"),"Archer path rejected bow");check(!(Boolean)path.invoke(null,row[0],row[1],"DAGGER"),"Archer path offered dagger");cases+=2;}
   check(LootShareRules.decide(Arrays.asList(true),false),"Explicit allow");check(!LootShareRules.decide(Arrays.asList(false),true),"Explicit deny");cases+=2;
   Method make=Class.forName("custom.SubclassFlowSmoke.SubclassFlowSmoke").getDeclaredMethod("player",int.class,int.class);make.setAccessible(true);
   org.l2jmobius.gameserver.model.actor.Player cleric=(org.l2jmobius.gameserver.model.actor.Player)make.invoke(null,15,2147468101);cleric.getStat().setLevel((byte)30);
   cleric.addSkill(SkillData.getInstance().getSkill(1011,1));cleric.addSkill(SkillData.getInstance().getSkill(1015,1));cleric.setCurrentMp(cleric.getMaxMp());
   Class<?> member=Class.forName("org.l2jmobius.gameserver.managers.PhantomPartyManager$Member");Constructor<?> mc=member.getDeclaredConstructor(org.l2jmobius.gameserver.model.actor.Player.class,org.l2jmobius.gameserver.managers.PhantomManager.PartyRole.class);mc.setAccessible(true);Object state=mc.newInstance(cleric,org.l2jmobius.gameserver.managers.PhantomManager.PartyRole.HEALER);
   Class<?> support=Class.forName("org.l2jmobius.gameserver.managers.PhantomPartySupport");Constructor<?> sc=support.getDeclaredConstructor(org.l2jmobius.gameserver.managers.PhantomPartyManager.class);sc.setAccessible(true);Object helper=sc.newInstance(org.l2jmobius.gameserver.managers.PhantomPartyManager.getInstance());
   Method light=support.getDeclaredMethod("lightHeal",member);light.setAccessible(true);check(((Skill)light.invoke(helper,state)).getId()==1011,"Low Cleric routine Heal");cases++;
   Method emergency=support.getDeclaredMethod("emergencyHeal",member);emergency.setAccessible(true);check(((Skill)emergency.invoke(helper,state)).getId()==1015,"Low Cleric emergency Battle Heal");cases++;
  }catch(Throwable t){error=t.toString().replace("\\","/").replace("\"","'");t.printStackTrace();}
  try{Files.writeString(Paths.get("log/Update12Smoke.json"),"{\"passed\":"+error.isEmpty()+",\"native_cases\":"+cases+",\"error\":\""+error+"\"}");}catch(Exception e){throw new RuntimeException(e);}
 }
 public static void main(String[] args){ThreadPool.schedule(Update12Smoke::run,22000);}
}
