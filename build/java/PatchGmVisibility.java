import java.lang.classfile.*;
import java.lang.classfile.instruction.*;
import java.lang.constant.*;
import java.nio.file.*;
import java.util.*;
import static java.lang.constant.ConstantDescs.*;

public final class PatchGmVisibility {
    public static void main(String[] args) throws Exception {
        var cf = ClassFile.of();
        var model = cf.parse(Files.readAllBytes(Path.of(args[0])));
        var player = ClassDesc.of("org.l2jmobius.gameserver.model.actor.Player");
        var access = ClassDesc.of("org.l2jmobius.gameserver.data.holders.AccessLevel");
        var helper = ClassDesc.of("org.l2jmobius.gameserver.custom.GmVisibility");
        var config = ClassDesc.of("org.l2jmobius.gameserver.config.GeneralConfig");
        String type = model.thisClass().asSymbol().displayName();
        Set<String> expected = switch (type) {
            case "Player" -> Set.of("getAccessLevel", "setAccessLevel", "createDb", "storeCharBase");
            case "CharacterSelect" -> Set.of("GM_STARTUP_INVISIBLE");
            case "EnterWorld" -> Set.of("GM_STARTUP_INVISIBLE", "GM_STARTUP_BUILDER_HIDE");
            default -> throw new IllegalArgumentException(type);
        };
        List<String> hits = new ArrayList<>();
        byte[] result = cf.transformClass(model, (cb, element) -> {
            if (!(element instanceof MethodModel method)) {
                cb.with(element);
                return;
            }
            String name = method.methodName().stringValue();
            cb.transformMethod(method, MethodTransform.transformingCode((b, e) -> {
                if (e instanceof FieldInstruction field && field.opcode() == Opcode.GETSTATIC
                        && field.owner().asSymbol().equals(config)) {
                    String key = field.name().stringValue();
                    if (name.equals("getAccessLevel") && key.equals("EVERYBODY_HAS_ADMIN_RIGHTS")) {
                        b.with(e).aload(0).invokestatic(helper, "shared", MethodTypeDesc.of(CD_boolean, CD_boolean, player));
                        hits.add(name);
                        return;
                    }
                    if (name.equals("runImpl") && expected.contains(key)) {
                        b.with(e).aload(type.equals("CharacterSelect") ? 4 : 2)
                            .invokestatic(helper, "startup", MethodTypeDesc.of(CD_boolean, CD_boolean, player));
                        hits.add(key);
                        return;
                    }
                }
                if (e instanceof InvokeInstruction call && type.equals("Player")) {
                    if (name.equals("setAccessLevel") && call.name().equalsString("getAccessLevel")
                            && call.typeSymbol().equals(MethodTypeDesc.of(access, CD_int))) {
                        b.aload(0).invokestatic(helper, "assigned", MethodTypeDesc.of(CD_int, CD_int, player));
                        hits.add(name);
                    }
                    // Save the assigned rank, never the temporary server-wide override.
                    if ((name.equals("createDb") || name.equals("storeCharBase"))
                            && call.owner().asSymbol().equals(player) && call.name().equalsString("getAccessLevel")) {
                        b.getfield(player, "_accessLevel", access).invokestatic(helper, "stored", MethodTypeDesc.of(access, access));
                        hits.add(name);
                        return;
                    }
                }
                b.with(e);
            }));
        });
        if (hits.size() != expected.size() || !expected.containsAll(hits) || !hits.containsAll(expected)
                || !cf.verify(result).isEmpty()) throw new AssertionError(type + hits + cf.verify(result));
        Files.write(Path.of(args[1]), result);
    }
}
