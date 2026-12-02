# Việt hóa 1.0.7 / Living Worlds v0.5.10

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

Đang kiểm tra build, installer và native server. Chỉ ghi kết quả hoàn tất và checksum thực sau QA. Các bài kiểm tra tự động không thay chơi thử client/Classic, vòng camp/pull thật, toàn bộ quest, Forge, giao dịch/inference AI và soak kinh tế nhiều giờ.
