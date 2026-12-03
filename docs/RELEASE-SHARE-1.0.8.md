# Việt hóa 1.0.8 / Living Worlds v0.5.12

Một ZIP tích lũy từ full1.0, giữ save, thiết lập, AI gemma3:12b, wiki, camp/pull, craft/trade, danh mục item và buff mặc định120 phút.

- [UPSTREAM] Gói chính thức chỉ thay version.txt, GameServer.jar, LoginServer.jar và tools/l2admin/index.html; không thay INI. Nguồn: https://updates.l2livingworlds.space/releases.json
- [OBSERVED] Rà26 mục core mới/đổi;3613 mục sau gộp. Giữ158 fixture guards. UI gộp ba chiều không xung đột, giữ bản dịch/menu Thế giới và trang thời lượng buff; thêm color-scheme và màu trường nhập tương ứng dark/light.
- API module mới cho ngưỡng bắt đầu/dừng Heal/Recharge và override raid; giữ mặc định khi chưa có module đăng ký. Đây không phải lệnh hay slider cho người chơi mới. CheckMerge kiểm tra SupportBand và mặc định ModuleSupport không bật.
- Bản sửa GM UTF8 BOM cho Windows PowerShell5.1 được giữ nguyên.
- [OBSERVED] Local build,928 scripts,9 PS1/GM panel handlers,8 CMD cases trên ZIP thật, cumulative installer/rollback,6 native modules,23 loot cases,9 buff checks qua. Browser kiểm tra chuyển dark/light, lưu theme, menu World, tìm buff, lưu/tải lại180/90,92 ID,0 và reset120 qua.
- Classic client fix được upstream công bố nhưng tệp client mới là gói riêng, chưa được cung cấp. Không chép P110 cũ vào Interlude và không tuyên bố đã cập nhật/kiểm thử bộ client Classic mới.
- Chưa kiểm thử client gameplay, AI inference hoặc soak kinh tế dài. Kết quả cài main/demo và Actions được ghi sau khi hoàn tất.

[OBSERVED] Main/demo đã cập nhật với backup; mỗi bản437 tệp save giữ nguyên hash, main470 tệp bảo vệ khớp. ZIP13.970.821 byte, SHA256 `c12b65ecdeea70bb22d1172957dcb9985d732eecff04b23f55e359e059bdd785`. Xuất `E:\L2-Phat-Hanh\L2-VietHoa-Patch-1.0-len-1.0.8.zip`.

[OBSERVED] GitHub [run47091710101](https://github.com/ronvotri/l2-tgds/actions/runs/47091710101) build và publish thành công. [Release build10](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.8-build-10): digest và dung lượng asset trùng ZIP local, không tải lại. Metadata chính xác trong releases/1.0.8.json; các bản cũ giữ nguyên.
