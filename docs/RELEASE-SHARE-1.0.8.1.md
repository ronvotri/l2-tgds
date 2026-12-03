# Việt hóa 1.0.8.1 — phục hồi quái nhiệm vụ Saga

Người chơi báo Gladiator → Duelist, quest73, Tablet of Vision thứ ba báo Iron đang có mặt nhưng không xuất hiện. Đây là lỗi script chung, không phải dịch sai bypass. Script lưu cờ spawned/Quest0 vào QuestState nhưng NPC và SPAWN_LIST chỉ ở RAM. Restart/mất NPC giữa trận để lại cờ chặn lần triệu hồi sau.

## Sửa

- Gộp vào một patch tích lũy từ full1.0, hỗ trợ cài trên1.0.8; không cần chuỗi patch hoặc reset quest/save.
- Script AbstractSagaQuest kiểm tra NPC còn sống/thực sự trong World, đúng chủ và đúng loại trước khi tin cờ lưu. Tự phục hồi khi quái mất; nếu cờ bị timer cũ xóa mà NPC vẫn còn, đồng bộ lại để tránh gọi trùng.
- Áp dụng guardian/Iron tại bia3, Halisha và cặp NPC/quái ở bia cuối cho31 Saga đang có. Giữ đồng minh còn sống và bước nhận thưởng; chặn gọi sai NPC/sai bước, không cấp sẵn amulet hoặc hoàn thành quest.
- Chặn đọc NPC/owner đã biến mất trong callback; dùng concurrent map khi timer và tương tác cùng đọc danh sách.
- Sau cập nhật, lưu/tắt và mở server lại; người bị kẹt đóng lời thoại cũ, nói chuyện với đúng bia và chọn triệu hồi. Không cần hủy nhiệm vụ. Halisha vẫn theo điều kiện huy hiệu native.

## Kiểm tra

[OBSERVED] Mô phỏng cờ đã lưu spawned=1 nhưng không có NPC trên bản trước: trả lời đang có quái, không gọi lại. Ca chạy native đầu tiên thất bại tại Phoenix Knight, xác nhận ảnh hưởng mã chung; Duelist dùng cùng nhánh. Kiểm thử native sau sửa đã qua31 Saga/372 ca, gồm Duelist, hồi phục khi mất NPC, chống trùng, cách ly người chơi, Halisha, giữ đồng minh bia cuối và bảo vệ bước nhận thưởng. Bản cuối bổ sung ca timer cũ xóa cờ trong khi NPC còn sống:31 Saga/403 ca đều qua.

Rà2232 trang hội thoại Việt của31 Saga: không thiếu trang, toàn bộ action/bypass khớp native. Tất cả253 payload của1.0.8 giữ nguyên hash; chỉ thêm script chung,254 payload tổng. Không đổi core, client, config, AI, GM BOM hoặc buff120 phút. Thêm recipe giao đến người chơi và fixture/guard cùng nguồn; sửa fixture đơn lẻ không đủ.

Kiểm thử dùng server/DB cô lập và nhân vật tổng hợp, không phải chơi hết quest trên client hay đọc save người báo lỗi. Giữ riêng artifact1.0.8 cũ; metadata1.0.8.1 chỉ công bố khi QA/publish hoàn tất.

[OBSERVED] Gói cuối1.0.8.1 qua local full compile,8 ca CMD và Windows PowerShell5.1 GM UI, cài/cài lặp/rollback,6 module,23 loot,9 buff và31 Saga/403 ca. SHA256 `32acdf5830a3c2448c48b83bb86832b60fa35ae89637195c0d0a684b9321ea07`,14.141.135 byte. Client gameplay/full quest playthrough chưa chạy.

[OBSERVED] Main/demo đã cài sau backup: mỗi bản437 tệp save giữ nguyên hash; main471 tệp bảo vệ đúng. Separate source chuyển sang phiên bản riêng, không sửa bản nguồn trước. [Actions47185810415](https://github.com/ronvotri/l2-tgds/actions/runs/47185810415) build/publish thành công; [release build11](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.8.1-build-11) có digest/dung lượng trùng ZIP local, không tải lại. Xuất `E:\L2-Phat-Hanh\L2-VietHoa-Patch-1.0-len-1.0.8.1.zip`; giữ nguyên artifact/hash1.0.8 trước.
