import java.lang.classfile.*;
import java.lang.classfile.instruction.InvokeInstruction;
import java.lang.constant.*;
import java.nio.file.*;
public final class PatchChatMode {
 public static void main(String[] a)throws Exception{
  var f=ClassFile.of();var owner=ClassDesc.of("org.l2jmobius.gameserver.network.serverpackets.CreatureSay");
  var helper=ClassDesc.of("org.l2jmobius.gameserver.custom.BotChatVietnamese");
  var chat=ClassDesc.of("org.l2jmobius.gameserver.network.enums.ChatType");
  var creature=ClassDesc.of("org.l2jmobius.gameserver.model.actor.Creature");
  var client=ClassDesc.of("org.l2jmobius.gameserver.network.GameClient");
  int[] count={0};
  byte[] out=f.transformClass(f.parse(Files.readAllBytes(Path.of(a[0]))),ClassTransform.transformingMethodBodies(
   m->m.methodName().equalsString("writeImpl"),(b,e)->{
    if(e instanceof InvokeInstruction i && i.owner().asSymbol().equals(helper) && i.name().equalsString("text")){
     b.aload(0).getfield(owner,"_chatType",chat).invokestatic(helper,"text",MethodTypeDesc.of(ConstantDescs.CD_String,ConstantDescs.CD_String,creature,ConstantDescs.CD_String,client,chat));count[0]++;
    }else b.with(e);
   }));
  if(count[0]!=2||!f.verify(out).isEmpty())throw new AssertionError("Invalid hook count/bytecode: "+count[0]+f.verify(out));
  Files.write(Path.of(a[1]),out);
 }
}
