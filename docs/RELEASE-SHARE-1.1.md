# L2 Việt hóa 1.1 / Living Worlds v0.5.15

[Tải patch](https://github.com/ronvotri/l2-tgds/releases/download/vi-1.1-build-15/L2-VietHoa-Patch-1.0-len-1.1.zip) · [Windows build/publish](https://github.com/ronvotri/l2-tgds/actions/runs/47595882439)

Gộp v0.5.14/v0.5.15 trên bản full1.0. Chỉ cần một patch mới nhất. Giữ save, AI gemma3:12b, thiết lập riêng, GM và buff120 phút.

[Log đầy đủ về tính năng và sửa lỗi](../releases/LOG-1.1.txt), gồm chế tạo nguyên liệu/shots theo số lượng, shop chế tạo, đời sống bot, rate boss/spoil, dữ liệu thế giới và các sửa riêng của bản Việt hóa. Log ngắn dưới đây chỉ tóm tắt các lỗi chính.

- Sửa tạo bot gửi nguyên `$cls`, chọn nghề bằng ID server và tách điều khiển trong form.
- Sửa404 khi file hàng đợi bot chưa tồn tại; giữ xác thực và chống ghi đè revision.
- Bot được tuyển trong party online chờ hồi sinh, không tự rời vì chết quá60 giây. Giữ hồi sinh và rời nhóm khi owner/party không còn hợp lệ.
- Dịch35 luật trả lời dự phòng, thêm10 trigger Việt; bổ sung hướng dẫn xinPT/tạo bot.
- Giữ các chẩn đoán Subclass, Saga/Iron7333 và SS/BSS từ PR20.

## Kiểm tra

387 payload, ZIP 14919355 byte. SHA256 `39b8e39815b3ebe204035316e8a0ce62543f12187811c5ad7c12510783a5d32f`; digest/size asset công khai khớp local. PR21 build14 và main build15 đều qua. Local full compile, XML, menu, CMD8 ca, PS5.1, installer/gộp cấu hình/rollback và server DB riêng đều qua.

Native: custom designs93 ca, học Shield3/Might3/Haste2 ở Prophet/Hierophant70/80; party death5 ca (1s/61s/1h, hồi sinh và owner offline); loot23, buff9, Saga31/527, shots15 tổ hợp/150 vòng, cast50 và Subclass62 lớp/2 luồng HTML-packet. Tất cả qua.

Thử Flask với model thật gemma3:12b, bộ nhớ tạm: lượt xác nhận có `[[PARTY]]`, lệnh nhóm có `[[ASSIST]]`, khoảng12–14s mỗi câu sau nạp model. Không suy ra client đã nhận lời mời hoặc mọi bot sẽ trả lời như nhau.

## Cài tại máy chủ dự án

Main/demo đang đóng trước khi cài. Đã sao lưu và kiểm tra archive; main601 protected hashes,441 tệp save giữ nguyên; demo437 tệp save giữ nguyên. Source riêng chuyển v0.5.15-vi. Không khởi động lại hai bản sau lượt cài.

## Giới hạn

Báo cáo bless chỉ dùng một lần và Subclass hoàn tất quest vẫn không đổi: chưa tái hiện ca của người báo, không ghi là đã sửa. Chưa chơi client Interlude thực tế hoặc soak dài. Không đưa launcher exe mới hay Classic client vào bản Interlude. Bốn chỉnh tọa độ raid cho DB cũ chưa tự chạy; không reset bảng/timer.

[Điều tra chi tiết](INVESTIGATION-1.1-BOTS-20261206.md). Không thay điều kiện quest/solo, không phát7333 hoặc reset nhân vật.
