package custom.PersonalCarry;

import java.util.logging.Logger;
import org.l2jmobius.gameserver.model.actor.Player;
import org.l2jmobius.gameserver.model.events.Containers;
import org.l2jmobius.gameserver.model.events.EventType;
import org.l2jmobius.gameserver.model.events.holders.actor.player.OnPlayerLogin;
import org.l2jmobius.gameserver.model.events.listeners.ConsumerEventListener;
import org.l2jmobius.gameserver.model.script.Script;
import org.l2jmobius.gameserver.model.stats.Stat;
import org.l2jmobius.gameserver.model.stats.functions.FuncMul;
import org.l2jmobius.gameserver.model.stats.functions.FuncAdd;
import org.l2jmobius.gameserver.network.serverpackets.ExStorageMaxCount;
import org.l2jmobius.gameserver.network.serverpackets.StatusUpdate;

/** Personal carry allowance, reapplied on every login without changing combat stats. */
public class PersonalCarry extends Script
{
    private static final Logger LOG = Logger.getLogger(PersonalCarry.class.getName());
    private static final int CHARACTER_ID = 268477179;
    private static final int MIN_INVENTORY_SLOTS = 250;

    private PersonalCarry()
    {
        Containers.Players().addListener(new ConsumerEventListener(Containers.Players(),
            EventType.ON_PLAYER_LOGIN, (OnPlayerLogin event) -> apply(event.getPlayer()), this));
        LOG.info("PersonalCarry: enabled for Lonelybaby; weight allowance x1000 and at least 250 inventory slots on every login.");
    }

    private void apply(Player player)
    {
        if ((player.getObjectId() != CHARACTER_ID) || !"1".equals(player.getAccountName()))
        {
            return;
        }
        player.removeStatsOwner(this);
        int extraSlots = Math.max(0, MIN_INVENTORY_SLOTS - player.getInventoryLimit());
        if (extraSlots > 0)
        {
            player.addStatFunc(new FuncAdd(Stat.INV_LIM, 0x40, this, extraSlots, null));
        }
        player.addStatFunc(new FuncMul(Stat.WEIGHT_LIMIT, 0x30, this, 1000.0, null));
        player.refreshOverloaded();
        StatusUpdate update = new StatusUpdate(player);
        update.addAttribute(StatusUpdate.MAX_LOAD, player.getMaxLoad());
        update.addAttribute(StatusUpdate.CUR_LOAD, player.getCurrentLoad());
        player.sendPacket(update);
        player.sendPacket(new ExStorageMaxCount(player));
        player.broadcastUserInfo();
        LOG.info("PersonalCarry: Lonelybaby load=" + player.getCurrentLoad() + "/" + player.getMaxLoad() + "; inventory slots=" + player.getInventoryLimit());
    }

    public static void main(String[] args)
    {
        new PersonalCarry();
    }
}
