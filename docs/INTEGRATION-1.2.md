# Gộp Việt hóa 1.2 / Living Worlds v0.5.19

Chủ dự án chốt1.2 ngày11/12/2026, yêu cầu giữ save/các sửa cũ và log đầy đủ. [Log cho người chơi](../releases/LOG-1.2.txt). Trạng thái: đã phát hành1.2 build19 và cài main/demo qua backup; digest/size asset khớp ZIP local.

## Nguồn và gộp dữ liệu

- Feed xác minh .16/.17/.18/.19. SHA256 .19 `a6fc408ffc32173886c702ace8697e4418b461a2e7cfabb16fefb06345f01644`,10.066.981 byte, ZIP CRC qua. Kiểm tra .16/.17/.18 không có tệp payload nào vắng trong .19.
- Giữ các lớp native base0.5.0 + previous0.5.13 + prior0.5.15 trước lớp mới .19. Không bỏ dữ liệu cũ mà patch mới không chứa.
- Rà179 tệp native và165 mục core đổi/thêm/bớt; `GearRules$Cover.class` bị loại upstream. Core hooks cũ vẫn qua kiểm tra cấu trúc; reference mới chỉ chấp nhận đúng tập thay đổi native, sau đó đúng một helper tùy chỉnh được gộp thêm cho ModuleLoot.
- 97 trang Việt giữ văn bản dịch, đối chiếu lại action với native; sửa Tutorial `bypass -h TE...` thành `link TE...`, bỏ liên kết Back bị lặp, chỉnh giá800/SP50/cấp phép hỗ trợ8–25; đồng bộ HP/MP placeholders và bố cục NpcView. Miss Queen có trang Việt tương ứng với native actions.
- Quest grounding lấy các trang Việt thực sự được giao trong payload làm ưu tiên trên baseline đóng băng. ID/starter/schema của344 quest giữ nguyên; nội dung quest255 được cập nhật cùng Tutorial, có gate xác nhận câu hỗ trợ8–25. Thay đổi cuối này chỉ chạm một payload knowledge JSON, không đổi core/script/config.
- Rebase module LivingPopulation mới trên form custom bot đã sửa; giữ ID nghề, giới hạn sở hữu, bridge404 và kiểm tra revision. Giữ buff120, GM, AI, Saga, party corpse retention, nhặt hộ, wiki/craft và các native/fixture guard.
- INI snapshot1.1 giữ nguyên để gộp ba chiều. Default MaxAbnormalStateSuccessRate25→95, custom cap giữ giá trị riêng. ClassChangeAtMaster và Combat Recorder mặc định False. BridgeWeapon bị upstream bỏ sử dụng; installer có thể giữ dòng cấu hình cũ như khóa riêng, native mới không đọc dòng này.
- API chia đồ mới có thể chặn người nhận. Helper LootToPlayers giữ kết quả native và hỏi ModuleLoot khi chọn người nhận; khi không ai nhận hợp lệ thì giữ vật phẩm/Adena trên đất.

## Kiểm tra ứng viên

Lượt native mới nhất đã qua với DB riêng: loot25 ca (thêm item/Adena bị module chặn), buff9, Saga31/527, shot15 tổ hợp/150 vòng,50 cast thật, Subclass8 ca/62 lớp/2 luồng HTML-packet, custom bot93 thiết kế, party death5.

Update12Smoke26 ca: accuracy880/1000 ở độ chính xác ngang nhau, sàn275/trần980, whitelist power Soulshot gồm các skill retail và loại Whirlwind/magic/NPC skill; weapon path melee/archer/dagger; ModuleLoot boolean rules; Cleric30 ưu tiên Heal và emergency Battle Heal.

RecorderFilterSmoke10 ca dùng đúng source module trong test script loader: default off không tạo thư mục; lọc client rỗng/phantom; ID không theo tên; state không có tên/account fixture; quota dừng capture và native writer không mở thêm file khi hết chỗ. Writer/thread/files chỉ trong thế giới thử, không bật module trên game người chơi. Source copy thử được xóa sau smoke để không trùng class khi full compile.

Full compile, Windows CMD/PS5.1, XML/locale, brain routes, installer/repeat/drift/downgrade/rollback và cap config migration đã qua local và Windows CI18/19. Dữ liệu quest cuối chỉ đổi một knowledge payload; local xác minh delta/brain và giữ bằng chứng binary/UI/installer không đổi, Windows CI18/19 chạy lại toàn bộ từ nguồn sạch. Native safety tests không thay việc chơi client hay soak dài. Các ca bless/Subclass người báo chưa tái hiện vẫn theo dõi kỹ thuật, không đưa thành thành quả đã sửa trong log.

## Phạm vi

Server/Interlude đang chia sẻ; không thay bằng standalone launcher hoặc Classic client khác. Recorder giữ tắt, không thu/gửi dữ liệu người chơi tự động. Không reset save/quest hoặc tự mở database LAN. Chưa chạy bốn câu SQL vị trí raid từ .15; log1.2 không nhận các thay đổi đó là đã áp vào DB cũ.

Chỉ sau khi artifact/QA/CI qua mới cập nhật metadata release. Cài main/demo cần xác minh dịch vụ đóng đúng cách, backup/đọc lại archive và so save hash trước/sau. Giữ mọi ZIP/checksum cũ.

## Phát hành và cài đặt đã xác minh

[Release1.2 build19](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.2-build-19), [Actions](https://github.com/ronvotri/l2-tgds/actions/runs/48612807552). SHA256 `5627d6a45ba7e2f45ff405e663db7cfeecd9705b238da7f54f88c0b94186311e`, 15434291 byte. Main861 protected hashes,441 tệp save và demo437 tệp save giữ nguyên; RecorderFalse ở cả hai. Snapshot trước gộp1.1 và backup delta quest-data được giữ. Bản ứng viên chưa công bố được lưu lịch sử riêng; không thay ZIP công khai cũ.
