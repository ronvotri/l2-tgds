# Cloud build QA — 29/11/2026

[OBSERVED] Dựng và phát hành thành công **1.0.4.1 / Living Worlds v0.5.3** từ checkout sạch trên GitHub, không dùng E:, save hoặc model của chủ dự án.

- [Run build + publish đều xanh](https://github.com/ronvotri/l2-tgds/actions/runs/46215458979), source commit `7ca0b10`.
- [Release/ZIP tải trực tiếp](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.4.1-build-3), tag mới bất biến. Không thay artifact phát hành cũ.
- ZIP: **11.278.229 byte**, SHA256 `6301480af4a924a08ca8d5b3e177c830c77083b7ab39c379520a3274b256d901`. Bản dựng cục bộ và bản tải từ Actions khớp từng byte; digest asset trên Releases cũng khớp.
- 233 tệp payload; 3.499 mục bên trong core khớp mốc Việt hóa đã rà. `.gitattributes` giữ byte/BOM/xuống dòng các asset có hash.
- 928 script/module compile; lệnh Việt/Anh, tìm đội, mana và chốt giao dịch qua. HTML fallback Xenos/Clan/Alliance qua; 1.789 XML và action của 47 trang Coins of Magic qua.
- Helper wiki/hướng dẫn/xưng hô/tính cách không dùng model qua; câu ra lệnh/xã giao không bị ép thành câu hỏi wiki.
- Installer fixture tổng hợp các mốc 1.0–1.0.4.1, cài lặp, giữ cấu hình/save/giới tính/credential, chặn drift/downgrade và rollback qua. Không tải archive full1.0 13GB vào CI; QA trên archive thật được ghi riêng ở release notes cũ.
- MariaDB và server mới trong output/cổng loopback riêng: 6 module, 23 ca native loot, 9 mẫu buff/thời lượng và tắt/lưu qua. Population test = 0 để không tạo mô phỏng 500 bot trong CI.
- Không chạy client/Classic, inference model AI, toàn bộ quest hoặc soak kinh tế dài. Không sửa bản game/save đang chơi.

Nguồn bàn giao: recipe 233 tệp, 158 fixture được guard với native, 12.688 trang Việt tham chiếu, 17 tệp kiến thức, hook/chuỗi core và installer. Model/client binaries, save, memory, credential không nằm trong Git.

Đây là **dựng lại để xác nhận pipeline**, không thêm nội dung game. ZIP 1.0.4.1 đóng cục bộ trước đó vẫn giữ SHA256 `1f568f03477c3205d5e75475d2e62e30f0ffc6abed00dacda989e8590d969932`; không đổi checksum của nó sang checksum build Cloud. Metadata build Cloud riêng tại `releases/latest-build.json`.
