# L2 Việt hóa 1.2 / Living Worlds v0.5.19

[Tải patch](https://github.com/ronvotri/l2-tgds/releases/download/vi-1.2-build-19/L2-VietHoa-Patch-1.0-len-1.2.zip) · [Log đầy đủ](../releases/LOG-1.2.txt) · [Windows build/publish](https://github.com/ronvotri/l2-tgds/actions/runs/48612807552)

Gộp .16/.17/.18/.19 trong một patch tích lũy từ full1.0. Giữ save, cấu hình, AI/model và các sửa1.1; buff/Dance/Sing mặc định120 phút.

## Kiểm tra và artifact

644 payload; ZIP 15434291 byte, SHA256 `5627d6a45ba7e2f45ff405e663db7cfeecd9705b238da7f54f88c0b94186311e`. Digest/size asset GitHub khớp local. CI18 của PR23 và main build19 qua full compile, CMD8 ca, PS5.1, XML/locale, config bridge, brain routes, nâng cấp/cài lặp/drift/downgrade/rollback. Default debuff cap25→95 và custom50 giữ nguyên; ClassChangeAtMaster/Recorder mặc địnhFalse.

Native: loot25 (module chặn item và Adena), update26 (hit rate, Soulshot power whitelist, weapon paths, Cleric Heal/Battle Heal), recorder10 (off/filter/identity/state/quota/writer), buff9, Saga31/527, shots15 tổ hợp/150 vòng +50 cast, Subclass8/62/2 HTML-packet flows, custom bot93, party death5. Recorder test dùng source native trong script loader của thế giới QA, không bật module trên game người chơi.

Lượt dữ liệu cuối chỉ đổi brain/knowledge/quest_index_vi.json để grounding quest255 dùng trang Tutorial Việt mới. ID/starter/schema344 quest giữ nguyên. Binary/script/config/UI giữa hai ứng viên byte-identical; local chạy delta/brain checks, CI18/19 chạy lại toàn bộ từ nguồn sạch.

## Sao lưu và cài tại máy chủ dự án

Main/demo đang đóng trước khi cài và được giữ đóng sau khi cài. Đã đọc lại archive backup, đối chiếu861 protected hashes của main và save trước/sau: main441, demo437 tệp không đổi. Metadata nguồn riêng chuyển v0.5.19-vi, main giữ bốn bridge5000, demo15444; RecorderFalse.

Gói local ở E:/L2-Phat-Hanh/L2-VietHoa-Patch-1.0-len-1.2.zip; log ở LOG-1.2.txt. ZIP/checksum1.1 và các release cũ giữ nguyên; ứng viên1.2 chưa công bố có thư mục lịch sử riêng.

## Giới hạn kỹ thuật

Chưa chơi client thật hoặc soak dài; Classic client/standalone launcher là phạm vi riêng. Không tự áp bốn câu SQL vị trí raid của .15 vào DB cũ. Không tuyên bố đã tái hiện hoặc sửa hết ca auto bless/Subclass của người báo. Không reset quest/save hoặc phát item để lách điều kiện. [Chi tiết gộp và evidence](INTEGRATION-1.2.md).
