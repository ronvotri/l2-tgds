# Việt hóa 1.0.7 / Living Worlds v0.5.10

## Sửa bảng GM trên Windows PowerShell5.1 — cùng 1.0.7

Ảnh báo lỗi người chơi và ParseFile trên ZIP build8 tái hiện `Unexpected token` tại dòng20/21 của GM.ps1. Khi bổ sung nút tra ID ở build7, script này bị ghi UTF8 không BOM; PowerShell5.1 -File đọc ANSI, làm dấu tiếng Việt/ký tự gạch dài thành ký tự quote. Đây là lỗi đóng gói, không phải người chơi làm sai hoặc phải xóa save.

Revision `gm-powershell51-utf8bom-20261202` chỉ thêm3 byte UTF8 BOM vào GM.ps1;252 payload còn lại giữ nguyên. Không tự bật GM, không đổi General.ini, core v0.5.11, AI, save hay mặc định120 phút. ZIP vẫn cộng dồn từ1.0, cùng số1.0.7; giữ các build cũ làm lịch sử.

Gate mới đọc9 PS1 từ ZIP thật bằng Windows PowerShell5.1 ParseFile và chạy form/handler GM ẩn trên fixture có đường dẫn Việt/dấu cách/&/ngoặc. Chỉ hộp thoại và mở chương trình ngoài được thay bằng bộ ghi nhận; logic form, sự kiện nút, bật/tắt/no-op, giữ setting khác và backup chạy thật. Không hiển thị cửa sổ, không viết vào config/save sản xuất. Bộ build cũng chặn PS1 có chữ ngoài ASCII mà thiếu BOM.

