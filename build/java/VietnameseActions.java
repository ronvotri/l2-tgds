package org.l2jmobius.gameserver.custom;
import org.l2jmobius.gameserver.model.actor.Player;
import org.l2jmobius.gameserver.handler.VoicedCommandHandler;
import org.l2jmobius.gameserver.handler.IVoicedCommandHandler;
/** Extra read-only action entry points; the shop retains its own purchase checks. */
public final class VietnameseActions {
 public static void open(Player player,int action){
  if(player==null || (action!=200 && action!=201 && action!=202))return;
  String cmd=action==200?"thucuatoi":action==201?"lenhadmin":"lenhgame";
  IVoicedCommandHandler handler=VoicedCommandHandler.getInstance().getHandler(cmd);
  if(handler==null){player.sendMessage("Chức năng chưa sẵn sàng. Hãy kiểm tra module máy chủ.");return;}
  handler.onCommand(cmd,player,"");
 }
}
