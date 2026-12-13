# Việt hóa 1.3 · Living Worlds v0.5.21

[Tải ZIP](https://github.com/ronvotri/l2-tgds/releases/download/vi-1.3-build-21/L2-VietHoa-Patch-1.0-len-1.3.zip) · [Log đầy đủ](../releases/LOG-1.3.txt) · [Báo cáo máy chủ](../releases/1.3.json) · [Build 21](https://github.com/ronvotri/l2-tgds/actions/runs/49122063609)

Gói tích lũy gồm 665 tệp nội dung, trong đó 38 tệp mới hoặc thay đổi so với 1.2. Máy chủ gộp v0.5.20 và v0.5.21, giữ giao diện tạo bot Việt hóa của client Interlude. Bản vá Classic và launcher độc lập thuộc gói riêng. ZIP GitHub có 15977538 byte, khớp SHA-256 của ZIP đã thử trên Windows.

`d21526a18ee8740bb80ceb4dc4e8fcde8de8c1c927678776601492673d9e3c67`

## Cách cài và kiểm tra nhanh

1. Chạy DUNG-VA-LUU.bat và chờ máy chủ dừng. Giải nén ZIP cạnh CHOI-NGAY.bat rồi chạy CAP-NHAT-1.3.bat.
2. Nếu GM còn [Invisible], gõ `//vis` một lần rồi đăng nhập lại cùng nhân vật. `//invis` trả lần đăng nhập sau về cấu hình GM mặc định. Người chơi vẫn giữ quyền riêng. Màu tên do danh hiệu hoặc chức năng khác không bị ép đổi.
3. Đưa giáp đúng hạng cho bot ngoài giao tranh qua cửa sổ giao dịch, xác nhận rồi nhắn riêng `wear it`. Tùy chọn tăng Adena khi săn và buff miễn phí mặc định tắt.
4. Muốn dùng `.apon`, bật AutoPotionsEnabled trong AutoPotions.ini trước khi chạy máy chủ. Thứ tự mới ưu tiên bình hồi theo thời gian. Danh sách tự chỉnh vẫn được giữ.

## Kết quả kiểm thử

- Đã biên dịch 929 script, kiểm tra 1.789 tệp XML, 47 trang hành động nhiệm vụ, giao diện PowerShell 5.1, tám ca CMD và ba đoạn JavaScript trong trang cấu hình. Đã thử cầu nối cấu hình và sáu chế độ chat qua Flask với mô hình giả lập.
- Trình cài qua 19 mốc phiên bản mô phỏng, chạy lặp, từ chối hạ phiên bản, phát hiện tệp bị sửa và khôi phục khi gặp lỗi. Kiểm tra riêng thứ tự bình mặc định và tùy chỉnh. Đã dùng trình cài thật trên demo 1.2.
- Máy chủ chạy với MariaDB mới, nạp sáu module và dừng bình thường. Đã kiểm tra lưu hiện hình qua nạp lại, nhân vật khác cùng tài khoản, màu tên bot và phân quyền GM. 31 Saga qua 527 ca, shot qua 150 chu kỳ và 50 lần dùng kỹ năng, Subclass qua 8 ca và 62 lớp cùng 2 luồng gói tin, tạo bot qua 93 ca, bot chết trong nhóm qua 5 ca.
- Đã gọi trực tiếp mã Java kiểm tra bốn dạng yêu cầu mặc quà và tỷ lệ Adena khi tắt hoặc đặt 0, 50, 100, 1000%. Combat Recorder 0.1.5 mặc định tắt.
- Đã sao lưu ngoại tuyến, đọc lại bản sao và so sánh mã băm sau cài. Bản chính có 883 tệp được bảo vệ, 441 tệp dữ liệu giữ nguyên. Demo có 437 tệp dữ liệu giữ nguyên. Cổng AI chính 5000 và demo 15444. Nguồn riêng v0.5.21-vi.

## Phạm vi

Chưa chơi trực tiếp bằng client, chạy mô hình AI thật hoặc thử tải dài. Các ca tự động không xác nhận toàn bộ tình huống người chơi từng báo về Bless và Subclass. CI mô phỏng mốc bản cũ, không dùng save cá nhân hoặc bản full 1.0 thật.
