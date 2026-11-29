package taming;

import org.l2jmobius.gameserver.handler.BypassHandler;
import org.l2jmobius.gameserver.handler.IBypassHandler;
import org.l2jmobius.gameserver.handler.IVoicedCommandHandler;
import org.l2jmobius.gameserver.handler.VoicedCommandHandler;
import org.l2jmobius.gameserver.model.actor.Creature;
import org.l2jmobius.gameserver.model.actor.Player;
import org.l2jmobius.gameserver.model.item.instance.Item;
import org.l2jmobius.gameserver.network.serverpackets.NpcHtmlMessage;

/** All operations reuse the collar module's ownership and summon validation. */
public final class PetRoster implements IVoicedCommandHandler, IBypassHandler {
    private static final int PAGE_SIZE = 3;
    private static String escape(String text) {
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
    private static String button(String title, String action) {
        return "<center><button value=\"" + title + "\" action=\"bypass -h vi_pets " + action
            + "\" width=100 height=22 back=sek.cbui94 fore=sek.cbui92><br></center>";
    }
    public static void show(Player player) {
        show(player, 0);
    }
    private static void show(Player player, int page) {
        if (page < 0 || page > 200) return;
        StringBuilder html = new StringBuilder("<html><title>Thú cưng</title><body><center><font color=LEVEL>THÚ CƯNG CỦA TUI</font></center><br>");
        int count = 0;
        boolean more = false;
        for (Item collar : player.getInventory().getItems()) {
            if (collar.getId() != TamingManager.getCollarItemId()) continue;
            TameProfile profile = TameProfileRepository.load(player.getObjectId(), collar.getObjectId());
            if (profile == null) continue;
            count++;
            if (count <= page * PAGE_SIZE) continue;
            if (count > (page + 1) * PAGE_SIZE) { more = true; break; }
            boolean summoned = player.hasSummon() && player.getSummon().isPet()
                && player.getSummon().getControlObjectId() == collar.getObjectId();
            html.append("<font color=LEVEL>").append(escape(profile.getPetName())).append("</font><br>Cấp ")
                .append(profile.getCurrentLevel()).append(summoned ? " — Đang đi cùng<br>" : " — Trong vòng cổ<br>")
                .append(button(summoned ? "Thu hồi" : "Gọi ra", "toggle " + collar.getObjectId()))
                .append(button("Hồ sơ / kỹ năng", "view " + collar.getObjectId()));
        }
        if (page > 0) html.append(button("Trang trước", "page " + (page - 1)));
        if (more) html.append(button("Trang sau", "page " + (page + 1)));
        if (count == 0) html.append("Chưa có vòng cổ thú trong túi. Bắt thành công sẽ nhận Tamed Beast Collar.<br><br>");
        html.append(button("Cách bắt thú", "guide")).append(button("Mua dụng cụ", "shop"))
            .append("Gọi ra qua vòng cổ của chính mình. Thú bị thương cần được chăm sóc trước.<br></body></html>");
        player.sendPacket(new NpcHtmlMessage(0, html.toString()));
    }

    @Override public String[] getCommandList() { return new String[] {"thucuatoi", "vi_pets"}; }
    @Override public boolean onCommand(String command, Player player, String parameters) {
        if (player == null) return false;
        show(player);
        return true;
    }
    @Override public boolean onCommand(String command, Player player, Creature origin) {
        if (player == null) return false;
        String[] words = command.split(" ");
        if (words.length == 2 && words[1].equals("shop")) return new TameReagentShop().onCommand("tamestore", player, origin);
        if (words.length == 2 && words[1].equals("guide")) {
            IVoicedCommandHandler handler = VoicedCommandHandler.getInstance().getHandler("batpet");
            return handler != null && handler.onCommand("batpet", player, "");
        }
        if (words.length != 3) return false;
        try {
            if (words[1].equals("page")) { show(player, Integer.parseInt(words[2])); return true; }
            Item collar = player.getInventory().getItemByObjectId(Integer.parseInt(words[2]));
            if (collar == null || collar.getId() != TamingManager.getCollarItemId()
                || TameProfileRepository.load(player.getObjectId(), collar.getObjectId()) == null) return false;
            if (words[1].equals("view")) return TameProfileCommand.openFromCollar(player, collar);
            if (!words[1].equals("toggle")) return false;
            boolean active = player.hasSummon() && player.getSummon().getControlObjectId() == collar.getObjectId();
            TameProfile profile = TameProfileRepository.load(player.getObjectId(), collar.getObjectId());
            if (active && !profile.isWorn()) {
                player.getSummon().unSummon(player);
            } else if (active || !profile.isWorn()) {
                new TameCollarSummon().onCommand("tamecollar_wear " + collar.getObjectId(), player, origin);
            } else {
                DynamicPetSummon.summon(player, collar);
            }
            show(player);
            return true;
        } catch (NumberFormatException error) { return false; }
    }
    public static void main(String[] arguments) {
        PetRoster roster = new PetRoster();
        VoicedCommandHandler.getInstance().registerHandler(roster);
        BypassHandler.getInstance().registerHandler(roster);
    }
}
