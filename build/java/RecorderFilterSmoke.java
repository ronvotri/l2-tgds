package custom.RecorderFilterSmoke;
import java.lang.reflect.*;import java.nio.file.*;import java.nio.charset.StandardCharsets;import java.util.*;import java.util.concurrent.*;
import org.l2jmobius.commons.threads.ThreadPool;
import org.l2jmobius.gameserver.model.actor.*;
import org.l2jmobius.gameserver.managers.PhantomManager;
import org.l2jmobius.gameserver.model.Location;
/** Runs the exact delivered recorder source in the test script loader, without enabling the production module. */
public class RecorderFilterSmoke {
 static void check(boolean b,String why){if(!b)throw new AssertionError(why);}
 static Field field(Class<?> c,String n)throws Exception{Field f=c.getDeclaredField(n);f.setAccessible(true);return f;}
 static Method method(Class<?> c,String n,Class<?>... args)throws Exception{Method m=c.getDeclaredMethod(n,args);m.setAccessible(true);return m;}
 static void run(){String error="";int cases=0;Player actor=null;Map<Integer,Object> phantoms=null;Thread writer=null;Class<?> cls=null;
  Path dir=Paths.get("log/combat-recordings");boolean made=false;
  try{
   check(!Files.exists(dir),"Disabled recorder wrote a folder");cases++;
   cls=Class.forName("modules.combatrecorder.CombatRecorderModule");
   Method create=Class.forName("custom.SubclassFlowSmoke.SubclassFlowSmoke").getDeclaredMethod("player",int.class,int.class);create.setAccessible(true);actor=(Player)create.invoke(null,0,2147468001);actor.setName("RecorderPrivateNameQA");
   Method human=method(cls,"human",Creature.class);check(human.invoke(null,actor)==actor,"Connected human excluded");cases++;
   org.l2jmobius.gameserver.network.GameClient client=actor.getClient();actor.setClient(null);check(human.invoke(null,actor)==null,"Disconnected actor recorded");actor.setClient(client);cases++;
   phantoms=(Map<Integer,Object>)field(PhantomManager.class,"_phantoms").get(PhantomManager.getInstance());Class<?> dc=Class.forName("org.l2jmobius.gameserver.managers.PhantomManager$PhantomData");Constructor<?> ctor=dc.getDeclaredConstructors()[0];ctor.setAccessible(true);Object data=ctor.newInstance(actor,new Location(0,0,-3000),null,false,null);phantoms.put(actor.getObjectId(),data);
   check(human.invoke(null,actor)==null,"Phantom recorded");phantoms.remove(actor.getObjectId());cases++;
   field(cls,"_salt").set(null,"isolated-qa-salt-not-a-player-identity".getBytes(StandardCharsets.UTF_8));Method pseudonym=method(cls,"pseudonym",int.class);String id=(String)pseudonym.invoke(null,actor.getObjectId());actor.setName("RecorderRenamedQA");check(id.equals(pseudonym.invoke(null,actor.getObjectId()))&&!id.contains(actor.getName()),"Name-dependent identity");cases++;
   String state=method(cls,"self",Player.class).invoke(null,actor).toString();check(!state.contains(actor.getName())&&!state.contains("__investigation_unregistered"),"Private identity in state");cases++;
   field(cls,"_full").setBoolean(null,true);check(human.invoke(null,actor)==null,"Quota did not pause capture");field(cls,"_full").setBoolean(null,false);cases++;
   Files.createDirectories(dir);made=true;Files.write(dir.resolve("qa-quota.keep"),new byte[]{1,2});field(cls,"_maxTotalBytes").setLong(null,1);field(cls,"_maxFileBytes").setLong(null,1);
   BlockingQueue<String> queue=(BlockingQueue<String>)field(cls,"QUEUE").get(null);queue.offer("{\"r\":\"qa\"}");final Method loop=method(cls,"writeLoop");writer=new Thread(()->{try{loop.invoke(null);}catch(Exception e){throw new RuntimeException(e);}},"IsolatedRecorderQuotaQA");writer.setDaemon(true);writer.start();long until=System.currentTimeMillis()+3000;
   while(!field(cls,"_full").getBoolean(null)&&System.currentTimeMillis()<until)Thread.sleep(25);
   check(field(cls,"_full").getBoolean(null),"Writer did not enforce total size");cases++;
   field(cls,"_stopped").setBoolean(null,true);writer.join(2500);check(!writer.isAlive(),"Recorder writer did not stop");cases++;
   try(java.util.stream.Stream<Path> files=Files.list(dir)){check(files.noneMatch(f->f.toString().endsWith(".gz")),"Writer exceeded quota");}cases++;
  }catch(Throwable t){error=t.toString().replace("\\","/").replace("\"","'");t.printStackTrace();}
  finally{try{if(cls!=null)field(cls,"_stopped").setBoolean(null,true);if(writer!=null)writer.join(2500);if(phantoms!=null&&actor!=null)phantoms.remove(actor.getObjectId());if(made){Files.deleteIfExists(dir.resolve("qa-quota.keep"));Files.delete(dir);}}catch(Exception e){error+=" cleanup: "+e.getClass().getSimpleName();}}
  try{Files.writeString(Paths.get("log/RecorderFilterSmoke.json"),"{\"passed\":"+error.isEmpty()+",\"native_cases\":"+cases+",\"error\":\""+error+"\"}");}catch(Exception e){throw new RuntimeException(e);}
 }
 public static void main(String[] args){ThreadPool.schedule(RecorderFilterSmoke::run,30000);}
}