[OBSERVED] Local gate/928 script/installer/cài lặp/rollback qua. [GitHub run46889550298](https://github.com/ronvotri/l2-tgds/actions/runs/46889550298) build và publish thành công, gồm gate mới và native server/loot/buff; [build9 sửa GM](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.7-build-9). Local native QA được tái sử dụng vì core byte-identical; không chạy lại server sản xuất. Đã sao lưu và sửa GM.ps1/hash bảo vệ trong main/demo/nguồn tách; General.ini giữ nguyên byte, không bật GM tự động hoặc ghi save/database.

ZIP mới13.800.085 byte, SHA256 `666b9a50d5742e568e804a1dbd97574115cb53b532d6e75de4c11aa7e1280807`, khớp digest GitHub. Bản build8 (kể cả bản sao đã đổi tên1.0.7.1) ở E:\L2-Phat-Hanh\1.0.7\history\v0.5.11-build8-before-gm-bom. Build8 trên Releases giữ làm prerelease có cảnh báo trỏ bản mới. Artifact/build metadata cũ không bị ghi đè. Người chơi chạy lại ZIP1.0.7 mới nhất, mở QUAN-LY-GM, bật GM rồi lưu/tắt và mở lại server để //admin có hiệu lực.

## Bổ sung cùng 1.0.7 — v0.5.11, revision living-worlds-0511-vi-20261202

Chủ dự án yêu cầu giữ số1.0.7 và gộp v0.5.11 ngày02/12/2026. ZIP v0.5.10/build7 và checksum được giữ trong lịch sử; metadata mới chỉ chốt bằng artifact đã kiểm thử. Mọi mốc1.0 đến1.0.7 cũ dùng một ZIP tích lũy mới nhất, không cần gói vá nhỏ hay chuỗi patch.

- Đặt craft với mọi Living bot thợ gear phù hợp; My orders hiện đơn craft/thợ/thành/trạng thái/tiền còn thiếu. Đơn cũ của Sateya được upstream giữ nguyên.
- Thợ học recipe nhặt được khi đủ điều kiện; gear của hunter và shot shops được đưa vào Market Buy. Classic augmentation được sửa ở core; không đụng file client Interlude.
- Việt hóa thông báo/header Market mới, thêm trang Đặt chế tạo và trả lời bot/wiki. Sửa lớp lệnh Việt giữ `trade` để nhận đồ craft; `nhan do che tao`, `kiem tra don`, `huy don che tao` tương ứng trade/status/cancel. Giữ `chot di` → deal cho xác nhận mua bán cũ.
- Gói thực chỉ đổi MODULE.md, version.txt và hai JAR so với v0.5.10.85 mục core đã rà,3607 mục sau gộp; config, item catalog9215, quest index344/9449,120min defaults và các tùy chỉnh khác giữ nguyên.
- [OBSERVED] Local và [GitHub run46879848066](https://github.com/ronvotri/l2-tgds/actions/runs/46879848066) build/publish thành công, [build8](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.7-build-8).928 script, câu hỏi craft qua4 mode, giữ nguyên craft/order/status/cancel/trade và alias Việt,8 ca CMD trên ZIP thật, installer/cài lặp/rollback,6 module/native loot23/buff9 qua. Main/demo nâng từ1.0.7/v0.5.10 sau backup; mỗi bản437 tệp save giữ nguyên hash.246/253 payload giữ nguyên byte, gồm UI, catalog, quest index và120min defaults; không chạy lại browser khi không đổi các tệp này.
- ZIP mới13.800.068 byte, SHA256 `e0f175ed5600fdb25b10050c6ae9920a435d09fd74cd9338661c506c8d2788b7`; khớp digest asset GitHub, không tải lại. ZIP/metadata/QA cũ ở `E:\L2-Phat-Hanh\1.0.7\history\v0.5.10-build7`; build7 trên GitHub được giữ làm prerelease lịch sử và trỏ tới build8. Metadata build7 trong repo không bị thay.
- Chưa chơi thử một đơn craft thực, AI inference, Classic augmentation hoặc toàn bộ nhiệm vụ.

Phần bên dưới là lịch sử build7/v0.5.10, không coi checksum cũ là ZIP v0.5.11.

Chủ dự án yêu cầu 02/12/2026: gộp v0.5.9 và v0.5.10, hướng dẫn tạo đồ/ID, chỉnh bãi quái/camp-pull, và để các bot hướng dẫn tính năng/quest khi được hỏi tự nhiên. Một ZIP tích lũy từ full 1.0; giữ bản cũ, AI, save, cấu hình và mặc định buff 120 phút.

## Nội dung

- Core mới v0.5.10: Living bot tùy chỉnh, tặng đồ cho bot, lịch sử mô phỏng/bản đồ, sửa bãi săn và Classic; WTS/WTB dùng hàng/nhu cầu thực, giá cố định, hẹn shop và giữ hàng. Nguồn [feed chính thức](https://updates.l2livingworlds.space/releases.json). File map Classic mới là tải riêng; chưa nhận file mới, không chép vào Interlude.
- Gộp config module mới theo ba chiều, không bật CustomBotsBoard hoặc test override khi người chơi chưa chọn; không reset dân số, không chép đè names.txt/titles.txt. Không cài Content Forge alpha.
- Port mode LIVINGTRADE vào entry point AI Việt hiện dùng, giữ quy tắc giá/item của server, lịch sử/khóa hội thoại và tính cách. Tắt hướng tin tức với mode giao dịch này. Việt hóa 70 thông báo core mới và nhãn giao diện mới; giữ schema/control logic native và lớp dịch.
- Danh mục offline **9.215 ID** tự dựng từ template server + taming: HTML tìm/lọc/sao chép và CSV. Có nút mở trong bảng Quyền GM. Gồm cả item quest/NPC/module, không bảo đảm mọi món nhân vật dùng được. Không tự cấp GM hoặc tạo đồ. [Wiki GM/item/bãi quái](GM-ITEMS-AND-HUNTING.md).
- Bổ sung `.lenhgame` và câu trả lời bot: tạo đồ/ID, Living bot tùy chỉnh, camp/pull, spawn thật khác điểm săn, chuyển nghề/Subclass/Noblesse/thức tỉnh thú. `camp`/`pull 1–3` là cơ chế native có sẵn; thêm alias `lap trai`, `gom quai 1–3`, `dung gom quai`, `giai tan trai`, không viết AI lure mới.
- Nguồn quest **344 quest/9.449 trang hội thoại**, starter NPC và điều kiện cấp được script khai báo. Tra quest theo tên/ID, dùng trang hội thoại làm dữ liệu tham chiếu; không suy bước theo tên file, không đọc tiến độ nhân vật. Những tuyến chưa khớp phải hỏi rõ tên quest/cấp/nghề/NPC. Không cam kết giải đủ từng bước của mọi quest.
- Cầu nối cấu hình cho phép đúng tệp bản đồ module, danh sách tên/danh hiệu và đọc CSV/JSONL lịch sử; giữ loopback/token/CAS/backup và chặn ghi mã, database, file ngoài thư mục.

## QA

Mã nguồn được đối chiếu với archive v0.5.8: 198 mục core mới/đổi và một inner class bị native loại bỏ; 3.605 mục sau gộp. 158 fixture guards giữ nguyên. Tất cả hook Việt hóa, loot, HTML fallback và bridge AI được dựng trên core mới.

[OBSERVED 02/12/2026] Local build/QA hoàn tất: 253 tệp payload, 928 script biên dịch. Native parser nhận `pull 1/2/3`, lệnh Việt chuyển đúng và lệnh gọi tên bot tiếng Anh giữ nguyên. Handbook/wiki nhận các câu hỏi mới, không nuốt câu lệnh thực; nguồn quest đúng 344 bản ghi, quest không khớp yêu cầu hỏi rõ và không bịa lộ trình. Nhánh LIVINGTRADE AD/OFFER/REPLY chạy với model giả, giữ facts/giá; không gọi model thật hoặc chạm bộ nhớ người chơi.

- ZIP thật: 8 ca cmd.exe ASCII/CRLF, đường dẫn tiếng Việt/dấu cách/ký tự đặc biệt, mã thoát, thiếu runtime/installer.
- Installer: các mốc 1.0 đến 1.0.7, cài lặp, config/save/credential/giới tính, chặn drift/downgrade và rollback qua. Fixture tổng hợp không thay thử archive full 1.0 trong lượt này.
- DB/server cô lập: đủ 6 module, 23 ca native loot, 9 mẫu thời lượng buff, lưu/tắt đúng cách qua.
- Edge: menu buff, tìm kiếm, lưu/tải lại 180/90, 92 ID, giá trị0 và phục hồi120 qua. Danh mục item tìm kiếm/lọc/phân trang/sao chép, ID taming và không có lỗi trang; HTML/CSV đồng nhất9.215 ID.
- API cấu hình: 9 đường ghi bản đồ/danh sách/yêu cầu được giới hạn, đọc lịch sử CSV/JSONL, xung đột revision và chặn ghi mã/file ngoài phạm vi qua.
- Main/demo đã cài sau backup. Main470 tệp bảo vệ khớp hash,4 bridge AI cổng5000; demo giữ15444. Mỗi bản437 tệp dữ liệu save giữ nguyên hash ngay sau cài; không reset thế giới/nhân vật/bot/thú.

GitHub rebuild nguồn sạch: [run46873382804](https://github.com/ronvotri/l2-tgds/actions/runs/46873382804), cả build và publish thành công; [release build-7](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.7-build-7). Checksum artifact thực trong releases/1.0.7.json. ZIP local SHA256 `ec0d222cc6861f95415b4f82bb3c8d198d1c00faea4a1d7753643b78a3c00b55`,13.625.612 byte, xuất E:\L2-Phat-Hanh; digest và dung lượng GitHub trùng ZIP local, không tải lại ZIP.

Các bài kiểm tra tự động không thay chơi thử client/Classic, vòng camp/pull thật, toàn bộ quest, Forge, giao dịch/inference AI và soak kinh tế nhiều giờ. Không khẳng định đã chơi thử mọi hành vi hoặc mọi câu hỏi của model.
