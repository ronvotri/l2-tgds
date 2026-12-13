package org.l2jmobius.gameserver.custom;

import org.l2jmobius.gameserver.data.holders.AccessLevel;
import org.l2jmobius.gameserver.data.xml.AdminData;
import org.l2jmobius.gameserver.managers.PhantomManager;
import org.l2jmobius.gameserver.model.actor.Player;

public final class GmVisibility {
    private static final String VISIBLE = "VI_GM_VISIBLE";

    public static void choose(Player player, boolean invisible) {
        player.getVariables().set(VISIBLE, !invisible);
        // storeMe can defer the write for a minute, past an immediate relog.
        player.getVariables().saveNow();
        player.setInvisible(invisible);
    }

    public static boolean startup(boolean configured, Player player) {
        return configured && !player.getVariables().getBoolean(VISIBLE, false);
    }

    public static boolean shared(boolean enabled, Player player) {
        return enabled && !PhantomManager.isBotAccount(player.getAccountName()) && !player.isFakePlayer();
    }

    public static int assigned(int level, Player player) {
        return level > 0 && PhantomManager.isBotAccount(player.getAccountName()) ? 0 : level;
    }

    public static AccessLevel stored(AccessLevel assigned) {
        return assigned == null ? AdminData.getInstance().getAccessLevel(0) : assigned;
    }
}
