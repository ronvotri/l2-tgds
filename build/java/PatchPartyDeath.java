import java.lang.classfile.*;
import java.lang.classfile.instruction.ConstantInstruction;
import java.nio.file.*;
/** Preserve an owned party corpse until resurrection or normal party release.
 * Native siege resurrection and owner/party validity checks remain intact. */
public final class PatchPartyDeath {
 public static void main(String[] args)throws Exception {
  ClassFile cf=ClassFile.of();int[] hits={0};
  byte[] result=cf.transformClass(cf.parse(Files.readAllBytes(Path.of(args[0]))),ClassTransform.transformingMethodBodies(
   m->m.methodName().equalsString("handleDead"),(b,e)->{
    if(e instanceof ConstantInstruction c && Long.valueOf(60000L).equals(c.constantValue())){
     b.ldc(Long.MAX_VALUE);hits[0]++;
    }else b.with(e);
   }));
  if(hits[0]!=1||!cf.verify(result).isEmpty())throw new AssertionError("Unexpected party death layout: "+hits[0]+cf.verify(result));
  Files.write(Path.of(args[1]),result);
  System.out.println("Verified: party death idle timeout disabled; resurrection and invalid-party release preserved");
 }
}
