import java.io.*;import java.lang.reflect.*;import java.util.*;import sun.misc.Unsafe;
import org.l2jmobius.gameserver.cache.HtmCache;
import org.l2jmobius.gameserver.config.*;
import org.l2jmobius.gameserver.config.custom.MultilingualSupportConfig;
import org.l2jmobius.gameserver.data.holders.AccessLevel;
import org.l2jmobius.gameserver.model.actor.Player;
public class TestHtml {
 static void set(Object o,String n,Object v)throws Exception{Field f=o.getClass().getDeclaredField(n);f.setAccessible(true);f.set(o,v);}
 static void check(boolean b,String m){if(!b)throw new AssertionError(m);}
 public static void main(String[] args)throws Exception{
  ServerConfig.DATAPACK_ROOT=new File(args[0]);ServerConfig.SCRIPT_ROOT=new File(args[0],"data/scripts");GeneralConfig.HTM_CACHE=false;
  MultilingualSupportConfig.MULTILANG_ENABLE=true;
  Field f=Unsafe.class.getDeclaredField("theUnsafe");f.setAccessible(true);Unsafe u=(Unsafe)f.get(null);
  Player p=(Player)u.allocateInstance(Player.class);set(p,"_htmlPrefix","data/lang/vi/");set(p,"_accessLevel",new AccessLevel());
  HtmCache cache=HtmCache.getInstance();
  String route="data/scripts/village_master/DarkElfChange1/30290-08.html";
  String first=cache.getHtm(p,route);
  if(args[1].equals("before")){
   check(first==null,"Expected reproducible missing English fallback");
   check(cache.getHtm(null,route)!=null,"Original page must exist");
   check(cache.getHtm(p,route)!=null,"Warm original cache masks bug");
   System.out.println("REPRODUCED: cold Vietnamese lookup returns null; opening English first masks failure");return;
  }
  check(first!=null && first.contains("Dark Wizard"),"Cold-language fallback missing");
  check(cache.getHtm(p,"data/html/villagemaster/30290.htm").contains("Đại sư"),"Existing Vietnamese must win");
  for(String page:new String[]{"30290-09.html","30290-10.html","30290-11.html","30290-23.html","30290-24.html","30290-25.html","30290-26.html"})
   check(cache.getHtm(p,"data/scripts/village_master/DarkElfChange1/"+page)!=null,"Missing "+page);
  check(cache.getHtm(p,"data/scripts/village_master/ClanMaster/9000-01.htm")!=null,"Clan fallback missing");
  check(cache.getHtm(p,"data/scripts/village_master/AllianceMaster/9001-01.htm")!=null,"Alliance fallback missing");
  check(cache.getHtm(p,"data/html/not-a-real-page.htm")==null,"Missing file must remain missing");
  check(cache.getHtm(p,"../secret")==null,"Traversal guard preserved");
  System.out.println("PASS: cold fallback, localized priority, full Dark Wizard route, clan/alliance, absent file and traversal guard");
 }
}

