package custom.BuffDurationSmoke;
import java.nio.file.*;
import org.l2jmobius.gameserver.data.xml.SkillData;
public class BuffDurationSmoke {
 public static void main(String[] args)throws Exception {
  int[][] probes={{1040,1,7200},{1086,1,7200},{264,1,7200},{271,1,7200},{365,1,7200},{366,1,120},{4215,1,3600},{4515,1,120},{1356,1,300}};
  String error="";
  try {for(int[] x:probes){org.l2jmobius.gameserver.model.skill.Skill skill=SkillData.getInstance().getSkill(x[0],x[1]);if(skill==null||skill.getAbnormalTime()!=x[2])throw new AssertionError(x[0]+": "+(skill==null?"null":skill.getAbnormalTime())+" != "+x[2]);}}
  catch(Throwable e){error=e.toString().replace("\\","/").replace("\"","'");}
  Files.writeString(Path.of("log/BuffDurationSmoke.json"),"{\"passed\":"+error.isEmpty()+",\"native_skill_checks\":"+probes.length+",\"error\":\""+error+"\"}");
 }
}
