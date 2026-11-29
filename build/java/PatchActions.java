import java.nio.file.*;
import java.lang.classfile.*;
import java.lang.constant.*;
public class PatchActions {
 public static void main(String[] args)throws Exception {
  ClassFile cf=ClassFile.of();
  ClassDesc owner=ClassDesc.of("org.l2jmobius.gameserver.network.clientpackets.RequestActionUse");
  ClassDesc player=ClassDesc.of("org.l2jmobius.gameserver.model.actor.Player");
  byte[] out=cf.transformClass(cf.parse(Files.readAllBytes(Path.of(args[0]))),ClassTransform.transformingMethodBodies(
   m->m.methodName().equalsString("runImpl"),CodeTransform.ofStateful(()->new CodeTransform(){
    boolean first=true;
    public void accept(CodeBuilder b,CodeElement e){
     if(first){first=false;Label open=b.newLabel(),original=b.newLabel();
      b.aload(0).getfield(owner,"_actionId",ConstantDescs.CD_int).sipush(200).if_icmpeq(open);
      b.aload(0).getfield(owner,"_actionId",ConstantDescs.CD_int).sipush(201).if_icmpeq(open);
      b.aload(0).getfield(owner,"_actionId",ConstantDescs.CD_int).sipush(202).if_icmpne(original);
      b.labelBinding(open).aload(0).invokevirtual(owner,"getPlayer",MethodTypeDesc.of(player));
      b.aload(0).getfield(owner,"_actionId",ConstantDescs.CD_int);
      b.invokestatic(ClassDesc.of("org.l2jmobius.gameserver.custom.VietnameseActions"),"open",MethodTypeDesc.of(ConstantDescs.CD_void,player,ConstantDescs.CD_int)).return_();
      b.labelBinding(original);
     }b.with(e);
    }
   })));
  if(!cf.verify(out).isEmpty())throw new AssertionError(cf.verify(out));
  Files.write(Path.of(args[1]),out);
 }
}
