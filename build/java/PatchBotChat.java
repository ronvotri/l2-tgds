import java.lang.classfile.*;
import java.lang.classfile.instruction.FieldInstruction;
import java.lang.constant.*;
import java.nio.file.*;

public final class PatchBotChat {
    public static void main(String[] args) throws Exception {
        ClassFile file = ClassFile.of();
        ClassDesc owner = ClassDesc.of("org.l2jmobius.gameserver.network.serverpackets.CreatureSay");
        ClassDesc creature = ClassDesc.of("org.l2jmobius.gameserver.model.actor.Creature");
        ClassDesc client = ClassDesc.of("org.l2jmobius.gameserver.network.GameClient");
        byte[] result = file.transformClass(file.parse(Files.readAllBytes(Path.of(args[0]))),
            ClassTransform.transformingMethodBodies(method -> method.methodName().equalsString("writeImpl"), (builder, element) -> {
                builder.with(element);
                if (element instanceof FieldInstruction field && field.opcode() == Opcode.GETFIELD
                    && field.field().name().equalsString("_text") && field.owner().asSymbol().equals(owner)) {
                    builder.aload(0).getfield(owner, "_sender", creature);
                    builder.aload(0).getfield(owner, "_senderName", ConstantDescs.CD_String);
                    builder.aload(1).invokestatic(ClassDesc.of("org.l2jmobius.gameserver.custom.BotChatVietnamese"), "text",
                        MethodTypeDesc.of(ConstantDescs.CD_String, ConstantDescs.CD_String, creature, ConstantDescs.CD_String, client));
                }
            }));
        if (!file.verify(result).isEmpty()) throw new IllegalStateException(file.verify(result).toString());
        Files.write(Path.of(args[1]), result);
    }
}
