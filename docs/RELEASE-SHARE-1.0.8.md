# Việt hóa 1.0.8 / Living Worlds v0.5.12

Một ZIP tích lũy từ full1.0, giữ save, thiết lập, AI gemma3:12b, wiki, camp/pull, craft/trade, danh mục item và buff mặc định120 phút.

- [UPSTREAM] Gói chính thức chỉ thay version.txt, GameServer.jar, LoginServer.jar và tools/l2admin/index.html; không thay INI. Nguồn: https://updates.l2livingworlds.space/releases.json
- [OBSERVED] Rà26 mục core mới/đổi;3613 mục sau gộp. Giữ158 fixture guards. UI gộp ba chiều không xung đột, giữ bản dịch/menu Thế giới và trang thời lượng buff; thêm color-scheme và màu trường nhập tương ứng dark/light.
- API module mới cho ngưỡng bắt đầu/dừng Heal/Recharge và override raid; giữ mặc định khi chưa có module đăng ký. Đây không phải lệnh hay slider cho người chơi mới. CheckMerge kiểm tra SupportBand và mặc định ModuleSupport không bật.
- Bản sửa GM UTF8 BOM cho Windows PowerShell5.1 được giữ nguyên.
- [OBSERVED] Local build,928 scripts,9 PS1/GM panel handlers,8 CMD cases trên ZIP thật, cumulative installer/rollback,6 native modules,23 loot cases,9 buff checks qua. Browser kiểm tra chuyển dark/light, lưu theme, menu World, tìm buff, lưu/tải lại180/90,92 ID,0 và reset120 qua.
- Classic client fix được upstream công bố nhưng tệp client mới là gói riêng, chưa được cung cấp. Không chép P110 cũ vào Interlude và không tuyên bố đã cập nhật/kiểm thử bộ client Classic mới.
- Chưa kiểm thử client gameplay, AI inference hoặc soak kinh tế dài. Kết quả cài main/demo và Actions được ghi sau khi hoàn tất.
