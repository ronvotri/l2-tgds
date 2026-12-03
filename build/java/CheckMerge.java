import java.nio.file.*;
import java.util.*;
import java.util.stream.*;
import java.lang.reflect.*;
import handlers.chat.channels.VietnameseCommands;
import org.l2jmobius.gameserver.managers.PhantomMoveAside;
import org.l2jmobius.gameserver.managers.FakePlayerChatManager;
import org.l2jmobius.gameserver.scripting.engine.ScriptExecutor;
public class CheckMerge {
 public static void main(String[] args)throws Exception{
  Path p=Path.of(args[0]),stage=p.resolve("staged/game/data/scripts"),root=p.resolve("runtime/game/data/scripts");
  java.util.Map<String,Path> all=new java.util.LinkedHashMap<>();
  for(String dir:new String[]{"game/data/scripts","game/modules"}){
   Path live=p.resolve("runtime").resolve(dir),replacements=p.resolve("staged").resolve(dir);
   try(Stream<Path> stream=Files.walk(live)){stream.filter(x->x.toString().endsWith(".java")).forEach(x->all.put(dir+"/"+live.relativize(x),x));}
   if(Files.exists(replacements))try(Stream<Path> stream=Files.walk(replacements)){stream.filter(x->x.toString().endsWith(".java")).forEach(x->all.put(dir+"/"+replacements.relativize(x),x));}
  }
  List<Path> files=new ArrayList<>(all.values());
  new ScriptExecutor().compile(files);
  for(String name:Files.readAllLines(p.resolve("core-classes.txt"))){if(!name.isBlank())Class.forName(name,false,CheckMerge.class.getClassLoader()).getDeclaredMethods();}
  for(String q:new String[]{"nhuong duong","nhường đường","ne ra","tranh ra","cho toi qua","dung chan duong"}){
   if(!PhantomMoveAside.isRequest(VietnameseCommands.order(q)))throw new AssertionError(q);
  }
  for(String q:new String[]{"move","make way","step aside","let me pass","out of the way","you're blocking"})if(!PhantomMoveAside.isRequest(q))throw new AssertionError(q);
  if(!VietnameseCommands.order("buff mana").equals("recharge"))throw new AssertionError();
  org.l2jmobius.gameserver.modules.SupportBand healing=org.l2jmobius.gameserver.modules.SupportBand.of(60,90,25);
  if(!healing.isOn()||healing.getStart()!=60||healing.getStop()!=90||healing.getCritical()!=25)throw new AssertionError("native support band");
  if(org.l2jmobius.gameserver.modules.SupportBand.off().isOn()||org.l2jmobius.gameserver.modules.ModuleSupport.bandsActive())throw new AssertionError("module support must be inactive by default");
  Class<?> campCommands=Class.forName("org.l2jmobius.gameserver.managers.PhantomPartyCommands");
  Method pullSize=campCommands.getDeclaredMethod("parsePullSize",String.class);pullSize.setAccessible(true);
  for(int count=1;count<=3;count++){
   String english="pull "+count;
   if(!VietnameseCommands.order("gom quai "+count).equals(english))throw new AssertionError("Vietnamese pull alias");
   if(((Integer)pullSize.invoke(null,english))!=count)throw new AssertionError("native pull size");
  }
  if(!VietnameseCommands.order("lap trai").equals("camp")||!VietnameseCommands.order("giai tan trai").equals("break camp")||!VietnameseCommands.order("dung gom quai").equals("stop pull"))throw new AssertionError("camp aliases");
  if(!VietnameseCommands.order("TenBot pull 3").equals("TenBot pull 3"))throw new AssertionError("directed command changed");
  for(String q:new String[]{"hát lại","hat lai","sing lai"})if(!VietnameseCommands.order(q).equals("resing"))throw new AssertionError(q);
  for(String q:new String[]{"nhảy lại","nhay lai","múa lại","mua lai","dance lai"})if(!VietnameseCommands.order(q).equals("dance"))throw new AssertionError(q);
  for(String q:new String[]{"resing","sing again","sing","dance"})if(!VietnameseCommands.order(q).equals(q))throw new AssertionError(q);
  if(!VietnameseCommands.tradeReply("chot di").equals("deal"))throw new AssertionError();
  for(String q:new String[]{"craft 2386","craft Blue Wolf Boots","order 2386","status","cancel","trade"})if(!VietnameseCommands.tradeReply(q).equals(q))throw new AssertionError("craft command rewritten: "+q);
  if(!VietnameseCommands.tradeReply("nhan do che tao").equals("trade")||!VietnameseCommands.tradeReply("kiem tra don").equals("status")||!VietnameseCommands.tradeReply("huy don che tao").equals("cancel"))throw new AssertionError("craft aliases");
  String offer=FakePlayerChatManager.partyOfferLine("Bounty Hunter",34);
  if(!offer.contains("Bạn muốn lập đội")||!offer.contains("Bounty Hunter")||!offer.contains("34"))throw new AssertionError(offer);
  Method parse=FakePlayerChatManager.class.getDeclaredMethod("parseLfp",String.class,List.class,List.class);parse.setAccessible(true);
  for(String q:new String[]{"!tim doi","!tim team","!tim pt lv 56"}){
   List<?> recruits=(List<?>)parse.invoke(null,VietnameseCommands.recruitment(q),new ArrayList<String>(),new ArrayList<String>());
   if(recruits.size()!=8)throw new AssertionError(q);
  }
  System.out.println("PASS: "+files.size()+" scripts including taming compiled; JVM verified translated core; v0.3.9 move-aside aliases and English originals; recruitment, mana and trade confirmation checked.");
 }
}
