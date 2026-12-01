# Living Worlds v0.5.7 và Content Forge v1.0.0-alpha — nghiên cứu 01/12/2026

**[UPSTREAM / NOT RUN]** Hai thông báo do chủ dự án cung cấp ngày 01/12/2026: Sateriok Content Forge v1.0.0-alpha và Teras Living Worlds v0.5.7. Đây là nội dung công bố, chưa kiểm tra gói server/client/app tương ứng. Không suy diễn ngày publish chính xác từ giờ chat.

**Mốc phát hành đã kiểm tra trên repo:** [releases/latest.json](../releases/latest.json) là **1.0.5 / Living Worlds v0.5.6**, revision installer-crlf-20261130, build-5 (30/11/2026). Giữ bản full 1.0 bất biến và tất cả patch đã phát hành. Không thay metadata, checksum, source lock hoặc artifact khi chỉ nghiên cứu.

## A. Living Worlds v0.5.7

### A1. Living bots

- Khi module **Beast Collar Taming** bật, bot lại có thể đánh quái và lên cấp. Trước đó module làm mọi quái bị nhận diện là đặc biệt đối với bot, khiến chúng không săn và kẹt cấp 1. Đây là ưu tiên P1 rất cao vì bản Việt hóa có module taming v1.0.0, xem [module manifest](../build/fixtures/Du-lieu/game/modules/taming/module.json). Không khẳng định mọi người dùng 1.0.5 đã gặp lỗi; chưa tái hiện trên bản cài.
- Bot hồi đầy HP/MP trong thành trước khi đi săn, không xuất phát nửa thanh rồi ngồi hồi ngay.
- Tích lũy skill mới và học trong một chuyến gặp trainer, giảm đi về thành ở mỗi cấp skill.
- Living bot được người chơi kết bạn giữ đúng danh tính và loại Living sau restart, không biến thành phantom thường mất đời sống, mục tiêu và quà. Phải kiểm tra state/memory thực; không suy ra có cơ chế phục hồi mọi bot đã lỗi từ trước.

### A2. Quest

- Tăng quest item drop rate không còn nhân số vật phẩm NPC trao trong quest. Các quest đòi đúng số lượng như **Trial of the Guildsman** có thể hoàn thành theo thông báo.
- Vật phẩm quest rơi từ quái vẫn chịu hệ số quest drop. Không suy ra tên khóa INI hoặc số lượng cụ thể khi chưa đọc data thật.

### A3. Classic protocol 110

- Friend list cập nhật, trạng thái online/offline và friend chat hoạt động.
- Tạo/sửa/xóa macro được lưu.
- Previous/Next trên trang Raid Boss Community Board hiện và hoạt động.
- Chọn spiritshots trong auto-shot popup; chuyển thường/blessed chỉ giữ loại vừa chọn.
- Cubic hiển thị, hiệu ứng lên cấp và Dye menus.
- Tháo trang bị không còn disconnect.
- Clan leader đổi rank và invite lại sau refresh clan list.
- GM **Alt+G**: xem stats, Clan, skills, quests, inventory và warehouse của player. Có **tệp interface client cập nhật** để sửa tiêu đề tab. Chưa biết tên file/hash, chưa nhận tệp. Không đồng nhất với map fix P110 của 0.5.6; không tự chép vào Interlude.

### A4. Kế hoạch nâng patch [PLAN / NOT RUN]

1. Đọc AGENTS.md và CLOUD-BUILD.md. Xác minh feed, gói 0.5.7 thật, hash, native diff, thay đổi config và client interface. Changelog này không cung cấp danh sách payload hoặc khẳng định không đổi config; không tự suy diễn.
2. Dựng core mới, port các hook Việt hóa, giữ taming/AI/wiki/xưng hô, GM, Raid Curse, loot, menu World/Thời lượng buff và 120 phút mặc định. Rà tương tác taming với logic phân loại quái; không tắt taming hoặc thay core cũ để che lỗi. Kiểm tra native guards/fixture và recipe, cả các biến thể core hash từ 1.0.5 build-4/build-5.
3. Regression: world mới ở lv1 có taming ON/OFF, săn quái, tiến trình EXP, không đánh nhầm pet/raid/đối tượng đặc biệt; thao tác thu phục, vòng cổ, trang bị/skills thú, DB tamed_pet*, sau restart.
4. Regression: bot HP/MP khi rời thành; học skill theo nhóm đúng cấp/SP/giá; friend Living trước/sau restart giữ ID, state, goals, gifts. Không tự reset population.
5. Quest multiplier x1 và >1: đối chiếu NPC cấp đúng số lượng, quái rơi theo hệ số; Trial of the Guildsman từ đầu đến cuối, kiểm tra inventory/quest log.
6. Classic QA: toàn bộ friend/macro/CB navigation/shots/cubic/level/dye/unequip/clan refresh; Alt+G cho GM đúng quyền, interface captions nếu có client file. Interlude regression; client P110 riêng tùy chọn, không ép tải.
7. Cumulative installer từ 1.0 và mọi mốc đã hỗ trợ, giữ các bản hash cũ, cài lặp, config merge, rollback, bảo toàn DB/save/AI/pet. Giữ CRLF/ASCII/no BOM BAT và 8 ca thực cmd.exe của 1.0.5 build-5.
8. CI build/validate/native smoke; test thêm hành vi gameplay ở staging. Chỉ chọn số share mới và publish sau xác nhận của chủ dự án và QA; không dùng lại hash artifact cũ.

