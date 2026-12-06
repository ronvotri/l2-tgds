package custom.PartyDeathSmoke;
import java.lang.reflect.*;import java.nio.file.*;
import org.l2jmobius.commons.threads.ThreadPool;
import org.l2jmobius.gameserver.managers.*;
import org.l2jmobius.gameserver.data.xml.PlayerTemplateData;
import org.l2jmobius.gameserver.model.actor.Player;
import org.l2jmobius.gameserver.model.actor.templates.PlayerTemplate;
import org.l2jmobius.gameserver.model.actor.appearance.PlayerAppearance;
import org.l2jmobius.gameserver.model.groups.*;
/** Native party death handler in an isolated world; no resurrection rewards or item grants. */
public class PartyDeathSmoke {
 static void check(boolean b,String s){if(!b)throw new AssertionError(s);}
 static void set(Object o,String n,Object v)throws Exception{Field f=o.getClass().getDeclaredField(n);f.setAccessible(true);f.set(o,v);}
 static Player actor(int id,String name)throws Exception{
  Constructor<Player> c=Player.class.getDeclaredConstructor(int.class,PlayerTemplate.class,String.class,PlayerAppearance.class);c.setAccessible(true);
  Player p=c.newInstance(id,PlayerTemplateData.getInstance().getTemplate(0),"__party_death_qa",new PlayerAppearance((byte)0,(byte)0,(byte)0,false));
  p.setName(name);p.setBaseClass(0);p.setPlayerClass(0);p.setXYZ(83400,147900,-3400);p.setOnlineStatus(true,false);return p;
 }
 static void run(){String error="";int cases=0;Player owner=null,bot=null;
  try{
   owner=actor(2147477001,"QaPartyOwner");bot=actor(2147477002,"QaPartyDead");
   Party party=new Party(owner,PartyDistributionType.RANDOM);owner.setParty(party);bot.setParty(party);party.addPartyMember(bot);
   Class<?> member=Class.forName("org.l2jmobius.gameserver.managers.PhantomPartyManager$Member");
   Constructor<?> ctor=member.getDeclaredConstructor(Player.class,PhantomManager.PartyRole.class);ctor.setAccessible(true);
   Object state=ctor.newInstance(bot,PhantomManager.PartyRole.WARRIOR);set(state,"owner",owner);set(state,"partied",true);
   Method dead=PhantomPartyManager.class.getDeclaredMethod("handleDead",member,long.class);dead.setAccessible(true);
   bot.setDead(true);long now=System.currentTimeMillis();
   for(long elapsed:new long[]{1000L,61000L,3600000L}){
    set(state,"deadSince",now-elapsed);dead.invoke(PhantomPartyManager.getInstance(),state,now);
    check(bot.isDead()&&bot.getParty()==party&&party.getMembers().contains(bot),"Dead recruit removed or revived at "+elapsed);cases++;
   }
   bot.doRevive();check(!bot.isDead()&&bot.getParty()==party,"Resurrection lost party");cases++;
   bot.setDead(true);owner.setOnlineStatus(false,false);set(state,"deadSince",now-61000L);dead.invoke(PhantomPartyManager.getInstance(),state,now);
   check(bot.getParty()==null&&!party.getMembers().contains(bot),"Offline owner release blocked");cases++;
  }catch(Throwable e){error=e.toString().replace("\\","/").replace("\"","'");e.printStackTrace();}
  finally{if(owner!=null)owner.setOnlineStatus(false,false);if(bot!=null)bot.setOnlineStatus(false,false);}
  try{Files.writeString(Path.of("log/PartyDeathSmoke.json"),"{\"passed\":"+error.isEmpty()+",\"native_cases\":"+cases+",\"error\":\""+error+"\"}");}catch(Exception e){throw new RuntimeException(e);}
 }
 public static void main(String[] args){ThreadPool.schedule(PartyDeathSmoke::run,25000);}
}
