package custom.VietnameseClan;
import org.l2jmobius.gameserver.handler.*;
import org.l2jmobius.gameserver.model.actor.Player;
import org.l2jmobius.gameserver.livingpop.LivingPopulationManager;
/** Alias only; all admission decisions and clan rules remain upstream. */
public class VietnameseClan implements IVoicedCommandHandler {
 public static void main(String[] args){VoicedCommandHandler.getInstance().registerHandler(new VietnameseClan());}
 public String[] getCommandList(){return new String[]{"vaobang","xinvaobang"};}
 public boolean onCommand(String command,Player player,String params){
  if(player==null)return false;
  LivingPopulationManager.getInstance().requestClanJoin(player,params==null?"":params.trim());
  return true;
 }
}
