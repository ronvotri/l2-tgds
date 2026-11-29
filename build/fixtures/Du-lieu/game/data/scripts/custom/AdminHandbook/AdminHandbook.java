package custom.AdminHandbook;
import java.util.*;
import java.util.stream.*;
import org.l2jmobius.gameserver.handler.*;
import org.l2jmobius.gameserver.model.actor.*;
import org.l2jmobius.gameserver.data.xml.AdminData;
import org.l2jmobius.gameserver.data.holders.AccessRight;
import org.l2jmobius.gameserver.network.serverpackets.NpcHtmlMessage;

/** Browses the actual command registry. Never dispatches an admin command. */
public class AdminHandbook implements IVoicedCommandHandler {
 private static final Map<String,String> VI=new LinkedHashMap<>();
 static {
  String[][] data={
   {"admin","Mở bảng quản trị chính."},{"admin1","Mở bảng quản trị chính."},
   {"admin2","Mở bảng quản lý trò chơi."},{"admin3","Mở bảng hiệu ứng."},{"admin4","Mở bảng quản lý máy chủ."},
   {"admin5","Mở bảng tính năng mở rộng."},{"admin6","Mở bảng quản lý nhân vật."},{"admin7","Mở bảng GM."},
   {"diet","Bật/tắt chế độ bỏ giới hạn cân nặng cho GM."},{"gmon","Bật chế độ GM."},
   {"invis","Ẩn nhân vật GM."},{"invisible","Ẩn nhân vật GM."},{"invul","Bật/tắt bất tử cho GM."},
   {"setinvul","Thiết lập bất tử cho nhân vật được chọn."},{"silence","Bật/tắt chặn tin nhắn riêng gửi đến GM."},
   {"gmliston","Hiện GM trong danh sách trực tuyến."},{"gmlistoff","Ẩn GM khỏi danh sách trực tuyến."},
   {"tradeoff","Tắt giao dịch cho nhân vật."},{"heal","Hồi đầy HP, MP và CP."},{"res","Hồi sinh người chơi được chọn."},
   {"res_monster","Hồi sinh quái vật được chọn."},{"set_level","Đặt cấp độ chính xác cho người chơi được chọn."},
   {"setkarma","Đặt điểm Karma."},{"nokarma","Xóa điểm Karma."},{"setfame","Đặt điểm Fame."},
   {"itemcreate","Mở chức năng tạo vật phẩm."},{"create_item","Tạo vật phẩm theo ID."},{"create_coin","Tạo tiền."},
   {"give_item_target","Trao vật phẩm cho mục tiêu."},{"give_item_to_all","Trao vật phẩm cho tất cả người chơi."},
   {"goto","Dịch chuyển đến địa điểm, người chơi hoặc NPC."},{"recall_char_menu","Mở chức năng kéo người chơi về vị trí của bạn."},
   {"recall_party_menu","Mở chức năng kéo cả đội về vị trí của bạn."},{"recall_clan_menu","Mở chức năng kéo cả bang về vị trí của bạn."},
   {"goto_char_menu","Mở chức năng dịch chuyển đến người chơi."},{"teleport_character_to_menu","Mở chức năng chuyển người chơi đến tọa độ."},
   {"announce","Gửi thông báo đến toàn máy chủ."},{"announce_screen","Hiện thông báo giữa màn hình của mọi người chơi."},
   {"announce_crit","Gửi thông báo quan trọng toàn máy chủ."},{"announces","Mở bảng quản lý thông báo."},
   {"setconfig","Mở bảng cấu hình máy chủ."},{"config_server","Mở bảng cấu hình máy chủ."},
   {"rates","Xem bảng hệ số đang áp dụng."},{"setrate","Thay đổi một hệ số trực tiếp."},{"set_mod","Thay đổi tham số cấu hình."},
   {"reload","Mở bảng nạp lại dữ liệu. Một số thay đổi vẫn cần khởi động lại."},
   {"quest_reload","Nạp lại script nhiệm vụ được chỉ định."},{"help","Mở trợ giúp admin gốc."},
   {"commands","Xem danh sách lệnh admin gốc."},{"character_info","Xem thông tin nhân vật."},
   {"character_list","Xem danh sách nhân vật."},{"find_character","Tìm nhân vật."},{"edit_character","Mở bảng chỉnh nhân vật."},
   {"ban_acc","Khóa tài khoản."},{"unban_acc","Mở khóa tài khoản."},{"ban_char","Khóa nhân vật."},{"unban_char","Mở khóa nhân vật."},
   {"delete","Xóa mục tiêu được chọn."},{"delete_group","Xóa cả nhóm NPC cùng điểm sinh."},
   {"shutdown","Hẹn tắt máy chủ."},{"restart","Hẹn khởi động lại máy chủ."},
   {"buff","Thêm hiệu ứng buff."},{"stopbuff","Dừng buff được chỉ định."},{"stopallbuffs","Dừng toàn bộ buff."},
   {"getbuffs","Lấy các buff của mục tiêu."},{"removereuse","Xóa thời gian chờ dùng lại kỹ năng."},
   {"sethero","Đặt trạng thái Hero cho người chơi."},{"saveolymp","Lưu điểm Olympiad."},
   {"checkolympiad","Xem kỳ Olympiad và thời điểm cập nhật tuần."},{"endolympiad","Kết thúc kỳ Olympiad hiện tại."}
  };
  for(String[] row:data)VI.put(row[0],row[1]);
 }
 public static void main(String[] args){
  AdminHandbook book=new AdminHandbook();
  VoicedCommandHandler.getInstance().registerHandler(book);
  BypassHandler.getInstance().registerHandler(new IBypassHandler(){
   public String[] getCommandList(){return new String[]{"vi_adminwiki"};}
   public boolean onCommand(String command,Player player,Creature target){
    if(player==null)return false;
    String[] parts=command.split(" ",3);
    int page=0;try{if(parts.length>1)page=Integer.parseInt(parts[1]);}catch(NumberFormatException e){return false;}
    show(player,page,parts.length>2?parts[2]:"");return true;
   }
  });
 }
 public String[] getCommandList(){return new String[]{"lenhadmin","lenh","adminwiki"};}
 public boolean onCommand(String command,Player player,String params){if(player==null)return false;show(player,0,params==null?"":params);return true;}
 public static String escape(String text){return text.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;").replace("\"","&quot;");}
 public static String page(List<AccessRight> all,int requested,String query){
  String q=query.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9_]","");if(q.length()>50)q=q.substring(0,50);
  final String filter=q;
  List<AccessRight> list=all.stream().filter(a->a.getCommand().toLowerCase(Locale.ROOT).contains(filter)).sorted(Comparator.comparing(AccessRight::getCommand)).collect(Collectors.toList());
  int pages=Math.max(1,(list.size()+6)/7),p=Math.max(0,Math.min(requested,pages-1));
  StringBuilder h=new StringBuilder();
  h.append("Đây là sổ tra cứu. Gõ //tên_lệnh trong chat để dùng; nhân vật cần có quyền GM phù hợp.<br>");
  h.append("Tìm theo tên lệnh (không dấu):<br><edit var=q width=180 length=50><br><button value=\"Tìm\" action=\"bypass -h vi_adminwiki 0 $q\" width=100 height=22 back=sek.cbui94 fore=sek.cbui92><br>");
  h.append("<a action=\"bypass -h vi_adminwiki 0\">Tất cả lệnh</a><br>Trang ").append(p+1).append('/').append(pages).append(" — ").append(list.size()).append(" lệnh<br><br>");
  for(int i=p*7;i<Math.min(list.size(),p*7+7);i++){
   AccessRight a=list.get(i);String name=a.getCommand().replaceFirst("^admin_","");
   h.append("<font color=LEVEL>//").append(escape(name)).append("</font><br>");
   String vi=VI.get(name);
   if(vi!=null)h.append(escape(vi));
   else h.append("Mô tả gốc: ").append(escape(a.getDescription()));
   if(a.requireConfirm())h.append(" <font color=FF8080>(Có xác nhận)</font>");
   h.append("<br><br>");
  }
  if(list.isEmpty())h.append("Không tìm thấy lệnh. Thử tên tiếng Anh, ví dụ heal, diet, teleport.<br>");
  if(p>0)h.append("<a action=\"bypass -h vi_adminwiki ").append(p-1).append(' ').append(q).append("\">Trang trước</a> &nbsp; ");
  if(p+1<pages)h.append("<a action=\"bypass -h vi_adminwiki ").append(p+1).append(' ').append(q).append("\">Trang sau</a>");
  return custom.PlayerGuide.PlayerGuide.frame("Lệnh admin",h.append("<br><br>Tên item/skill và tên lệnh giữ tiếng Anh. Danh sách lấy từ cấu hình máy chủ.").toString());
 }
 private static void show(Player player,int page,String query){
  player.sendPacket(new NpcHtmlMessage(0,page(new ArrayList<>(AdminData.getInstance().getAdminCommandAccessRights()),page,query)));
 }
}
