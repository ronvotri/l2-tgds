# Việt hóa 1.0.6 / Living Worlds v0.5.8

Chủ dự án xác nhận số bản 1.0.6 ngày 01/12/2026. Patch cộng dồn từ full 1.0, gồm thay đổi v0.5.7 và v0.5.8. Không yêu cầu cài từng patch cũ; giữ nguyên các artifact/checksum đã phát hành.

## Thay đổi gốc đã đối chiếu

Nguồn: [feed chính thức](https://updates.l2livingworlds.space/releases.json), [v0.5.8 patch](https://updates.l2livingworlds.space/releases/v0.5.8-patch/L2J-Offline-Patch.zip). Gói 8.880.620 byte chứa đầy đủ đường dẫn của gói v0.5.7. So với v0.5.6, thay 6 tệp: GameServer.jar, LoginServer.jar, launcher/version.txt, Rates.ini, teleporterData.xsd và giao diện cấu hình. JAR gốc có 125 mục đổi/mới; đã dựng lại trên core mới và giữ toàn bộ hook Việt hóa. Không chép JAR mod cũ đè lên bản mới.

- [UPSTREAM] Sửa bot không săn/lên cấp khi bật Beast Collar Taming; hồi HP/MP trong thành, gom lần học kỹ năng, giữ danh tính Living bot đã kết bạn qua restart.
- [UPSTREAM] Mời bot đang mở cửa hàng vào đội: bot đóng shop, đứng dậy và đi theo.
- [UPSTREAM] Hệ số vật phẩm nhiệm vụ không nhân đồ NPC trao và các trường hợp phải đếm chính xác. Vật phẩm nhiệm vụ rơi từ quái vẫn áp dụng hệ số theo quy tắc quest.
- [UPSTREAM] Module hỗ trợ thêm shop, teleport giới hạn cấp, pet, dye, enchant scroll, zone và tuyến đường; dữ liệu stock ưu tiên khi trùng ID. Không cài Content Forge hoặc content pack alpha vào game.
- [UPSTREAM] Classic: friend, macro, Olympiad, enchant, tháo trang bị, shot/cubic/dye và GM Alt+G. File interface Classic sửa nhãn Alt+G chưa được cung cấp trong gói server; không chép file Interlude sang Classic.

## Việt hóa và bảo toàn

- Việt hóa thông báo mới về giới hạn cấp teleport, Olympiad và vật phẩm phụ trợ enchant.
- Gộp mô tả hệ số đồ quest mới vào lớp dịch giao diện, giữ menu World/Thời lượng buff.
- Giữ mặc định Buff/Dance/Sing 120 phút, mọi tùy chọn và thiết lập người chơi qua cơ chế gộp INI; Rates.ini chỉ thêm chú thích, không đổi giá trị.
- Giữ AI Ollama/gemma3:12b, wiki/lệnh, tính cách/xưng hô, GM, loot, taming/pet và bản dịch cũ. Không chứa model, database, tài khoản, ký ức hoặc save trong patch.
- Giữ BAT ASCII/CRLF và kiểm tra trực tiếp bằng cmd.exe trên ZIP cuối cùng.

## Kiểm thử

[OBSERVED 01/12/2026] Build trên máy từ archive đã khóa; 237 tệp payload, 3.545 mục core. Tất cả 125 khác biệt core khớp đúng tập thay đổi native; các mục còn lại giữ nguyên. 158 guard của fixture không đổi. Biên dịch 928 script, kiểm tra lệnh/locale/wiki/xưng hô, HTML fallback và 47 trang bypass nhiệm vụ qua.

- ZIP thật: 8 ca cmd.exe, ASCII/no BOM/CRLF, đường dẫn có dấu/cách/ký tự đặc biệt, thiếu runtime/installer và mã thoát.
- Installer: mốc nâng từ 1.0 đến 1.0.6, cài lặp, giữ config/save/credential/giới tính, chặn drift/downgrade, rollback qua; fixture CI không thay bài thử full 1.0 thực.
- Server/DB cô lập: đủ 6 module, gồm taming; 23 ca nhặt đồ native và 9 mẫu buff native, lưu và tắt đúng quy trình qua.
- Edge thực: menu World/Thời lượng buff, tìm kiếm, lưu/tải lại 180/90 phút, đủ 92 ID, giá trị 0, phục hồi 120/120 và sentinel save/config qua.
- Bản gốc và demo đã cài sau sao lưu vật lý world và tệp cũ. Mỗi bản có 437 tệp dữ liệu save giữ nguyên hash ngay sau cài. Bản gốc giữ 4 bridge AI cổng 5000; demo giữ 15444. Main có 449 tệp bảo vệ khớp hash, nguồn tách riêng chuyển sang `v0.5.8-vi`.

GitHub chạy lại từ nguồn sạch tại [run 46648728239](https://github.com/ronvotri/l2-tgds/actions/runs/46648728239): cả build và publish thành công, [release build-6](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.6-build-6). Xem checksum thực trong `releases/1.0.6.json`. ZIP local khớp digest và dung lượng asset GitHub, không tải lại ZIP. SHA256: `853e24ce12fe4a61373035b99b9c6cc7ddaac81c4ebccbd91ac5a312a07af926`, 11.772.879 byte.

Chưa kiểm thử client Classic, diễn tiến bot nhiều giờ, toàn bộ quest hoặc inference AI; không coi kiểm tra cấu trúc/biên dịch là kiểm thử gameplay. Không có kiểm thử live taming ON/OFF hoặc chạy trọn Trial of the Guildsman trong lượt này.
