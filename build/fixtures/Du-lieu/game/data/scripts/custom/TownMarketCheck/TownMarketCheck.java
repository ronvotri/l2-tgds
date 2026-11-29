package custom.TownMarketCheck;
import java.util.*;
import java.util.logging.Logger;
import java.lang.reflect.Field;
import org.l2jmobius.commons.threads.ThreadPool;
import org.l2jmobius.gameserver.model.World;
import org.l2jmobius.gameserver.model.WorldObject;
import org.l2jmobius.gameserver.model.Location;
import org.l2jmobius.gameserver.model.actor.Npc;
import org.l2jmobius.gameserver.model.actor.holders.npc.FakePlayerAppearance;
import org.l2jmobius.gameserver.managers.FakePlayerStoreFactory;
import org.l2jmobius.gameserver.managers.FakePlayerStoreSupply;
import org.l2jmobius.gameserver.managers.FakePlayerBehaviorManager;
import org.l2jmobius.gameserver.model.script.Script;
/** Two read-only startup samples; no changes to stores, stock, or bot behavior. */
public class TownMarketCheck extends Script {
 private static final Logger LOG=Logger.getLogger(TownMarketCheck.class.getName());
 private final Map<Integer,Long> previous=new HashMap<>();
 private Object field(Object obj,String name)throws Exception {Field f=obj.getClass().getDeclaredField(name);f.setAccessible(true);return f.get(obj);}
 private void sample(){try {
  Map<Integer,String> groups=new HashMap<>();
  Map<?,?> bots=(Map<?,?>)field(FakePlayerBehaviorManager.getInstance(),"_bots");
  for(Map.Entry<?,?> e:bots.entrySet()) {Object pop=field(e.getValue(),"population");if(pop!=null)groups.put((Integer)e.getKey(),String.valueOf(field(pop,"name")));}
  for(int town=0;town<2;town++) {
   String name=town==0?"Giran":"Aden";int cx=town==0?82094:147450,cy=town==0?148147:26800;
   Map<String,Integer> counts=new TreeMap<>();Map<String,Integer> populations=new TreeMap<>();int moved=0,moving=0,lines=0;
   for(WorldObject obj:World.getInstance().getVisibleObjects()) {
    if(!(obj instanceof Npc))continue;Npc npc=(Npc)obj;FakePlayerAppearance app=npc.getFakePlayerAppearance();if(app==null)continue;
    if(Math.abs(npc.getX()-cx)>3500||Math.abs(npc.getY()-cy)>3500)continue;
    counts.merge("type"+app.getPrivateStoreType(),1,Integer::sum);populations.merge(groups.getOrDefault(npc.getObjectId(),"other"),1,Integer::sum);
    if(app.getStoreItems()!=null)lines+=app.getStoreItems().size();if(npc.isMoving())moving++;
    long pos=((long)npc.getX()<<32)|(npc.getY()&0xffffffffL);Long old=previous.put(npc.getObjectId(),pos);if(old!=null&&old.longValue()!=pos)moved++;
   }
   FakePlayerStoreSupply supply=FakePlayerStoreFactory.supply();int offers=supply==null?-1:supply.offers(new Location(cx,cy,0)).size();
   LOG.info("TownMarketCheck: "+name+" stores="+counts+" movingNow="+moving+" movedSinceSample="+moved+" itemLines="+lines+" supplyOffers="+offers+" populations="+populations);
  }
 }catch(Exception e){LOG.warning("TownMarketCheck: "+e);}}
 public static void main(String[] args){TownMarketCheck check=new TownMarketCheck();ThreadPool.schedule(check::sample,60000);ThreadPool.schedule(check::sample,120000);}
}
