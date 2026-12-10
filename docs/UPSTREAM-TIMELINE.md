# Niên biểu cập nhật Living Worlds (tổng hợp đến 2026-11-18)

## Living Worlds v0.5.16–v0.5.18 — thông báo nhận 10/12/2026 [UPSTREAM]
v0.5.16: Cleric Heal/Battle Heal, whispers khi EnableFakePlayers off, stall figures, 38 quest repeatable multiplier, tutorial, monster info và Classic fixes. v0.5.17: bot gear/budget/newbie quest/class master (OFF), combat hit/debuff/shield/mastery, raid attack freely adds, spawn/shop/text, module APIs/Classic. v0.5.18 hotfix: weapon theo class và Soulshot power chỉ skill retail, Whirlwind/monster/raid skills như trước .17. [Chi tiết](RESEARCH-LW-0.5.16-0.5.18.md) · [Issue #22](https://github.com/ronvotri/l2-tgds/issues/22). Bản Việt hóa đã phát hành 1.1/v0.5.15 build15; chưa tích hợp, chưa xác minh ZIP mới.


## 1.0.9 / v0.5.13 — 05/12/2026

[Patch tích lũy](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.9-build-12) · [QA và giới hạn](docs/RELEASE-SHARE-1.0.9.md). GitHub Actions build12 đã build/publish thành công từ `b145e68d64b6bcb11dd9a13a086e9e4458631c4f`; digest/size asset khớp ZIP local, không tải lại ZIP để kiểm tra. 340 payload, SHA256 `34c28d232a6c472f1d5f58c8c3b7c07ffc0805b62f38244ef66fa16c7fed212b`. Một full1.0 + một patch mới nhất; giữ save, Việt hóa, AI gemma3:12b, cấu hình riêng và buff120 phút. Upstream công bố69 sửa trên68 quest; không khẳng định đã tự chơi hết. Native31 Saga/527 ca, shot15 tổ hợp/150 vòng, Subclass8 ca; chưa tái hiện lỗi auto BSS hoặc lỗi Subclass của người báo. Không bỏ điều kiện solo/quest, không phát item. AI sửa lệch cổng Ollama, tự bật binary đã cài khi phù hợp và đồng bộ address helper cũ của main.18 ca endpoint/startup và6 kênh Flask với model giả. Main556 protected hashes và demo505 khớp;437 save files mỗi bản giữ nguyên trong lượt cập nhật offline, demo giữ437 qua delta AI cuối. Main hiện chạy lại nên không so hash DB đang hoạt động với mốc offline. Classic client mới chưa cung cấp; gameplay đầy đủ/AI chat bằng model trong game/soak chưa kiểm thử.

## Thông báo nhận 04/12/2026 — chưa xác định phiên bản [UPSTREAM]
Classic: Party Matching không DC khi request bị từ chối; World Info/maps/town/dungeon, radar/shop files, font/Alt+G, party role/siege icons, bốn item models, tắt Emerge/VIP. Module API: hit/heal outcome, ignored test character, Living PvP draft, per-member Phantom buffs/skip songs/dances/opt-in cast không tốn MP/item; Give Item enchant. Có link RAR client chưa xác minh; không tự gán v0.5.13. [Chi tiết](RESEARCH-CLASSIC-MAPS-MODULE-COMBAT-20261204.md). Mốc bản Việt hóa phát hành vẫn 1.0.8.1 / v0.5.12 build11; chưa tích hợp thông báo mới.


## Living Worlds v0.5.12 — changelog nhận 03/12/2026 [UPSTREAM]
Classic: radar/minimap, shop windows, model/texture, nút ẩn/interface/siege emblem, Feather revive tại chỗ đúng điều kiện và siege camp; cần updated client files riêng (chưa nhận). Modules: chỉnh ngưỡng bắt đầu/dừng HP và Recharge MP từng party member, tùy chọn raid, ưu tiên cứu người sắp chết; hành vi không đổi nếu module không sử dụng. Config editor: dropdown/form theo dark mode. [Chi tiết và QA](RESEARCH-LW-0.5.12.md). Bản Việt hóa hiện phát hành **1.0.7 / v0.5.11 build-9** theo metadata 02/12; chưa tích hợp 0.5.12.


## Living Worlds v0.5.7 — changelog nhận 01/12/2026 [UPSTREAM]
Taming bật không còn làm Living bot kẹt lv1; hồi HP/MP đầy trước hunt, batch học skill, friend giữ Living identity sau restart. Quest multiplier chỉ nhân monster quest drops, không nhân NPC quest grants. Classic friend chat/status, macros, Raid Board pagination, spiritshot popup, cubic/level/dye, unequip, clan refresh, GM Alt+G và interface captions fix riêng. Content Forge v1.0.0-alpha là desktop tool riêng cho Interlude, có giới hạn core. [Chi tiết/QA](RESEARCH-LW-0.5.7-CONTENT-FORGE.md). Mốc 1.0.5 / v0.5.6 build-5 đã phát hành 30/11 theo metadata; v0.5.7 chưa tích hợp.


## Living Worlds v0.5.0–v0.5.2 — changelog nhận 2026-11-28 [UPSTREAM]
- **v0.5.0:** Classic protocol 110, port login 12306, cùng account/character với Interlude; client riêng chưa ổn định. Market sống, offline stalls, 5 buy orders/48h, bot trade shop người chơi; raid giảm 25% mặc định, raid simulation, quest lv36, gear/support, KoboldCPP, monitor economy. Cập nhật cả GameServer.jar/LoginServer.jar và 6 config; backup path nguồn ghi before-v0.4.11. Khuyên reset population nhưng không bắt buộc.
- **v0.5.1:** Classic sửa DC khi login character có Clan, member list/skills/status/privileges và invitations (name/target/Academy).
- **v0.5.2:** Classic sửa DC khi auto spiritshots/blessed spiritshots và status bar của soul/spirit/pet/summon shots.
- Nguồn: thông báo do người dùng gửi; chưa xác minh ZIP/EXE/client chính thức, ngày release riêng hoặc gameplay. [Nghiên cứu và QA](RELEASE-LIVING-WORLDS-0.5.0-0.5.2.md). **Mốc Việt hóa 1.0.33 / v0.4.10**, chưa tích hợp 0.5.x.


> **[UPSTREAM]** Các mục dưới đây dựa trên changelog/thông báo cộng đồng được người dùng chép vào cuộc trò chuyện. Các mục lịch sử không mặc nhiên là bản đã cài. Riêng v0.4.6 đã có [smoke test Việt hóa 1.0.1](RELEASE-SHARE-1.0.1.md). Không tự lấp các phiên bản thiếu bằng suy đoán. Mốc thời gian là ngày bài đăng khi có trong nội dung; một số mốc không có ngày chính xác.

## Dòng thời gian

| Bản | Thay đổi quan trọng | Ghi chú bảo trì |
|---|---|---|
| v0.2.2 (09/10) | Dừng server lưu EXP, vị trí, phantoms, raid, Olympiad, clans; điều chỉnh PopulationSize, HandoffMaxHotBots, PhantomMaxCount | Yêu cầu cập nhật server + launcher |
| v0.2.3 (09/10) | Bot đi cầu, Gatekeeper thay vì bơi sai tuyến; party PvP giữ mục tiêu | Launcher v1.7 cho sửa rollback |
| v0.2.4 (09/10) | Living Population bật mặc định; tăng số bot dễ hơn, giới hạn phantom từ 200 lên 5000; mua shots, thuốc, gear thông minh | Thay living-population module.ini và FakePlayers.ini |
| v0.2.5 (11/10) | Sửa bot đứng yên lúc người chơi chết, nhặt đồ lặp, sweep, spawn chồng vị trí, cập nhật trang bị | Sửa lỗi ổn định |
| v0.2.6 (11/10) | Town fake bot không đánh nhau; Field Phantoms tắt mặc định; sửa Dimensional Rift | FakePlayers.ini có thể bị ghi đè |
| v0.2.7 (11/10) | Loot bot đi vào chợ thành; bot nhận tiền khi bán; mua gear theo nghề, ưu tiên SP/skill | module.ini có setting hàng tồn |
| v0.2.8 (15/10) | Sateya chế tạo shot và gear theo đơn; bot party tự săn raid; thử nghiệm Bot Siege (tắt mặc định) | Bản phát hành chuyển khỏi GitHub sang máy chủ riêng của tác giả |
| v0.2.9 (16/10) | Sửa teleport, shots, loot, kéo đàn quái, party, clan crest; modules được lưu trữ lại | 11 lỗi được công bố |
| v0.3.0 (16/10) | Chiến đấu thông minh, summoner/healer/spoiler; khu Elven Ruins; All bots live tùy chọn; launcher mini + Wipe Server | All bots live tắt mặc định và tốn tài nguyên; patch có thể ghi đè nhiều file |
| v0.3.1 (~21/10) | Warehouse, kinh tế bot thật, tự party, artisan craft, Work Orders; cải thiện monster, boss, quests; reset population | Khuyến nghị reset Living Population bằng Config Editor |
| v0.3.2 (đã được chia sẻ) | Bot trong thành đi lại tự nhiên; sửa freeze sau ~1 giờ, quái giật/mất kết nối teleport; recovery scroll, loot, shop Sateya | Có thể trả GridsAlwaysOn về False nếu từng dùng workaround |
| v0.3.3 (hotfix) | Đường đi qua phố ở 16 thành, vào shop bằng cửa chính, không đứng sai phía quầy | Chỉnh AI di chuyển |
| Bản vá chưa xác định số | Thêm Collect logs ZIP phiên hiện tại + trước, cả hai server; loại vũ khí chỉ dành cho quái/guard khỏi bot | Chưa xác nhận version cụ thể |
| v0.3.7-patch | Sửa phantom Olympiad xuất hiện sai tại Rune; spoiler Sweep; bot giữ luật tải trọng; giới hạn log từ 20×100MB thành 5×20MB | Cleanup log không xóa world data |
| v0.3.8 | Living Clans, gia nhập clan bot, clan warehouse/quest/siege; bot làm quest class, Saga, pet, fishing; **Cold Sim 4.0** đánh quái thật ngoài tầm nhìn | ColdModel=2 về mô hình cũ; mốc mở rộng tính năng xã hội |
| v0.3.9-patch | Bot whisper hỏi trước khi mời party, chênh cấp tối đa 10; archer mua tên; cubics cập nhật ngay; chuyển nghề trước class master | Sao lưu file tùy chỉnh |
| v0.4.1 (đã được chia sẻ) | Fighter biết đánh thường thay spam skill yếu; playstyles có fallback kiểm soát; support buddy chữa trị cả party, pet; giá bot store công bằng; lưu bot trước khi đóng DB; sửa Olympiad reward | Thay FakePlayers.ini và living-population module.ini; >1 bản sau thì dùng Full |
| v0.4.2 (đã được chia sẻ) | **500 bot mặc định**, shout từ sự kiện thật, bot nhớ 10 player, tiểu sử/câu thoại (~1700 mảnh), clan war/alliance/grudge, fixes .alt Summoner, Ollama model giữ đã nạp | Thay FakePlayers.ini/module.ini; Shout Living Bot thay town fakes; Trade Chat town fake tắt mặc định |
| **v0.4.3 hotfix** (chia sẻ 07/11) | Bot nhận lời Party **thực sự gửi invite/đến chỗ player**, slow Healer cast hoàn tất, quest class/pet không kẹt vô hạn, save độc lập khi `LivingPopulation.json` bị khóa, reset clan/castle sạch, invite đúng clan sub-unit | Thay `FakePlayers.ini` và living-population `module.ini`; **Town FakePlayerTradeChat mặc định bật lại**; `QuestStallMinutes` mặc định 180 phút |

Đọc [v0.4.5](RELEASE-LIVING-WORLDS-0.4.5.md) về Castle/Clan Hall/Olympiad/Manor và thay đổi cấu hình shop trước khi đọc [v0.4.4](RELEASE-LIVING-WORLDS-0.4.4.md) cho Seven Signs, Grand Boss mặc định bật, hiệu năng và QA.

Đọc riêng [hotfix v0.4.3](RELEASE-LIVING-WORLDS-0.4.3.md) để biết các từ khóa Party, `QuestStallMinutes`, quy trình reset Living Clan và cảnh báo backup.

| **v0.4.4** (chia sẻ 12/11) | Thêm ~50 grounds, sub-area, crowd learning, Seven Signs/Festival/Mammon, Strider/Wyvern/Baby Pets, private/manufacture stores, Party Matching hot bots, bot Grand Boss, chỉ gear hợp lệ, sửa memory/lag Cold Sim | **Thay Feature.ini và living-population module.ini**; BotGrandBosses=True mặc định, BotFestivalCountsForScore=False, TestGearAll off; [chi tiết](RELEASE-LIVING-WORLDS-0.4.4.md) |

| **v0.4.5** (chia sẻ 12/11) | Living Clans quản lý castle tax/manor/mercenaries, đấu giá/đánh Clan Hall sieges, Clan Skills/Academy, bot Noblesse thi Olympiad Cold/Hot, Hero; Dyes/Augment/Fishing, pathfinding và raid fixes | Patch thay **living-population module.ini, General.ini, Rates.ini**; **CustomBuyListLoad=False** mặc định; [chi tiết](RELEASE-LIVING-WORLDS-0.4.5.md) |

## Living Worlds v0.4.6 — 2026-11-14
[UPSTREAM] Thêm tối đa 4 đội phụ raid, đội hình quanh boss/né AOE, recipe chasers, restock và sửa rò bộ nhớ. [Nguồn](https://updates.l2livingworlds.space/releases.json).
[OBSERVED] Đã gộp thành bản Việt hóa 1.0.1 và kiểm tra khởi động; chưa đánh raid/soak nhiều giờ. [Chi tiết](RELEASE-SHARE-1.0.1.md). Không nhầm với Interlude+ v0.4.6 alpha.

## Living Worlds v0.4.7-patch — thông báo 2026-11-15

[UPSTREAM] Bot Party theo player vào Elven Ruins và trả phí Gatekeeper; sửa bot/quái đứng trên vùng đất/đáy biển phía trên Elven Fortress và Elven Ruins, tránh đuổi quái khác tầng. Bot newbie rời khu khi quái quá yếu: Human Talking Island & Dark Elf **lv9**, Orc & Dwarf **lv10**, Elf **lv11**; từ lv5 bãi đông chuyển sang fields. Party Living Bot giới hạn **3 (<20), 5 (20+), 7 (40+), 9 (52+)**; loại thành viên cấp cao nhất nếu nhóm quá đông. Patch thay **living-population module.ini, General.ini, Rates.ini, Feature.ini, test-gear module.ini**; nếu cũ hơn v0.4.4 dùng **Full**. Chưa có [OBSERVED] gameplay; [chi tiết](RELEASE-LIVING-WORLDS-0.4.7-PATCH.md).

## Living Worlds v0.4.9 — Combat & Rules (trích ngày 2026-11-17)

**[UPSTREAM v0.4.9 — người dùng xác nhận phiên bản]** Đã nhận hai mục “Combat and rules (closer to retail Interlude)” và “Base game fixes”: Magic Crit ×4/PvP, Interlude EXP/Party bonus/Raid drop rules, `DropGroupIndependentRolls` on, Clan C5, Seal of Strife chỉ trong Validation, 60+ Mobius fixes, hai công tắc mới `CraftingInCombat` và `DisableCp` (off). **Phiên bản được người dùng xác nhận là v0.4.9**, nhưng chưa kiểm tra gói patch/link release đầy đủ; **không khẳng định đã có trong bản Việt hóa 1.0.2**. [Tài liệu/QA](RELEASE-LIVING-WORLDS-0.4.9-COMBAT-RULES.md).

## Living Worlds v0.4.10 — trích thông báo 2026-11-18 [UPSTREAM]

- **Community Board**: các dịch vụ Buffer, Merchant, Gatekeeper, Delevel, Premium tắt thì ẩn nút; thêm hide list cho button name, gồm module tabs, trong Control Panel → Community Board.
- **Clans**: `Player.ini` có `DaysBeforeAcceptNewMemberWhenDismissed` (0 tắt chờ; default giữ luật cũ, chưa rõ số ngày).
- **Launcher**: Modules panel chia own modules và core modules; cần `LivingWorld.exe` mới từ release page.
- **Patch**: giữ setting đã chỉnh và backup config ở `config-backup\\before-v0.4.10\\`; cập nhật `FakePlayers.ini`, `PhantomOlympiad.ini`, `CommunityBoard.ini`, `Player.ini`, `living-population/clans.ini`. Setting `FakePlayerBaseNpcId`/Olympiad roster size chưa từng sửa nhận default mới. Máy quá cũ dùng Full.
- **Đây chỉ là trích 4 mục**, chưa phải toàn bộ changelog; **chưa tích hợp** vào patch Việt hóa 1.0.2 (LW v0.4.7). [Phân tích/QA](RELEASE-LIVING-WORLDS-0.4.10-PARTIAL.md).

## Cụ thể đáng lưu ý

### Bot xã hội v0.4.2
- Shout về raid thành công, chuyển nghề, đạt cấp 52/61, tuyển clan/party; tối đa một event shout mỗi 30 giây **khi người thật online**; vẫn có câu thoại soạn sẵn nếu tắt AI Brain.
- Hỏi shout bằng mẫu tiếng Anh có thể nhận trả lời dựa trên trạng thái thật của clan, raid, siege, bãi săn, người ở Giran.
- Mỗi living bot nhớ tới **10 người chơi**: gặp, party, bị giết/tấn công/hồi sinh, whisper; quan hệ có thể trở nên thân thiện hoặc thù địch. Duel, Olympiad và PvP công bằng không bị tính thành thù.
- Clan có thể ghi thù, khai chiến, hòa giải, liên minh và tham gia siege; **chưa chứng minh toàn bộ các hành vi luôn diễn ra hiệu quả trong mọi save**.
- **FakePlayerTradeChat** cho town bots mặc định off **trong v0.4.2**, nhưng được **bật True mặc định trong v0.4.3**.

### Party v0.4.1
- Auto Attack 0.25–10 giây sau skill là **tùy chọn cho người chỉnh Playstyle**, chưa áp dụng vào playstyle mặc định.
- Support Buddy hồi máu, giải trạng thái, bơm MP, buff và hồi sinh pet/servitor tùy ưu tiên; không hồi máu trùng mục tiêu với healer.
- Cửa hàng mua bán recipe/material/blessed scroll giá cao hơn khoảng ×2.5; giá thu mua vũ khí/giáp theo khoảng 0.6–0.95 giá shop.
- Đóng server chờ living bot lưu xong rồi mới đóng database.

### Các bản chưa được xác nhận
- Không có đủ changelog cho **v0.3.4–v0.3.6, v0.4.0** trong tài liệu thu thập; không tự suy ra.
- **Interlude+ v0.4.6 alpha** là số phiên bản **module khác**, không đưa vào dòng phiên bản Living Worlds.

## Khi nhận changelog mới
1. Thêm đúng số phiên bản, ngày đăng và nguồn trong [SOURCES](SOURCES-AND-CONTRIBUTING.md).
2. Đánh dấu [UPSTREAM]; chỉ nâng thành [OBSERVED] khi có bước test + log.
3. Cập nhật [FEATURE-MAP](FEATURE-MAP.md), [QA](QA-AND-BACKLOG.md) và các cảnh báo file bị ghi đè.
4. Không suy luận version đang cài trên máy chỉ từ version được nhắc ở Discord.

### Triển khai Việt hóa 1.0.2 — 2026-11-15 [OBSERVED]
Đã tải/đối chiếu ZIP v0.4.7, dựng core Việt hóa, cài bản chính/demo và kiểm tra module/AI/installer. Gameplay dungeon vẫn NOT RUN. [Báo cáo](RELEASE-SHARE-1.0.2.md).

## Việt hóa 1.0.3 / Living Worlds v0.4.9 — 2026-11-17
[OBSERVED] Đã build/cài, smoke test server/AI/UI và ba đường installer từ 1.0–1.0.2. [Báo cáo](RELEASE-SHARE-1.0.3.md). Gameplay mới và soak vẫn NOT RUN.

