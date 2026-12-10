# Kiểm tra Living Worlds đến v0.5.19 — 11/12/2026

## Mốc đã xác minh

Đọc trực tiếp [feed chính thức](https://updates.l2livingworlds.space/releases.json) ngày 11/12/2026 và kiểm tra ZIP server v0.5.19. Đây là kiểm tra cập nhật, chưa thay source lock, release metadata, game cài đặt hoặc save.

| Bản | Công bố theo giờ Việt Nam | Nội dung chính |
|---|---|---|
| v0.5.16 | 06/12/2026 | Cleric Heal/Battle Heal, whisper Living bot khi EnableFakePlayers tắt, stall đúng ngoại hình; quest item multiplier cho 38 quest lặp; Tutorial và UI |
| v0.5.17 | 09/12/2026 | Bot chọn/mua gear theo nghề và ngân sách, newbie quest thưởng shots, tùy chọn ClassChangeAtMaster; accuracy, shield, Skill Mastery, debuff cap; chia mục tiêu đánh adds trong raid; text/world/module/UI |
| v0.5.18 | 10/12/2026 | Hotfix đúng loại vũ khí cho bot; giới hạn nhân power Soulshot về nhóm skill retail phù hợp, sửa sát thương skill monster/raid tăng ngoài ý muốn ở .17 |
| v0.5.19 | 10/12/2026 | Combat Recorder mới, mặc định tắt; công bố launcher1.0.1 và bind database vào máy cục bộ |

Bản Việt hóa phát hành hiện hành vẫn **1.1 / v0.5.15 build15**. Remote main `41acf01554b635f2e25ddadc2efdbb0ec654ba68` trước lượt kiểm tra đã có nghiên cứu .16–.18, chưa có pin/build chứng minh tích hợp chúng. Giữ [nghiên cứu .16–.18](RESEARCH-LW-0.5.16-0.5.18.md) làm danh sách kiểm tra chi tiết; các phát biểu “chưa lấy được feed/ZIP” trong đó là trạng thái lịch sử, đã có thêm bằng chứng ở lượt này.

## ZIP v0.5.19 đã kiểm tra

- [Gói server chính thức](https://updates.l2livingworlds.space/releases/v0.5.19-patch/L2J-Offline-Patch.zip): 10.066.981 byte, khớp size trên feed; ZIP CRC qua.
- SHA256 tính trên tệp tải: `a6fc408ffc32173886c702ace8697e4418b461a2e7cfabb16fefb06345f01644`. Feed không cung cấp digest riêng để đối chiếu; không gọi đây là digest do upstream công bố.
- So với các lớp native đã khóa của1.1 (base0.5.0 +0.5.13 +0.5.15):179 tệp đổi/mới,19 tệp đã có recipe trong gói Việt hóa; GameServer.jar có165 mục đổi/thêm/bớt. Đây là kiểm tra inventory/hash, chưa phải rà xong hành vi của165 mục.
- Các điểm cần gộp lại gồm Player.ini, FakePlayers.ini, living-population module.ini/script, core-modules.txt, NpcViewMod, quest/Tutorial, editor và core. Đặc biệt giữ form custom bot bằng ID, bridge404, party corpse retention, loot, buff120, Saga và tiếng Việt khi rebase.
- ZIP mới chứa `CombatRecorderModule.java`, `module.json`, `MODULE.md`, `config/module.ini`. Payload launcher trong ZIP chỉ có version.txt; không suy ra standalone launcher1.0.1 đã nằm trong patch Việt hóa.

## Combat Recorder theo cấu hình và tài liệu thực tế

- `Enabled=False`; ghi thao tác đánh, dùng skill/vật phẩm, di chuyển, trạng thái và kết quả giao chiến để làm dữ liệu huấn luyện về sau.
- Dữ liệu nằm ở `game/log/combat-recordings`, tệp `jsonl.gz`; tối đa25MB mỗi tệp,500MB cả thư mục rồi tạm dừng.
- Tài liệu/module quy định bỏ qua bot, autopilot, companion và offline trader. GM được ghi nếu bật module và giữ `RecordGameMasters=True`; RecordInTown=False.
- Tài liệu quy định không ghi account name, character name hoặc chat, dùng ID thay thế; `recorder-id.txt` giữ tại máy. Chưa audit toàn bộ đường ghi dữ liệu ở lượt kiểm tra này.
- Không tự bật recorder hoặc gửi dữ liệu. Chưa có bằng chứng bản .19 đã triển khai một mô hình chiến đấu học từ các bản ghi này.

## Trước khi tích hợp

Rà native/core diff và những lớp patch cần giữ; kiểm tra đủ các file qua từng archive trước khi thay pin. Test lại shot/recharge và skill power đúng whitelist .18, Cleric heal, whisper, mua gear và class branch, quest multiplier/exact-count, native party/loot/taming, cấu hình/installer/rollback. Recorder cần kiểm tra trạng thái tắt, lọc đối tượng và giới hạn ghi trên thế giới thử riêng.

Không suy ra hotfix shot power .18 đã giải quyết báo cáo auto bless chỉ kích hoạt một lần. Việc đó cần bài tái hiện riêng. Không thay số release Việt hóa hoặc công bố tích hợp chỉ dựa trên kiểm tra này.
