import java.lang.classfile.*;
import java.nio.file.*;
public final class PatchNullLocale {
 public static void main(String[] args)throws Exception {
  ClassFile f=ClassFile.of();
  byte[] result=f.transformClass(f.parse(Files.readAllBytes(Path.of(args[0]))),
   ClassTransform.transformingMethodBodies(m->m.methodName().equalsString("getLocalisation"),
    CodeTransform.ofStateful(()->new CodeTransform(){
     private boolean started;
     public void accept(CodeBuilder b,CodeElement e){
      if(!started){started=true;b.aload(1).ifThen(Opcode.IFNULL,x->x.aconst_null().areturn());}
      b.with(e);
     }
    })));
  if(!f.verify(result).isEmpty())throw new AssertionError(f.verify(result));
  Files.write(Path.of(args[1]),result);
 }
}
