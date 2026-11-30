# 1.0.5: lỗi chạy CAP-NHAT trên Windows — 30/11/2026

## Tái hiện và nguyên nhân

[OBSERVED] Trích `CAP-NHAT-1.0.5.bat` trực tiếp từ ZIP đã phát hành (SHA256 `98f04593681750ed17bd8965fb0ff39bfe59bb0f9af2089624460cb232e3ac48`). File có 16 LF, **0 CRLF**, chứa 75 byte ngoài ASCII. Chạy bằng cmd.exe thật trong fixture riêng tái hiện đúng các lỗi người chơi chụp: `'lên'`, `'tch'`, `'/b'`, `'nhật' is not recognized`, cùng lỗi đường dẫn.

Builder đọc template bằng read_text (chuẩn hóa CRLF thành LF), rồi ghi UTF-8/LF cho mọi loại file. Cmd.exe đọc sai vị trí/ký tự trong batch UTF-8/LF. Các kiểm thử trước gọi trực tiếp installer Python và kiểm tra dữ liệu ZIP, chưa chạy entrypoint BAT nên bỏ sót lỗi này. Bốn BAT còn lại trong payload là ASCII/CRLF và không bị lỗi đóng gói đó.

## Sửa

- Template chạy cập nhật dùng ASCII, không BOM; nội dung thông báo chi tiết của Python vẫn có tiếng Việt.
- Builder bắt buộc mã hóa ASCII/CRLF cho BAT sinh ra, bất kể Git/runner dùng xuống dòng nào. Không chỉ sửa newline của template rồi để builder làm mất CRLF lần nữa.
- Quote đường dẫn, tắt delayed expansion trong thân BAT, kiểm tra thiếu runtime/installer trước khi gọi, giữ đúng exit code của Python qua lệnh pause.
- Giữ phiên bản **1.0.5**, revision `installer-crlf-20261130`; không thay core, 236 tệp payload, cấu hình, model hoặc save.

## Kiểm thử mới

`tools/test_windows_launcher.py` đọc **BAT từ ZIP đầu ra**, kiểm tra toàn bộ BAT trong ZIP là ASCII/CRLF, rồi chạy cmd.exe thật với probe nhận argv/exit code. Probe không mở server hoặc database; kiểm thử installer Python vẫn chạy riêng.

8 ca: đường dẫn ASCII, có dấu cách, tiếng Việt, `& ( ) !`, shell cha bật delayed expansion, Python trả 23, thiếu runtime, thiếu install.py. Kiểm tra đủ ba argv (đường dẫn install.py, --root, root), exit code đúng và không còn lỗi "not recognized". `validate_update.py` chạy gate này trước khi cho phép phát hành.

Người đã tải ZIP cũ: chỉ thay CAP-NHAT-1.0.5.bat từ gói sửa nhỏ rồi chạy lại. Không yêu cầu xóa game, save, tài khoản hoặc cài lại bản full1.0. Giữ checksum/ZIP lỗi làm mốc lịch sử; bản mới phát hành dưới tag build mới cùng số phiên bản.