## B. Content Forge v1.0.0-alpha (Sateriok)

**Công cụ desktop dành cho Living Worlds Interlude**, không phải phiên bản core hoặc module game mới. Tác giả công bố:

| Phạm vi | Mô tả |
|---|---|
| Monsters/elites/bosses | Chọn ngoại hình, điền trước chỉ số từ server, drops, skills, boss mechanics |
| Items | Weapons, armor, jewels, sets, loot boxes, custom enchant scrolls |
| Skills/recipes | Skills, spellbooks, crafting recipes |
| Quests | Nhiều bước hunt/collect/elite/talk/bring, chains, class/race requirements, quest-log entries |
| NPCs | Hội thoại theo trang, shops/exchanges/teleports, conditional buttons |
| Shops/exchanges/teleports | Stock limits, fees, level ranges |
| Pets/servitors/dyes | Thiết kế tùy chỉnh |
| Zones | Vẽ peace/PvP/damage/level-gated hunting zones trên world map |
| Editors | Sửa items/NPCs/shops/spawns hiện có bằng Game Data Editor và World Map Editor |
| Reusable blocks | Drop lists, skill kits, monster families, stat profiles, reward tables |
| Packs | Gom nội dung cả khu vực, add/import ZIP với fresh IDs |

Tác giả nói nút Add to my server xử lý server/client, không ghi đè stock data, có undo và import IDs mới. Đây là **tuyên bố alpha cần kiểm thử**, không bảo đảm tương thích với bản Việt hóa và các custom mods hiện có.

**Giới hạn theo thông báo:** Shops, teleport lists, enchant scrolls, pets, dyes, zones cần **core mới chưa merge** tại thời điểm công bố. Không mặc định core v0.5.7 đã có hỗ trợ. Kiểm tra chính xác khả năng của từng loại nội dung và thông báo compatibility trong app. Phần còn lại được tác giả nói hoạt động trên server tại thời điểm thông báo, chưa QA độc lập.

Nguồn tải do người dùng cung cấp: https://mega.nz/file/QZUgyLTR#AQhEHG9rR_VTOYVMgdADi2UQ8jOrcBDumXTTFrpkB70 . App chưa ký số theo thông báo, chưa có file/hash hoặc kiểm tra mã. Không coi hướng dẫn vượt SmartScreen là bằng chứng an toàn; kiểm tra nguồn, quét file, dùng môi trường cô lập và bản sao server/client trước. Không chạy app trên máy/world chính, không đưa binary vào Git.

### B1. Ý tưởng riêng cho bản Việt hóa [PLAN]

- Content Pack tùy chọn thay vì sửa bản retail mặc định: chuỗi quest tiếng Việt, NPC kể chuyện, boss nhiều giai đoạn, thưởng/crafting, khu vực săn riêng.
- Không dùng ID trùng module taming. Manifest hiện dự trữ item 9300–9399, skill 19300–19399, NPC 700000–799999; đây không phải toàn bộ ID đã dùng của game. Rà cả stock/custom/quest/recipe IDs và cơ chế import mới trước khi triển khai.
- Đầu tiên thử một monster + một quest nhỏ trên bản sao Interlude; xuất/import ZIP, diff mọi file server/client và DB, kiểm tra rollback/undo và import lặp. Kiểm tra bot có thể săn quái tùy chỉnh, nhận biết bãi săn và drops/crafting/market; không khẳng định Forge tự tích hợp vào AI population.
- Xem xét file client, Việt hóa font/tên/tooltip, giao diện quest log và compatibility với Classic riêng; không chép .dat Interlude sang P110.
- Tách content pack khỏi cumulative core patch. Chưa chọn phát hành bất kỳ pack nào. Không ghi đè stock, không đưa dữ liệu game bản quyền hoặc save/private data vào repo.
- Chỉ ghi [OBSERVED] khi có file thật/hash, log/ảnh và bản test có thể tái hiện.

## Trạng thái

Đã nhận changelog; **chưa cài v0.5.7, chưa xuất patch mới, chưa tải/chạy Content Forge, chưa kiểm tra client interface fix**. [Mốc phát hành](../releases/latest.json) · [Quy trình build](CLOUD-BUILD.md) · [QA](QA-AND-BACKLOG.md).
