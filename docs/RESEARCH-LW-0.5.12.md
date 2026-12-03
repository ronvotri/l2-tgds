# Living Worlds v0.5.12 — Classic, module healer/recharge và dark mode

**[UPSTREAM / NOT RUN]** Changelog do chủ dự án cung cấp ngày 03/12/2026. Ngày publish upstream, ZIP server, danh sách updated client files và module API chính xác chưa được kiểm tra trong lượt nghiên cứu này.

**Mốc đã đối chiếu:** [releases/latest.json](../releases/latest.json) là **1.0.7 / Living Worlds v0.5.11**, build-9, revision gm-powershell51-utf8bom-20261202, phát hành 02/12/2026. Giữ full 1.0 và tất cả patch/hash đã công bố. Không đổi build source lock, metadata hoặc artifact khi chỉ ghi nhận changelog.

## 1. Classic protocol 110

- Radar và minimap hoạt động trở lại.
- Hai cửa sổ shop mở đúng cửa sổ; thông báo không nêu tên cụ thể hai shop.
- Sửa một số model/texture item bị sai hoặc không hiện.
- Ẩn nút ngôn ngữ không dùng, Emerge Shop và VIP panel.
- Xử lý interface files xung đột; siege emblem trỏ đúng ảnh.
- Nút **Use Feather** trên cửa sổ tử vong hồi sinh ngay tại chỗ thay vì không làm gì.
- Tùy chọn siege headquarters đưa người chơi về trại siege của mình.
- Điều kiện hồi sinh cũ vẫn áp dụng; town, clan hall và castle giữ hành vi trước. Không hiểu thành hồi sinh miễn phí hoặc luôn đủ điều kiện.
- Có updated client files theo thông báo. **Chưa có file hoặc link tải thực trong tin gửi.** Xác minh file/hash, phạm vi và thứ tự cài trên đúng Classic P110; không coi map fix v0.5.6 hoặc interface fix v0.5.7 là bộ cập nhật v0.5.12. Không copy sang Interlude.

## 2. Healer / Recharge API cho modules

- Module có thể cấu hình ngưỡng bắt đầu và kết thúc hồi HP của Phantom healer cho **từng thành viên party**. Ví dụ upstream: bắt đầu ở 60% HP, tiếp tục hồi đến 90%.
- Recharge từ Elder/Shillien Elder có cơ chế tương tự cho MP; có thể tắt Recharge riêng từng thành viên.
- Raid có thể dùng bộ thiết lập riêng.
- Healer vẫn đánh giá toàn party trước mỗi lần heal, ưu tiên người sắp chết và chọn skill phù hợp.
- **Không thay đổi hành vi mặc định cho đến khi module sử dụng API mới.** Không phải thông báo đã có slider trong Config Editor hoặc lệnh chat mới. Chưa xác nhận tên class/method/config, dữ liệu tồn tại qua restart hay có hỗ trợ Living bot/.alt ngoài Phantom. Đọc module guide trong kênh module-information trước khi thiết kế.
- [PLAN] Tùy chọn tương lai cho Việt hóa: chiến thuật HP/MP theo thành viên (hoặc role nếu module tự ánh xạ), profile săn quái và raid. Ví dụ Tank 80→100% HP, DD/Mage 60→90%, Support 50→80% chỉ là đề xuất minh họa; không phải default, chưa đo cân bằng MP. Giữ emergency triage, không ép đổi hành vi cho người chơi hiện tại. Không tự thêm tính năng vào patch tương thích upstream.

## 3. Config editor

Dropdown và form fields theo dark mode; Custom bots form không còn ô trắng. Cần merge trên UI Việt hiện tại, giữ menu World/Thời lượng buff (120 phút mặc định), cấu hình loot/Raid Curse, Custom bots, tìm kiếm, lưu và bridge giới hạn thư mục. Kiểm tra cả dark/light, select mở/đóng, chữ/placeholder/focus/contrast, form save roundtrip và reload; không copy HTML upstream nguyên xi đè lên bản Việt.

## 4. Kế hoạch tích hợp / QA [NOT RUN]

- [ ] Xác minh release feed, payload v0.5.12, checksum, file mới/đổi/xóa, server/client boundary và config diffs; không suy diễn chỉ GameServer.jar thay đổi.
- [ ] Review core reference, hooks, strings, recipes, native guards, scripts; giữ AI Việt/wiki/LIVINGTRADE/craft/item catalog/camp-pull, thú, nhặt hộ, Raid Curse, buff 120 phút/menu fix. Giữ native behavior khi module không gọi API.
- [ ] Giữ GM.ps1 UTF-8 BOM tương thích Windows PowerShell 5.1, BAT ASCII/CRLF, real cmd và PowerShell gate từ build9; kiểm tra form GM/backup/no-op.
- [ ] Module test riêng: default không đổi, thresholds HP 60/90 và nhiều member, Recharge MP riêng/off, raid override, emergency triage, phù hợp skill/MP, thay party và restart. Kiểm tra scope API trong guide thực; không tự hứa hỗ trợ loại bot khác.
- [ ] Classic P110 trên staging: radar/minimap, đúng shop, model/texture, nút ẩn/interface/siege emblem; Feather đủ/thiếu điều kiện, siege camp, town/clan hall/castle; Interlude regression. Client update riêng, không tự chép hoặc ghi đè client đang chơi.
- [ ] Config Editor dark/light Custom bots + dropdown/field, menu buff và serialization không làm mất config riêng, kiểm tra browser.
- [ ] Installer cộng dồn full1.0 → mới và tất cả mốc đã hỗ trợ, cả build 7/8/9 của 1.0.7, giữ hash/revision, cấu hình/save/AI/DB; cài lặp, rollback, không reset bot; không thêm micro-patch. Không sửa checksum artifact lịch sử.
- [ ] Build/validate/native smoke và publish sau khi có số share được chủ dự án chốt, kết quả thực tế. Chưa thử client gameplay/module behavior/dark-mode regression trong lượt này.

Nguồn: changelog người dùng cung cấp; module-information được nhắc nhưng chưa có nội dung guide; [checkpoint](../releases/latest.json) · [bản 1.0.7](RELEASE-SHARE-1.0.7.md) · [quy trình Cloud](CLOUD-BUILD.md).
