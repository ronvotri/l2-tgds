# L2 Việt hóa 1.0.4.1 — Living Worlds v0.5.3

[OBSERVED 29/11/2026] Đã cài bản chính và demo lên v0.5.3, phát hành patch cộng dồn **1.0.4.1** từ full 1.0. Có bất kỳ bản 1.0–1.0.4 đã hỗ trợ chỉ cài patch mới nhất; giữ ZIP cũ và không rebuild full 1.0.

## Thay đổi upstream đã gộp

- [UPSTREAM] Classic: sửa mất kết nối khi vào/đăng nhập trong Clan Hall và hiển thị đồ trang trí; `.offline` hiện xác nhận và giữ cửa hàng sau logout.
- [UPSTREAM] **Proof of Clan Alliance**: Athrea nhận thành viên đã tuyên thệ không phụ thuộc ai giữ herbs; có thể làm lại bài thử sau khi trưởng bang chết/độc hết; Kalis cần đủ ba herbs và Blood of Eva. Mỗi lượt hộp thu 10.000 Adena một lần, 16 hộp luôn thắng, hộp thừa tự dọn sau 5 phút.
- [UPSTREAM] **Coins of Magic**: chín thương nhân đổi xu theo tỷ lệ Interlude, kiểm tra hạng hội viên; Sorint có phần thưởng theo hạng; quái ở các khu vực sau cũng rơi xu.
- [OBSERVED] Feed/ZIP v0.5.3 đối chiếu v0.5.2: 31 đường dẫn có nội dung mới, 107 không đổi. Các file config-updates có checksum giống v0.5.2; không có cấu hình mới trong hotfix. Chỉ GameServer.jar cần rebuild, LoginServer.jar giống bản trước.

## Việt hóa và bảo toàn

[OBSERVED] Gộp 15 trang Coins of Magic trong lớp `lang/vi`, gồm các nút **Đổi xu theo tỷ lệ quy định**, **Đổi xu lấy phần thưởng**, chọn hạng và quay lại. Mỗi danh sách action/bypass được so sánh đúng thứ tự và giữ nguyên cú pháp native; không giữ trang Việt cũ thiếu nút `prizes`. Tên item/coin giữ tiếng Anh. 11 XML multisell parse thành công. Hai script quest khớp native sau chuẩn hóa CRLF, không thay logic bằng mã cũ.

Giữ buff/Dance/Sing 2 giờ và bảng chỉnh thời lượng, class GM/Warlock, nhặt hộ, locale/HTML fallback và AI Việt. Các payload Player.ini, UI cấu hình, AI entry và catalog wiki có SHA256 **không đổi** so bản 1.0.4 revision buff-duration-20261129. Native Skill/SkillData không đổi giữa 0.5.2 và 0.5.3. Không tự đổi model/backend, reset bot hoặc ép dùng Classic client.

## QA

- [OBSERVED] 928 script/module sources biên dịch; JVM/hook và parser lệnh qua. Main/demo khởi động đủ 6 module, 0 refused, log lỗi game mới rỗng và đăng ký login thành công.
- [OBSERVED] 23 ca native loot/inventory trên demo tiếp tục qua; source QA tạm đã bỏ sau khi server lưu/tắt.
- [OBSERVED] Installer từ 1.0 thật và 1.0.1/1.0.2/1.0.3/1.0.31/1.0.32/1.0.33/1.0.34/1.0.4 cho payload giống nhau; cài lặp, custom config, default/merge, drift/downgrade và rollback giả lập qua. Cơ chế merge theo revision buff trong 1.0.4 được giữ lại.
- [OBSERVED] SQL main có backup hoàn tất; inventory Lonelybaby giữ nguyên. 437 tệp save/memory/address demo không đổi tại bước cài; bản sao world trước cài được kiểm chứng từng hash. Không có save/DB/model/.env trong patch.
- [OBSERVED] AI demo trả HTTP 200 và hướng dẫn buff 2 giờ đúng sau nâng cấp. AI entry/catalog không thay trong hotfix. Cả main/demo đã lưu và tắt đúng cách sau QA.
- [NOT RUN] Chưa chơi thử client/Classic và chưa hoàn tất thực tế hai quest bằng nhân vật người chơi; kiểm tra compile/action/data không thay thế gameplay. Chưa economy soak.

## Cài đặt và rollback

Giải nén cạnh `CHOI-NGAY.bat` và `Du-lieu`, chạy **CAP-NHAT-1.0.4.1.bat** rồi chờ báo xong. Người đã dùng 1.0.4 cũng cài gói này, không cần cài chuỗi patch.

Main backup `E:\L2\backup\truoc-v053-20261129-075844` gồm SQL + files-before.tar; lớp Việt hóa riêng `E:\L2-VietHoa\versions\v0.5.3-vi`. Demo có world-before-v053-* và file backup 1.0.4.1-* trong Sao-luu-cap-nhat. Rollback world đã chơi sau update cần đối chiếu cả DB/world/file tương ứng; không chỉ chép JAR cũ.

ZIP `L2-VietHoa-Patch-1.0-len-1.0.4.1.zip`: **11.281.190 byte**, SHA256 `1f568f03477c3205d5e75475d2e62e30f0ffc6abed00dacda989e8590d969932`.

Nguồn: [feed chính thức](https://updates.l2livingworlds.space/releases.json), [patch v0.5.3](https://updates.l2livingworlds.space/releases/v0.5.3-patch/L2J-Offline-Patch.zip), [bản 1.0.4](RELEASE-SHARE-1.0.4.md). GitHub lưu tài liệu/checksum, không chứa game binaries/AI/save.
