# Bản chia sẻ và patch cộng dồn

## Mốc nghiên cứu 2026-11-28 — v0.5.0–v0.5.2 (chưa build)
Mốc hiện hành theo [releases/latest.json](../releases/latest.json): **1.0.33 / Living Worlds v0.4.10**, revision raid-curse-option-20261123, metadata 23/11. Mọi mục “mới nhất” 1.0.2/1.0.3 bên dưới là lịch sử, không phải bản phát hành hiện tại.
[Changelog/QA](RELEASE-LIVING-WORLDS-0.5.0-0.5.2.md) · [Issue #14](https://github.com/ronvotri/l2-tgds/issues/14). Patch tới cần tái tạo toàn bộ mod trên core 0.5.x (cả GameServer/LoginServer), merge factory config, retest nhặt hộ với market, bảo vệ save/AI/GM/Raid Curse. Classic 110 tải riêng/tùy chọn, không ép tải full 1.0 lần nữa. **Không tự reset population, không đổi model/backend AI mặc định, không chọn số release tiếp khi chưa được xác nhận.** Chưa có build/QA/artifact mới; giữ nguyên metadata và mọi ZIP.


## Latest verified release — 1.0.33 / Living Worlds v0.4.10
[OBSERVED 2026-11-21] Main/demo installed, startup 6 modules clean, 928 scripts compile, native loot 23 cases, HTML fallback and config UI pass; cumulative installer 1.0–1.0.32 plus rollback tested. Preserve immutable baseline and previous patches. See [RELEASE-SHARE-1.0.33.md](RELEASE-SHARE-1.0.33.md). Live gameplay/soak not run; AI wiki not exhaustive.


## Mới nhất — 1.0.3
[OBSERVED 2026-11-18] Thêm công tắc nhặt hộ cho cả Phantom/Living; mặc định tắt. Native inventory 23 ca và UI bật/lưu đã qua, chưa chơi thử client. Installer 1.0–1.0.3/rollback đã qua. [Báo cáo](RELEASE-SHARE-1.0.3.md). Giữ bản đầy đủ 1.0 và mọi patch cũ.

Quy ước do chủ dự án xác nhận ngày **2026-11-14**.

## Nghiên cứu upstream mới chưa tích hợp (2026-11-18)
Đã nhận đoạn changelog v0.4.10 về Community Board, Clans, Launcher và cơ chế updater **tự backup config đã chỉnh, giữ setting tùy chỉnh**. Đây chỉ là **[UPSTREAM]**, chưa build/cài patch Việt hóa mới. Bản phát hành vẫn **1.0 + patch cộng dồn 1.0.2 / LW v0.4.7**. Khi làm patch kế tiếp phải kiểm tra full gói v0.4.10 và bảo vệ save/bản dịch; không phụ thuộc hoàn toàn backup config của upstream. [Nghiên cứu](RELEASE-LIVING-WORLDS-0.4.10-PARTIAL.md).

## Ba số phiên bản khác nhau
| Dòng | Hiện tại | Ý nghĩa |
|---|---|---|
| Bản đầy đủ Việt hóa | 1.0 | Mốc ZIP cố định, nền Living Worlds v0.4.5 |
| Patch Việt hóa | 1.0.3 | Patch cộng dồn từ 1.0, nền Living Worlds v0.4.9 |
| Living Worlds | v0.4.9 | Phiên bản upstream; không phải Interlude+ alpha |

**Người có 1.0 chỉ tải patch mới nhất.** Bản hiện tại 1.0.3 có đường đi trực tiếp từ 1.0, 1.0.1 hoặc 1.0.2 với cùng gói; không bắt cài 1.0.1 trước. Cả ba đường đã test cho cùng payload đích. Các bản sau tiếp tục cùng quy tắc.

## Bảo quản mốc
- Giữ nguyên ZIP đầy đủ 1.0 và SHA256. Không đóng gói lại từ thư mục demo đã chơi.
- Giữ ZIP 1.0.1 + checksum riêng, không sửa đè một patch đã phát hành.
- Cất metadata/checksum/QA công khai; game binaries, AI model, SQL, log và save ở nơi phân phối/lưu trữ riêng.
- `releases/latest.json` chỉ patch mới nhất. Mỗi release ghi base=1.0, upstream version, checksum, dung lượng và các phiên bản đã test.

## Làm patch kế tiếp
1. Đọc baseline 1.0, overlay 1.0.1 và các patch đã phát hành; lấy thêm gói upstream mới.
2. Tạo trạng thái đích đầy đủ bằng merge upstream + Việt hóa/mod. Dùng các bản gốc làm base khi so sánh.
3. Từ trạng thái đích, lấy **toàn bộ khác biệt còn cần so với 1.0**, không chỉ phần khác với 1.0.1. Bao gồm launcher, font/UI, scripts, JAR, bot chat và những sửa lỗi trước đó còn phù hợp.
4. Gộp cấu hình riêng với defaults mới; không chép nguyên file cũ đè lên. Bản cài hiện tại giữ mọi giá trị đang có và thêm key mới; khi upstream đổi default phải đối chiếu baseline trước khi quyết định giữ/đổi.
5. Nếu phải xóa tệp cũ, dùng danh sách xóa tường minh đã kiểm tra phạm vi; không xóa thư mục dữ liệu hoặc suy ra xóa từ việc tệp vắng trong patch.
6. Cập nhật danh sách SHA/build được hỗ trợ trong installer; không chỉ chấp nhận mỗi bản ngay trước đó. Từ chối bản mới hơn để tránh hạ cấp.
7. Dừng qua yêu cầu lưu server, xác nhận đã thoát rồi mới thay tệp. Backup các tệp cũ và có rollback nếu ghi lỗi.
8. Chạy QA từ 1.0 sạch, từ bản 1.0.x đang dùng, cài lặp và giả lập lỗi ghi. Kiểm tra save, lựa chọn giới tính, cấu hình, bộ bảo vệ Việt hóa, server/AI/modules.
9. Giữ báo cáo, SHA và ZIP mới có tên riêng. Không dựng lại ZIP 13 GB nếu người dùng chỉ cần patch.

## Cài cho người chơi
Giải nén patch vào thư mục có `CHOI-NGAY.bat` và `Du-lieu`; chạy file `CAP-NHAT-<phiên-bản>.bat`, đợi thành công rồi mở game. Không dùng updater upstream ghi đè bộ Việt hóa chia sẻ.

## Thông báo group cho mỗi lần cập nhật
Mỗi release lưu `announcements/<version>.txt` và gửi bản copy-ready cho chủ dự án:
- Một dòng phiên bản.
- 2–4 thay đổi đáng chú ý; không hứa đã test một fix chỉ được upstream công bố.
- “Có 1.0 thì cài patch mới nhất, không cần cài từng patch.”
- Chỉ ghi giữ save/cấu hình/AI khi đã kiểm chứng. Không tự đăng vào group thay người dùng.
