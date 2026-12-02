# Tạo vật phẩm, chỉnh bãi quái và gom quái

Áp dụng bản Việt hóa 1.0.7. Không cần tạo tài khoản hay nhân vật mới nếu đã có save.

## Tra và tạo item

1. Mở **Quyền GM / Tạo đồ**, bật GM rồi lưu/tắt và mở lại server. Nếu đã có quyền GM thì bỏ qua bước này.
2. Bấm **Tra ID vật phẩm** hoặc mở `DANH-MUC-VAT-PHAM.html` cạnh `CHOI-NGAY.bat`. Tìm bằng ID/tên tiếng Anh, lọc loại/grade, bấm Sao chép. Có bản CSV để mở bằng Excel. Danh mục tự sinh từ item template server và module taming, không lấy danh sách ID của phiên bản L2 khác.
3. Dán lệnh vào chat game: `//create_item ID SO_LUONG`. Ví dụ `//create_item 57 1000000` tạo một triệu Adena. `//itemcreate` mở bảng tạo đồ; `//admin` mở quản trị. Với vũ khí/giáp, tạo số lượng 1 trước. Không dùng dấu chấm/phẩy phân cách hàng nghìn.

Danh mục gồm cả đồ quest/NPC/module: ID có tồn tại không đảm bảo class/race dùng được, có icon client hoặc được trade. Tài liệu không tự tạo đồ và không bật GM. Nếu thay item XML/module, dựng lại danh mục tương ứng; người chơi đã tắt CustomItemsLoad có thể thấy khác các mục custom.

## Đưa quái về một khu vực

Để tạo một bãi thử: dùng nhân vật GM đến nơi bằng phẳng rồi mở `//spawn`. Lệnh `//spawn_once NPC_ID 1` tạo thử một quái, không lưu thành spawn thường trực. Kiểm tra ID, vị trí và tầng trước. `//spawn_monster NPC_ID SO_LUONG GIAY_HOI_SINH` tạo spawn lưu lại theo công cụ native; nên thử 3–5 con, đặt từng cụm nhỏ. Ví dụ cú pháp có biến, không chép nguyên NPC_ID vào game.

Tạo spawn mới **không tự dời/xóa bãi gốc**. Khi muốn dời bãi lâu dài, sao lưu rồi chỉnh đúng điểm/territory trong `Du-lieu/game/data/spawns`, giữ số lượng, respawn và tọa độ Z đúng địa hình; hoặc dùng World Map Editor/Content Forge trên bản sao để di chuyển spawn. Không dùng Unspawn All để xóa riêng một bãi. Lưu/tắt và mở lại để kiểm tra vị trí sau restart. Tài liệu này không tự chỉnh spawn của thế giới đang chơi.

Từ core v0.5.9, Living bot nhận bãi do Forge vẽ và các quái được dời, bỏ điểm săn hết quái. Bản đồ Population trong bảng cấu hình chỉnh **điểm săn/lộ trình của bot**, không phải cứ kéo một chấm là toàn bộ quái thật tự chuyển chỗ. Cần điểm săn khớp spawn, tầng và đường đi. Content Forge là công cụ riêng; không kèm/cài alpha tự động.

## Lure / gom quái với đội

**Đã xác minh trong core có camp + pull**, không chỉ tự đánh AOE:

1. Tuyển bot chiến đấu vào đội do mình điều khiển. Đứng ở chỗ tập kết, chat Tổ đội `camp` (tiếng Việt: `lap trai`). Trại đặt tại vị trí người chơi.
2. Whisper riêng bot tank/đấu sĩ/DD cần đi kéo: `pull 1`, `pull 2` hoặc `pull 3` (tiếng Việt: `gom quai 1`–`gom quai 3`). Cũng có thể gọi đúng tên bot trong chat Tổ đội, ví dụ `TenBot pull 3`. Số quái mỗi lượt được native giới hạn 1–3; bot support sẽ từ chối làm người kéo. Không gửi `pull` chung chung cho toàn đội rồi kỳ vọng tự chọn đúng puller.
3. Bot được giao sẽ đi kéo quái thường về trại; đội giữ điểm đánh. Thử `pull 1` trước, chọn địa hình có đường đi và quái phù hợp; tăng số lượng khi đủ tank/heal/AOE. Không coi đây là cam kết bot gom được mọi bãi/tầng/quái ở ngoài tầm.
4. `stop pull` (`dung gom quai`) dừng người kéo; `break camp` (`giai tan trai`) giải tán trại. `follow`/`di theo` để đi tiếp theo cách điều khiển đội thông thường.

