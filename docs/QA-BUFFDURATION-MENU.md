# Thời lượng buff bị thiếu trong menu World

[UPDATE 30/11/2026] Đã gộp và phát hành trong 1.0.5 / v0.5.6 theo yêu cầu chủ dự án. Phần review-only bên dưới ghi lại trạng thái lúc sửa 1.0.4.1.

[OBSERVED 2026-11-29] Repo main kiểm tra: `7ae9eb6913e01b726521975ad253cd99115e8675`. Tái hiện trên ZIP 1.0.4.1 phát hành thật: SHA256 `6301480af4a924a08ca8d5b3e177c830c77083b7ab39c379520a3274b256d901` ([nguồn](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.4.1-build-3)). Không phát hành bản mới, không cài lên máy chủ đang chơi.

## Nguyên nhân và sửa

`PANELS` có `buffduration`, `group: "World"`, `file: "Player.ini"`. Tuy nhiên `navItems()` dùng danh sách sidebar viết riêng, không tự sinh từ `PANELS.group`; danh sách World thiếu `cfg("buffduration")`. `palIndex()` lại duyệt trực tiếp `PANELS.fields`, vì thế tìm "buff" vẫn có hai thông số và mở trang được. Lớp dịch giao diện chỉ dịch nhãn/tooltip và text DOM, không xóa mục menu hay đổi ID/group/file/key/default.

Thêm `cfg("buffduration")` vào danh sách World, sau Gameplay, trước Combat limits. UI sau materialize chỉ khác đúng một dòng điều hướng. Recipe hash cập nhật từ `fa2bbd3cf09b6fb3d33629df9edcc9b9f85778ce731b06541cec7d1b99eac3b2` sang `80f889d8edce82245ffefc0af9cdc133c435b83ec31c77e1a47bb6b45e27875b`. Giữ nguyên delta Player.ini, bridge lưu cấu hình, logic thời lượng, schema và lớp dịch.

## Kiểm thử đã chạy

Headless Microsoft Edge + Playwright 1.65.1, HTML/config_bridge.js/config_server.py từ ZIP phát hành, Flask thật trong fixture riêng, không mock lệnh ghi API. Bộ chạy tái lập: `tests/config-buffduration/README.md`.

- Trước sửa: không có buffduration trong World/sidebar; tìm "buff" mở được trường Buff. Lỗi được tái hiện.
- Sau sửa: đúng một mục **Thời lượng buff**, dưới tiêu đề DOM **Thế giới**; bấm menu mở đúng panel. Search có cả trang và trường, chọn trang mở đúng panel.
- Lớp dịch vẫn giữ `group=World`, `file=Player.ini`, ID/key và default `120` của cả hai ô; DOM tiếng Việt hiển thị đúng.
- Lưu Buff = 180 phút, Dance/Sing = 90 phút bằng nút Save qua API thật, reload trình duyệt vẫn 180/90. Kiểm tra đủ 66 buff = 10800 giây, 26 Dance/Sing = 5400 giây.
- Đặt Buff = 0: chỉ bỏ 66 override Buff; 26 Dance/Sing vẫn 5400. Reload đúng 0/90. Nhập lại 120/120 và lưu thành công.
- Các ID ngoài nhóm (99999, 366, 4215), khóa cấu hình riêng, giá trị/nhận xét INI khác và save sentinel giữ nguyên. Không ghi khóa ảo ViBuffDurationMinutes/ViDanceSongDurationMinutes ra INI. Chỉ chấp nhận chuẩn hóa CRLF → LF của trình lưu sẵn có.
- Thiếu Player.ini: menu và search đều không đưa ra trang buff, theo quy tắc chung của các trang cấu hình.
- Không có lỗi JavaScript. `git diff --check` qua.

Không chạy server/gameplay: thay đổi chỉ là đăng ký menu; không sửa hiệu ứng skill hoặc mã server. Mặc định buff 120 phút, metadata phát hành, ZIP cũ và save người chơi giữ nguyên. Main có tự phát hành khi push, vì vậy giữ sửa đổi trên nhánh review; chỉ merge/phát hành sau khi chủ dự án được báo và chấp thuận.
