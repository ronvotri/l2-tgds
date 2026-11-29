# Bản đồ Classic P110 — tệp bổ sung cho 1.0.5

Tệp `LivingWorld-Classic-P110-map-fix.zip` do chủ dự án cung cấp, đã kiểm tra CRC và SHA256:

- ZIP: 2925 byte, SHA256 `f815b6567c9dba1ca4b29ed7c094c07393e29e0ddfd74160296c9684d3d7c560`.
- Chỉ chứa dữ liệu client `system/MinimapRegion_Classic.dat` (2096 byte), README và checksum. SHA256 tệp DAT: `a1b6a1821a8ae7fd5d97e3e889401c6a772ac30fd077c7f1e0a73d0a86630248`.
- Giữ nguyên byte từ tệp cung cấp, không dịch/đổi định dạng binary. Phân phối dưới dạng asset riêng cùng Release 1.0.5; không đưa binary client vào cây Git.

## Cách cài cho người dùng Classic

1. Cập nhật server bằng patch Việt hóa 1.0.5.
2. Thoát hẳn **client Classic P110**. Mở đúng thư mục client chứa `system`, `maps`, `textures`.
3. Sao lưu `system/MinimapRegion_Classic.dat` hiện có sang nơi riêng.
4. Giải nén ZIP map vào thư mục client đó, chấp nhận thay đúng tệp DAT trên, rồi mở lại game.

Đây là tệp dành riêng cho Classic P110. Bản Interlude Việt hóa tiếp tục dùng tài nguyên client sẵn có; trình cài server 1.0.5 không tự chép DAT này vào bất kỳ client nào. Các sửa damage, inventory/weight, shop, craft, skill reuse và potion cần core server mới; chỉ chép bản đồ không thay thế cập nhật server.

[UPSTREAM] Tệp sửa nhãn bản đồ theo ghi chú nhà phát triển. [OBSERVED] CRC/checksum và phạm vi tệp đã kiểm tra; chưa chạy client Classic để xác nhận bản đồ bằng mắt.