**Kéo boss là nhánh khác:** `tank pull`, `pull it`, `pull boss` gọi tank mở giao tranh với mục tiêu/boss, không phải gom 3 quái thường. Các câu `hold`/`dung yen`, `assist`/`tan cong` vẫn dùng cho giữ đội hoặc hỗ trợ đánh. Hướng dẫn đã kiểm tra parser và giới hạn trong core; chưa chơi thử một vòng kéo quái trong client ở lượt phát hành này.

## Các tính năng bot mới

### Đặt chế tạo với Living bot (bổ sung v0.5.11 vào 1.0.7)

Whisper thợ Living bot làm gear: `craft TEN_ITEM` hoặc `craft ID_ITEM` (tên tiếng Anh chính xác hoặc ID sản phẩm). Thợ báo giá từ cấp chế tạo và recipe thực đã biết; không phải bot nào cũng là thợ gear. Mỗi người chỉ có một đơn craft cùng lúc. `status` xem tiến độ, `cancel` hủy khi đơn chưa bắt đầu. Khi thợ báo đã xong, đến thành được chỉ, mang đủ Adena trên người rồi whisper `trade` để trả tiền và nhận món. Alias Việt: `kiem tra don`, `huy don che tao`, `nhan do che tao`. `trade` không đổi thành `deal` trong lớp lệnh Việt.

Alt+B → Chợ → Craft liệt kê các món hiện làm được, chọn thợ giá thấp nhất cho từng món, kèm tên/thành. Đơn của bạn hiển thị đơn craft, thợ, trạng thái và tiền còn phải trả. Đơn cũ đã đặt với Sateya vẫn ở Sateya; đừng đặt thêm với thợ khác khi còn đơn. Hàng phải được giao qua cơ chế thợ, không tự tạo bằng GM.

- Bảng cấu hình → Living Population → **Bot tùy chỉnh**: đặt tên, race, giới tính, ngoại hình, class đích, cấp bắt đầu 1–80 và thành quê. GM cũng dùng `.livingpop create name=BanDongHanh class=Duelist level=1`, rồi `.livingpop on BanDongHanh`. Thiết kế mới mặc định tắt; bật mới chờ slot. Class đích phải là nghề 3, không phải chọn class khởi đầu. Bot thay slot ngẫu nhiên trong PopulationSize, không tự tăng tổng dân số; bot cũ/save giữ nguyên.
- Muốn người chơi thường tạo qua Alt+B: bật `CustomBotsBoard`, mặc định tắt; `CustomBotsPerAccount` mặc định 2. Bản vá giữ lựa chọn riêng, không tự bật.
- Thẻ Living bot → **Tặng vật phẩm**: chọn bot, ô đồ và số lượng; xác nhận kết quả sau tick. Khác với `//create_item`, vốn tạo vào túi người chơi GM. Không mặc định vượt luật grade/class hoặc vũ khí cursed/hero.
- Kênh Mua bán: `WTB Tên_Item`/`WTS Tên_Item`, giữ tên tiếng Anh. Bot có hàng/nhu cầu sẽ PM giá cố định; cùng thành có thể đến mở shop, khác thành giữ món ở quầy 30 phút theo mặc định. Mở đúng shop để chốt giao dịch; tin nhắn đồng ý không tự chuyển đồ. Quảng cáo AI cần brain; phản hồi thường vẫn có thể chạy khi brain tắt.
- `Du-lieu/game/modules/living-population/config/names.txt` và `titles.txt`: một tên/danh hiệu mỗi dòng, server tự tạo nếu thiếu. Tên chỉ áp dụng bot sinh mới; bot đã có giữ nguyên. Không reset world chỉ để đổi tên. Patch không chép đè hai danh sách này.

Nguồn hành vi: gói chính thức [v0.5.10](https://updates.l2livingworlds.space/releases/v0.5.10-patch/L2J-Offline-Patch.zip), module handbook, AdminCreateItem/AdminSpawn và parser lệnh Việt trong bản build. Đây là hướng dẫn từ mã/dữ liệu đã đối chiếu; không phải xác nhận đã chơi thử toàn bộ AOE, Forge và giao dịch.
