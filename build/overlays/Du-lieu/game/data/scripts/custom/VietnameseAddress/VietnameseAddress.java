package custom.VietnameseAddress;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.Normalizer;
import java.util.Locale;
import java.util.logging.Logger;
import org.l2jmobius.commons.threads.ThreadPool;
import org.l2jmobius.gameserver.handler.BypassHandler;
import org.l2jmobius.gameserver.handler.IBypassHandler;
import org.l2jmobius.gameserver.handler.IVoicedCommandHandler;
import org.l2jmobius.gameserver.handler.VoicedCommandHandler;
import org.l2jmobius.gameserver.model.actor.Creature;
import org.l2jmobius.gameserver.model.actor.Player;
import org.l2jmobius.gameserver.model.events.Containers;
import org.l2jmobius.gameserver.model.events.EventType;
import org.l2jmobius.gameserver.model.events.holders.actor.player.OnPlayerLogin;
import org.l2jmobius.gameserver.model.events.listeners.ConsumerEventListener;
import org.l2jmobius.gameserver.model.script.Script;
import org.l2jmobius.gameserver.network.serverpackets.NpcHtmlMessage;

public final class VietnameseAddress extends Script implements IVoicedCommandHandler, IBypassHandler {
    private static final String KEY = "VI_CHAT_ADDRESS";
    private static final Logger LOG = Logger.getLogger(VietnameseAddress.class.getName());

    private VietnameseAddress() {
        VoicedCommandHandler.getInstance().registerHandler(this);
        BypassHandler.getInstance().registerHandler(this);
        Containers.Players().addListener(new ConsumerEventListener(Containers.Players(), EventType.ON_PLAYER_LOGIN,
            (OnPlayerLogin event) -> ThreadPool.schedule(() -> welcome(event.getPlayer()), 4000), this));
    }

    private static String fold(String text) {
        return Normalizer.normalize(text, Normalizer.Form.NFD).replaceAll("\\p{M}+", "")
            .replace('đ', 'd').replace('Đ', 'D').toLowerCase(Locale.ROOT).trim();
    }

    private static void welcome(Player player) {
        if (!player.isOnline() || player.getClient() == null || player.getClient().isDetached()) return;
        player.setLang("vi");
        String address = player.getVariables().getString(KEY, "");
        if (address.isEmpty()) show(player);
        else publish(player, address);
    }

    public static boolean answer(Player player, String text) {
        if (!player.getVariables().getString(KEY, "").isEmpty()) return false;
        String value = fold(text);
        if (value.matches("nam|trai|con trai|tui la nam|toi la nam|goi tui la ong")) return choose(player, "ong");
        if (value.matches("nu|gai|con gai|tui la nu|toi la nu|goi tui la ba")) return choose(player, "ba");
        return false;
    }

    private static void show(Player player) {
        String body = "<html><title>Cách xưng hô</title><body><center><font color=LEVEL>Chào, tui là người hướng dẫn!</font></center><br>"
            + "Bạn muốn tụi tui gọi thế nào? Chọn theo cách xưng hô ngoài đời của mình nhé.<br><br>"
            + button("Nam / trai", "nam") + button("Nữ / gái", "nu")
            + "Có thể nhắn riêng một bot: nam hoặc nu. Đổi lại bằng .xungho.<br>"
            + "Các bot sẽ xưng tui và gọi ông hoặc bà theo lựa chọn này.</body></html>";
        player.sendPacket(new NpcHtmlMessage(0, body));
    }

    private static String button(String label, String value) {
        return "<center><button value=\"" + label + "\" action=\"bypass -h vi_address " + value
            + "\" width=100 height=22 back=sek.cbui94 fore=sek.cbui92><br></center>";
    }

    private static boolean choose(Player player, String address) {
        player.getVariables().set(KEY, address);
        player.getVariables().saveNow();
        publish(player, address);
        player.sendPacket(new NpcHtmlMessage(0, "<html><body>Rồi, tui nhớ cách gọi "
            + (address.equals("ong") ? "ông" : "bà") + " rồi nha.<br>Đổi lại lúc nào cũng được bằng .xungho.</body></html>"));
        return true;
    }

    private static void publish(Player player, String address) {
        try {
            Path directory = Paths.get("../brain/player-address");
            Files.createDirectories(directory);
            String name = player.getName().replace("\\", "\\\\").replace("\"", "\\\"");
            String json = "{\"id\":" + player.getObjectId() + ",\"name\":\"" + name + "\",\"address\":\"" + address + "\"}";
            Path target = directory.resolve(player.getObjectId() + ".json");
            Path temporary = Files.createTempFile(directory, "address-", ".tmp");
            Files.write(temporary, json.getBytes(StandardCharsets.UTF_8));
            Files.move(temporary, target, StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception error) {
            LOG.warning("VietnameseAddress: " + error.getMessage());
        }
    }

    @Override public String[] getCommandList() { return new String[] {"xungho", "vi_address"}; }
    @Override public boolean onCommand(String command, Player player, String parameters) {
        if (player == null) return false;
        show(player);
        return true;
    }
    @Override public boolean onCommand(String command, Player player, Creature target) {
        if (player == null) return false;
        if (command.equals("vi_address nam")) return choose(player, "ong");
        if (command.equals("vi_address nu")) return choose(player, "ba");
        return false;
    }
    public static void main(String[] arguments) { new VietnameseAddress(); }
}
