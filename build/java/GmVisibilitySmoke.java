package custom.GmVisibilitySmoke;

import handlers.chat.commands.admin.AdminEffects;
import java.nio.file.Files;
import java.nio.file.Path;
import org.l2jmobius.commons.threads.ThreadPool;
import org.l2jmobius.gameserver.config.GeneralConfig;
import org.l2jmobius.gameserver.custom.GmVisibility;
import org.l2jmobius.gameserver.data.xml.AdminData;
import org.l2jmobius.gameserver.data.xml.PlayerTemplateData;
import org.l2jmobius.gameserver.model.actor.Player;
import org.l2jmobius.gameserver.model.actor.appearance.PlayerAppearance;
import org.l2jmobius.gameserver.model.actor.templates.PlayerTemplate;

public class GmVisibilitySmoke {
    private static Player actor(int id, String account) throws Exception {
        java.lang.reflect.Constructor<Player> constructor = Player.class.getDeclaredConstructor(int.class, PlayerTemplate.class, String.class, PlayerAppearance.class);
        constructor.setAccessible(true);
        Player player = constructor.newInstance(id, PlayerTemplateData.getInstance().getTemplate(0), account,
                new PlayerAppearance((byte)0, (byte)0, (byte)0, false));
        player.setName("GmTest" + id);
        player.setLang("vi");
        return player;
    }

    private static void check(boolean result, String cause) {
        if (!result) throw new AssertionError(cause);
    }

    private static void run() throws Exception {
        boolean original = GeneralConfig.EVERYBODY_HAS_ADMIN_RIGHTS;
        try {
            AdminData admin = AdminData.getInstance();
            int master = admin.getMasterAccessLevel().getLevel();
            GeneralConfig.EVERYBODY_HAS_ADMIN_RIGHTS = true;
            for (String account : new String[]{"phantom", "phantom_regular", "phantom_noble"}) {
                Player bot = actor(2147460100, account);
                bot.setAccessLevel(master);
                check(!bot.isGM() && bot.getAppearance().getNameColor() == admin.getAccessLevel(0).getNameColor(), account);
            }
            Player player = actor(2147460101, "qa_visible");
            player.setAccessLevel(0);
            check(player.isGM() && GmVisibility.startup(true, player), "initial GM");
            AdminEffects commands = new AdminEffects();
            player.setInvisible(true);
            commands.onCommand("admin_vis", player);
            check(!player.isInvisible(), "vis");
            Player restored = actor(player.getObjectId(), "qa_visible");
            check(!GmVisibility.startup(true, restored), "visibility after reload");
            check(GmVisibility.startup(true, actor(2147460102, "qa_visible")), "different character");
            commands.onCommand("admin_invis", restored);
            Player again = actor(player.getObjectId(), "qa_visible");
            check(GmVisibility.startup(true, again) && !GmVisibility.startup(false, again), "restore defaults");
            GeneralConfig.EVERYBODY_HAS_ADMIN_RIGHTS = false;
            check(!player.isGM(), "temporary access");
            player.setAccessLevel(master);
            check(player.isGM(), "individual access");
        } finally {
            GeneralConfig.EVERYBODY_HAS_ADMIN_RIGHTS = original;
        }
    }

    public static void main(String[] args) {
        ThreadPool.schedule(() -> {
            boolean passed = false;
            try {
                run();
                passed = true;
            } catch (Throwable error) {
                error.printStackTrace();
            }
            try {
                Files.writeString(Path.of("log/GmVisibilitySmoke.json"), "{\"passed\":" + passed + "}");
            } catch (Exception error) {
                throw new RuntimeException(error);
            }
        }, 35000);
    }
}
