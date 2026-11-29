package custom.VietnameseChat;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.DirectoryStream;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.text.Normalizer;
import java.util.Base64;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.logging.Logger;

import org.l2jmobius.commons.network.ReadableBuffer;
import org.l2jmobius.commons.threads.ThreadPool;
import org.l2jmobius.gameserver.model.World;
import org.l2jmobius.gameserver.model.actor.Player;
import org.l2jmobius.gameserver.model.script.Script;
import org.l2jmobius.gameserver.network.clientpackets.Say2;
import org.l2jmobius.gameserver.network.enums.ChatType;

/** Unicode composer for the owner's local character; ordinary Say2 rules still apply. */
public class VietnameseChat extends Script
{
    private static final Logger LOG = Logger.getLogger(VietnameseChat.class.getName());
    private static final Path QUEUE = Path.of("viet-chat").toAbsolutePath().normalize();
    private static final Set<String> CHANNELS = Set.of("GENERAL", "SHOUT", "WHISPER", "PARTY", "CLAN", "TRADE", "ALLIANCE");
    private final ScheduledFuture<?> poller;
    private long lastSent;

    private VietnameseChat() throws Exception
    {
        Files.createDirectories(QUEUE);
        poller = ThreadPool.scheduleAtFixedRate(this::poll, 500, 200);
        LOG.info("VietnameseChat: Unicode composer ready for Lonelybaby; standard Say2 validation enabled.");
    }

    public static ByteBuffer encode(String text, int channel, String target)
    {
        byte[] body = (text + "\0").getBytes(StandardCharsets.UTF_16LE);
        byte[] recipient = (target + "\0").getBytes(StandardCharsets.UTF_16LE);
        ByteBuffer buffer = ByteBuffer.allocate(body.length + 4 + recipient.length).order(ByteOrder.LITTLE_ENDIAN);
        buffer.put(body).putInt(channel);
        if (channel == ChatType.WHISPER.getClientId())
        {
            buffer.put(recipient);
        }
        return buffer.flip();
    }

    private void poll()
    {
        try (DirectoryStream<Path> entries = Files.newDirectoryStream(QUEUE, "*.req"))
        {
            int handled = 0;
            for (Path request : entries)
            {
                if (++handled > 5) break;
                handle(request);
            }
        }
        catch (Exception error)
        {
            LOG.warning("VietnameseChat: " + error.getMessage());
        }
    }

    private void handle(Path request)
    {
        String id = request.getFileName().toString().replace(".req", "");
        if (!id.matches("[a-f0-9]{32}")) return;
        String result;
        try
        {
            if (Files.size(request) > 4096) throw new IllegalArgumentException("Tin nhắn quá dài.");
            List<String> lines = Files.readAllLines(request, StandardCharsets.UTF_8);
            if (lines.size() != 5 || !lines.get(0).equals("L2VI1")) throw new IllegalArgumentException("Dữ liệu chat không hợp lệ.");
            if (Math.abs(System.currentTimeMillis() - Long.parseLong(lines.get(4))) > 120000) throw new IllegalArgumentException("Tin nhắn đã hết hạn; hãy gửi lại.");
            String channel = lines.get(1);
            if (!CHANNELS.contains(channel)) throw new IllegalArgumentException("Kênh chat không hợp lệ.");
            String target = new String(Base64.getDecoder().decode(lines.get(2)), StandardCharsets.UTF_8);
            String text = Normalizer.normalize(new String(Base64.getDecoder().decode(lines.get(3)), StandardCharsets.UTF_8), Normalizer.Form.NFC).trim();
            if (text.isEmpty() || text.length() > 220 || text.chars().anyMatch(c -> c < 32 || c == 127)) throw new IllegalArgumentException("Nội dung phải từ 1 đến 220 ký tự, trên một dòng.");
            if (channel.equals("WHISPER") && !target.matches("[A-Za-z0-9]{1,16}")) throw new IllegalArgumentException("Nhập đúng tên người nhận chat riêng.");
            Player player = World.getInstance().getPlayer(268477179);
            if (player == null || !"1".equals(player.getAccountName()) || player.getClient() == null || !player.isOnline()) throw new IllegalArgumentException("Bạn cần đăng nhập Lonelybaby trước.");
            long now = System.currentTimeMillis();
            if (now - lastSent < 1000) throw new IllegalArgumentException("Chờ một giây rồi gửi tiếp nhé.");
            lastSent = now;
            Say2 packet = new Say2();
            packet.init(player.getClient(), ReadableBuffer.of(encode(text, ChatType.valueOf(channel).getClientId(), target)));
            if (!packet.read()) throw new IllegalArgumentException("Không đọc được nội dung chat.");
            packet.run(); // Normal filters, flood checks, chat bans, handlers and bot routing.
            result = "OK\nĐã chuyển vào chat game. Nếu kênh bị hạn chế, game sẽ báo lý do.";
        }
        catch (Exception error)
        {
            result = "ERROR\n" + (error.getMessage() == null ? "Không gửi được tin nhắn." : error.getMessage());
        }
        try
        {
            Path tmp = QUEUE.resolve(id + ".ack.tmp");
            Files.writeString(tmp, result, StandardCharsets.UTF_8);
            Files.move(tmp, QUEUE.resolve(id + ".ack"), StandardCopyOption.REPLACE_EXISTING);
            Files.deleteIfExists(request);
        }
        catch (Exception error) { LOG.warning("VietnameseChat acknowledgement: " + error.getMessage()); }
    }

    @Override
    public void unload(boolean removeFromList)
    {
        if (poller != null) poller.cancel(false);
        super.unload(removeFromList);
    }

    public static void main(String[] args) throws Exception
    {
        new VietnameseChat();
    }
}
