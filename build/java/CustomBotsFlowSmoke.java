package custom.CustomBotsFlowSmoke;
import java.lang.reflect.*;import java.nio.file.*;import java.util.*;
import org.l2jmobius.commons.threads.ThreadPool;
import org.l2jmobius.gameserver.handler.*;
import org.l2jmobius.gameserver.livingpop.*;
/** Isolated CI world only: delivered board form and native design validation. */
public class CustomBotsFlowSmoke {
 static void check(boolean ok,String text){if(!ok)throw new AssertionError(text);}
 static void run(){int cases=0;String error="";
  try {
   LivingPopulationManager manager=LivingPopulationManager.getInstance();
   Object handler=CommunityBoardHandler.getInstance().getHandler("_bbscustombots");check(handler!=null,"Delivered board handler missing");
   Method form=null;for(Method m:handler.getClass().getDeclaredMethods())if(m.getName().equals("form"))form=m;
   check(form!=null,"Form missing");form.setAccessible(true);
   StringBuilder picker=new StringBuilder();form.invoke(handler,picker,manager,null,-1);
   for(int cls=0;cls<=118;cls++)if(ClassPath.tier(cls)==CustomBots.FINAL_TIER){
    check(picker.toString().contains("choose "+cls+"\""),"Missing class choice "+cls);
    StringBuilder html=new StringBuilder();form.invoke(handler,html,manager,null,cls);
    check(html.toString().contains(" class="+cls+" sex=$sex"),"Nonliteral class "+cls);
    check(!html.toString().contains("$cls"),"Unresolved class variable");
    for(int level:new int[]{1,70,80}){
     String name="QaBot"+cls+"L"+level;
     Map<String,String> args=CustomBots.args("name="+name+" class="+cls+" sex=m face=0 hair=1 color=0 greed=50 town=Giran level="+level);
     String result=manager.customAction("__custom_bot_qa","create",null,args,1);
     CustomBots.Design design=manager.customDesigns().stream().filter(d->d.name().equals(name)).findFirst().orElse(null);
     check(design!=null,"Create rejected: "+result);check(design.classId()==cls&&design.startLevel()==level,"Wrong class/level");
     manager.customAction("__other_qa","edit",name,CustomBots.args("greed=0"),1);
     check(manager.customDesigns().stream().anyMatch(d->d.equals(design)),"Foreign account changed the design");
     manager.customAction("__custom_bot_qa","create",null,CustomBots.args("name=QaExtra class="+cls),1);
     check(manager.customDesigns().stream().filter(d->d.account().equals("__custom_bot_qa")).count()==1,"Account limit lost");
     manager.customAction("__custom_bot_qa","delete",name,Map.of(),1);cases++;
    }
   }
   check(cases==93,"Expected 31 class paths");
   Method tree=manager.getClass().getDeclaredMethod("skillTree",int.class);tree.setAccessible(true);
   for(int cls:new int[]{17,98})for(int level:new int[]{70,80}){
    @SuppressWarnings("unchecked") List<SkillPlanner.Entry> entries=(List<SkillPlanner.Entry>)tree.invoke(manager,cls);
    Map<Integer,Integer> learned=new TreeMap<>();SkillPlanner.grantAll(entries,learned,level);
    check(learned.getOrDefault(1040,0)==3,"Shield rank incorrect at class/level "+cls+"/"+level+": "+learned.get(1040));
    check(learned.getOrDefault(1068,0)==3,"Might rank incorrect");
    check(learned.getOrDefault(1086,0)==2,"Haste rank incorrect");
   }
  }catch(Throwable e){error=e.toString().replace("\\","/").replace("\"","'");e.printStackTrace();}
  try{Files.writeString(Path.of("log/CustomBotsFlowSmoke.json"),"{\"passed\":"+error.isEmpty()+",\"design_cases\":"+cases+",\"error\":\""+error+"\"}");}catch(Exception e){throw new RuntimeException(e);}
 }
 public static void main(String[] args){ThreadPool.schedule(CustomBotsFlowSmoke::run,20000);}
}
