# QA & backlog triển khai

## 1.3 / v0.5.21 — 13/12/2026

[Patch tích lũy từ 1.0](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.3-build-21) · [Log đầy đủ](../releases/LOG-1.3.txt) · [Kiểm thử](RELEASE-SHARE-1.3.md) · [GitHub Actions](https://github.com/ronvotri/l2-tgds/actions/runs/49122063609).

Bản 1.3 gộp máy chủ v0.5.20 và v0.5.21. Bot nhận quà, mặc đồ theo yêu cầu và tham chiến theo bang. GM gõ `//vis` một lần để lưu lựa chọn hiện hình theo nhân vật. Bot thường không nhận quyền GM dùng chung. Cài thẳng patch 1.3 lên bản đầy đủ 1.0 hoặc bản đã cập nhật. Đã đối chiếu SHA-256 và kích thước ZIP với GitHub, sao lưu và kiểm tra dữ liệu bản chính cùng bản demo.

## 1.2 / v0.5.19 — 11/12/2026

[Patch tích lũy](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.2-build-19) · [Log đầy đủ](../releases/LOG-1.2.txt) · [QA và phạm vi](RELEASE-SHARE-1.2.md). Build19/run48612807552 đã build/publish thành công từ `2c1f39d759f3b9f4000de02c29c7f03b3ca4a3fd`; asset GitHub khớp digest/size ZIP local, không tải lại ZIP. 644 payload, SHA256 `5627d6a45ba7e2f45ff405e663db7cfeecd9705b238da7f54f88c0b94186311e`. Gộp .16–.19, giữ các sửa1.1 và save/config/model/buff120; Recorder tắt mặc định. Rebase97 trang Việt, UI/module và165 native core entries; nhặt hộ giữ ModuleLoot deny, AI grounding dùng trang Việt thực giao. Native loot25, update26, recorder10, buff9, Saga31/527, shots150+50 cast, Subclass8/62/2, custom bot93, party death5 đều qua. Main861 protected hashes và441 tệp save, demo437 tệp save giữ nguyên qua backup/cài; nguồn riêng v0.5.19-vi. Cả hai vẫn đóng như trước lượt cài. Windows full compile/CMD/PS5.1/installer/cap95-vs-custom/rollback qua. Không coi đây là client gameplay/soak hoặc xác nhận ca bless/Subclass người báo đã hết. Một full1.0 + một patch1.2; các ZIP/hash cũ giữ nguyên.

## 1.1 / v0.5.15 — 06/12/2026

[Patch tích lũy](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.1-build-15) · [Chi tiết và giới hạn](RELEASE-SHARE-1.1.md). Windows Actions build15/run47595882439 đã build/publish thành công từ `7395a43ffdcbbf9a137a3e64e0d53c2613b4d551`; asset GitHub khớp ZIP local qua digest/size, không tải lại ZIP. 387 payload, SHA256 `39b8e39815b3ebe204035316e8a0ce62543f12187811c5ad7c12510783a5d32f`. Sửa custom bot `$cls`, bố cục form, bridge404 missing queue, giữ bot chết trong party online chờ hồi sinh; Việt hóa fallback. Native93 thiết kế/4 bộ học buff, party death5, Saga31/527, shot150 +50 cast, Subclass8 +62 lớp/2 HTML packet flows đều qua. Gemma3:12b thật trả PARTY/ASSIST tags trong bộ nhớ tạm; chưa kiểm tra client thật. Main601 protected hashes và441 tệp save giữ nguyên; demo437 tệp save giữ nguyên, đã sao lưu và cài1.1, cả hai vẫn đóng như trước lượt cài. Separate source v0.5.15-vi. Một full1.0 + một patch1.1; giữ AI/config/GM/buff120. Không khẳng định đã sửa báo cáo bless/Subclass, không reset world/quest hoặc tự chạy raid SQL. Classic client và launcher riêng chưa tích hợp.

## 1.0.9 / v0.5.13 — 05/12/2026

[Patch tích lũy](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.9-build-12) · [QA và giới hạn](docs/RELEASE-SHARE-1.0.9.md). GitHub Actions build12 đã build/publish thành công từ `b145e68d64b6bcb11dd9a13a086e9e4458631c4f`; digest/size asset khớp ZIP local, không tải lại ZIP để kiểm tra. 340 payload, SHA256 `34c28d232a6c472f1d5f58c8c3b7c07ffc0805b62f38244ef66fa16c7fed212b`. Một full1.0 + một patch mới nhất; giữ save, Việt hóa, AI gemma3:12b, cấu hình riêng và buff120 phút. Upstream công bố69 sửa trên68 quest; không khẳng định đã tự chơi hết. Native31 Saga/527 ca, shot15 tổ hợp/150 vòng, Subclass8 ca; chưa tái hiện lỗi auto BSS hoặc lỗi Subclass của người báo. Không bỏ điều kiện solo/quest, không phát item. AI sửa lệch cổng Ollama, tự bật binary đã cài khi phù hợp và đồng bộ address helper cũ của main.18 ca endpoint/startup và6 kênh Flask với model giả. Main556 protected hashes và demo505 khớp;437 save files mỗi bản giữ nguyên trong lượt cập nhật offline, demo giữ437 qua delta AI cuối. Main hiện chạy lại nên không so hash DB đang hoạt động với mốc offline. Classic client mới chưa cung cấp; gameplay đầy đủ/AI chat bằng model trong game/soak chưa kiểm thử.

## 04/12/2026 — Classic map/module API [VERSION UNKNOWN / NOT RUN]
[Issue #19](https://github.com/ronvotri/l2-tgds/issues/19) · [Chi tiết](RESEARCH-CLASSIC-MAPS-MODULE-COMBAT-20261204.md). Xác minh version và client RAR/server payload; Classic map/Party Matching/UI/assets; module combat events/PvP lifecycle, per-member buffs/cost override và SupportBand regression; Give Item enchant authorization/validation. Giữ Saga 31/403 tests, 120 phút, GM BOM, AI/save/cumulative full1.0, không reset hoặc áp P110 vào Interlude. Mốc hiện hành 1.0.8.1 / v0.5.12 build11; chưa build mới.


## 03/12/2026 — v0.5.12 [PLAN / NOT RUN]
[Issue #18](https://github.com/ronvotri/l2-tgds/issues/18) · [Chi tiết](RESEARCH-LW-0.5.12.md).
- [ ] Xác minh patch và updated Classic P110 files; tách client Interlude. Radar/minimap, shop/model/interface, Feather/siege camp và các lựa chọn hồi sinh cũ.
- [ ] Module API: giữ mặc định khi không sử dụng, HP/MP từng member, Recharge off, raid overrides, emergency triage; không suy diễn tên khóa hay API scope.
- [ ] Config editor dark/light Custom bots, dropdown/fields, menu buff 120 phút, save/bridge; không mất lớp dịch.
- [ ] Cumulative 1.0, hỗ trợ 1.0.7 build7/8/9, preserve GM PS5.1 BOM gate/BAT CRLF, AI/wiki/craft/taming/loot/Raid Curse/DB/save. Rebuild native core/guards, QA/rollback trước publish; không reset hoặc micro-patch.
Mốc phát hành 1.0.7 / v0.5.11 build-9; chưa chạy các test mới.


## 01/12/2026 — QA v0.5.7 và Forge alpha [PLAN / NOT RUN]
- [ ] Taming ON/OFF, bot lv1 progression; không mất tamed_pet data; town HP/MP, trainer batch, Living friend restart. Quest drop rate >1 không nhân NPC grant, Trial of the Guildsman.
- [ ] Classic friend/macro/CB pager/spiritshots/cubics/dye/unequip/clan refresh/GM Alt+G quyền và interface file riêng; Interlude regression.
- [ ] Core diff và cumulative upgrade/rollback từ 1.0 tới 1.0.5, giữ các core hashes, menu buff + 120 phút, AI/loot/taming/GM/Raid Curse, ASCII/CRLF BAT, không reset. [Issue #16](https://github.com/ronvotri/l2-tgds/issues/16).
- [ ] Forge alpha clone: compatibility từng loại nội dung, unsigned app safety, ID collision, server/client diff, import/undo, custom NPC/quest/monster và bot economy; tùy chọn pack riêng. [Issue #17](https://github.com/ronvotri/l2-tgds/issues/17).
[Chi tiết](RESEARCH-LW-0.5.7-CONTENT-FORGE.md). Mốc phát hành **1.0.5 / v0.5.6 build-5**; không coi các checklist lịch sử là trạng thái build mới.


## QA mới — v0.5.0–v0.5.2 [UPSTREAM / NOT RUN]
[Ma trận test đầy đủ 050-P0/P1/P2](RELEASE-LIVING-WORLDS-0.5.0-0.5.2.md#9-qa-đề-xuất--not-run) · [Issue #14](https://github.com/ronvotri/l2-tgds/issues/14).
- [ ] P0: Full/hotfix chain, Classic 110 chính thức, cả hai JAR, 6 config merge, đường backup thực; tái áp locale, nhặt hộ, Raid Curse, GM tools, AI và launcher.
- [ ] P0: Native loot 23 case + chợ mới, OFF/ON, hunter/crafter, rare raid loot, player shop, no duplication; bảo vệ bot-only economy.
- [ ] P0: Backup world/DB/client/AI, upgrade giữ bot, clone test reset/Clan/castle/raid/market; cumulative 1.0 → latest và 1.0.33 → latest, rerun/rollback/drift/downgrade. Không reset mặc định.
- [ ] P1: Interlude regression; Classic login 12306, Clan hotfix 0.5.1 và shot/DC hotfix 0.5.2, chuyển client cùng character, font/UI.
- [ ] P1: Market filters/radar, tối đa 5 đơn/48h, collection, shop online/offline, giá, shot vendors, AA refill, TownCrowd, Economy health, tithe.
- [ ] P1: Raid default 75%/100 retail, simulation, focus boss, Raid Curse, quest lv36, gear/MP/hunting, clan-party/support/song commands, duel, Olympiad/siege/karma/dungeon, soak.
- [ ] P2: KoboldCPP tùy chọn so Ollama, tiếng Việt, wiki, xưng hô, latency/VRAM. Không đổi backend mặc định.
Mốc verified release vẫn **1.0.33 / v0.4.10** theo metadata; các test này chưa chạy.


## Latest verified release — 1.0.33 / Living Worlds v0.4.10
[OBSERVED 2026-11-21] Main/demo installed, startup 6 modules clean, 928 scripts compile, native loot 23 cases, HTML fallback and config UI pass; cumulative installer 1.0–1.0.32 plus rollback tested. Preserve immutable baseline and previous patches. See [RELEASE-SHARE-1.0.33.md](RELEASE-SHARE-1.0.33.md). Live gameplay/soak not run; AI wiki not exhaustive.


## Mới nhất — 1.0.3
[OBSERVED 2026-11-18] Thêm công tắc nhặt hộ cho cả Phantom/Living; mặc định tắt. Native inventory 23 ca và UI bật/lưu đã qua, chưa chơi thử client. Installer 1.0–1.0.3/rollback đã qua. [Báo cáo](RELEASE-SHARE-1.0.3.md). Giữ bản đầy đủ 1.0 và mọi patch cũ.


Quy ước: **P0** = bảo vệ dữ liệu / blocker, **P1** = bắt buộc trước khi đưa vào sử dụng nhiều máy, **P2** = tính năng mở rộng. Dấu checkbox là **chưa test trong repo**, không phải lỗi đã được xác minh.

## Kiểm chứng mới nhất — 1.0.3 / v0.4.9
Đã build/cài, 928 scripts, khởi động server/AI, 6 trang quản lý có icon; test installer từ 1.0–1.0.2, config three-way/guarded teleporter removal/rollback, giữ inventory và 437 tệp save qua cài. [Báo cáo](RELEASE-SHARE-1.0.3.md). Chưa test combat/PK/loot trực tiếp hoặc soak.

## Kiểm chứng trước — 1.0.2 / Living Worlds v0.4.7
[OBSERVED 2026-11-15] Đã test nâng từ bộ tệp thật 1.0 và từ 1.0.1 cho cùng payload; giữ save/config/giới tính, cài lặp, chống downgrade/code drift và rollback. Bản gốc/demo khởi động đủ 6 module và AI, inventory không đổi; 437 tệp dữ liệu demo không đổi bởi bước cài. [Báo cáo](RELEASE-SHARE-1.0.2.md). Chưa chơi thử dungeon.

## Kiểm chứng trước — 1.0.1 / Living Worlds v0.4.6
[OBSERVED, 2026-11-14] Đã biên dịch 927 scripts, khởi động hai bản đủ 6 module và AI demo, kiểm tra config, hash Việt hóa, giữ inventory/save khi cài, cài lặp và rollback. [Báo cáo chi tiết](RELEASE-SHARE-1.0.1.md).
- [ ] Đánh raid thực tế với 4 đội phụ, kiểm tra vị trí/né AOE và loot.
- [ ] Soak memory/GC nhiều giờ để kiểm chứng fix upstream.
- [ ] Với patch tiếp theo: test cùng gói từ 1.0 sạch và 1.0.1 đang dùng; không yêu cầu chuỗi patch trung gian.
Các mục TODO cũ bên dưới chưa được coi là hoàn tất chỉ vì smoke test khởi động thành công.

## Bản v0.4.7-patch — đã triển khai 1.0.2, còn gameplay QA
- [x] **P0-07** [OBSERVED 1.0.2] Đã đối chiếu ZIP, backup, merge và giữ giá trị config.  Backup và merge 5 file patch thay (`living-population/module.ini`, `General.ini`, `Rates.ini`, `Feature.ini`, `test-gear/module.ini`); tránh mất rates, CustomBuyListLoad, Grand Boss policy và config riêng.
- [x] **P0-08** [OBSERVED 1.0.2] Đã test đủ hai đường nâng cấp và installer.  Khi xây patch Việt hóa **cộng dồn** mới: test trên **1.0 sạch** và **1.0.1**, cài lặp, rollback, checksums và save/inventory/AI modules; [báo cáo đã build/test](RELEASE-SHARE-1.0.2.md).
- [ ] **P1-34** Party Bot đi cùng người chơi vào Elven Ruins có trả tiền Gatekeeper, đến vị trí **phía trong**; không đứng ngoài/dưới biển.
- [ ] **P1-35** Bot Elven Fortress không săn ở mặt đất bên trên; monster dungeon ở đúng spawn; bot không chase tầng khác.
- [ ] **P1-36** Tại ngưỡng bot rời newbie: Human Talking Island/Dark Elf lv9, Orc/Dwarf lv10, Elf lv11; lv5+ khi bãi đông chuyển ra fields.
- [ ] **P1-37** Party Living Bot tối đa 3 (<20), 5 (20–39), 7 (40–51), 9 (52+), kick level cao nhất khi vượt; test có player và không có player.
- [ ] **P1-38** QA Việt hóa câu thoại Party/dungeon/Gatekeeper, không spawn/chase sai tầng, không giảm EXP/SP bất thường khi farm.

**Chi tiết [UPSTREAM] và kịch bản test:** [Living Worlds v0.4.7-patch](RELEASE-LIVING-WORLDS-0.4.7-PATCH.md).

## Ghi nhận 2026-11-17 — Living Worlds v0.4.9 Combat/Rules
- [x] **P0-NEW** [OBSERVED] Đã tải/diff/build/cài gói v0.4.9 thành 1.0.3; xem báo cáo.
- [ ] **P1-NEW** Magic Crit ×4 PvP/PvE, Interlude EXP/Party bonus/Raid drop & independent rolls, shield/polearm 0–360, WIT resurrect, Karma/death, Clan C5/Seal of Strife.
- [ ] **P1-NEW** Clan Hall auction/rent, Olympiad manager, Festival, 60+ Mobius bugfix, Dark Elf dialogues/tutorial, `Player.ini` defaults `CraftingInCombat=False`, `DisableCp=False`.
[Tài liệu và bài test chi tiết](RELEASE-LIVING-WORLDS-0.4.9-COMBAT-RULES.md) · [Issue #12](https://github.com/ronvotri/l2-tgds/issues/12). **Trạng thái: NOT RUN cho v0.4.9**.

## V0.4.10 — Config preservation & Community Board (UPSTREAM / NOT RUN)
- [ ] **P0-0410-1** Xác minh patch/Full và `LivingWorld.exe` v0.4.10 chính thức; checksum trước khi dùng.
- [ ] **P0-0410-2** Backup server, SQL/save, client Việt hóa, AI/runtime riêng (config-backup chỉ chứa config đã đổi, không thay thế bản sao world).
- [ ] **P0-0410-3** Với 5 file: `FakePlayers.ini`, `PhantomOlympiad.ini`, `CommunityBoard.ini`, `Player.ini`, `living-population/clans.ini`, test sao lưu trong `config-backup\\before-v0.4.10\\` và merge các giá trị riêng.
- [ ] **P0-0410-4** Test giá trị `FakePlayerBaseNpcId` và Olympiad roster size đã chỉnh/không chỉnh; chưa chỉnh nhận default mới.
- [ ] **P0-0410-5** Tích hợp patch cộng dồn tương lai phải test từ 1.0 sạch và từ 1.0.2, cài lặp, rollback; **không coi README update là build đã xong**.
- [ ] **P1-0410-1** Community Board: tự ẩn button của Buffer/Merchant/Gatekeeper/Delevel/Premium khi dịch vụ tắt; hide list các button name + module tabs; không lỗi Việt hóa.
- [ ] **P1-0410-2** `DaysBeforeAcceptNewMemberWhenDismissed`: 0 bỏ chờ, default giữ luật cũ; test sau dismiss và restart.
- [ ] **P1-0410-3** Launcher mới chia core/custom modules; giữ chức năng one-click và runtime.

[Changelog v0.4.10 trích](RELEASE-LIVING-WORLDS-0.4.10-PARTIAL.md) · [Issue #13](https://github.com/ronvotri/l2-tgds/issues/13).

## P0 — An toàn bản Việt hóa và tiến trình
- [ ] **P0-01** Kiểm kê bản server hiện cài, module, client protocol, tên và vị trí các file Việt hóa; lập checksum manifest.
- [ ] **P0-02** Backup có thể restore: server đầy đủ, DB, client Việt hóa, bản cấu hình tùy chỉnh, module, dữ liệu game không công khai.
- [ ] **P0-03** Dựng **staging** từ backup, cập nhật mục tiêu (v0.4.7-patch hoặc mới hơn khi có) không làm thay đổi production.
- [ ] **P0-04a** v0.4.5: patch ghi đè module.ini, `General.ini`, `Rates.ini`; **`CustomBuyListLoad=False` mặc định**, test custom buylist và tất cả file Việt hóa/custom NPC/shop; merge config thay vì ghi đè bản cũ.
- [ ] **P0-04** Diff `FakePlayers.ini` và `living-population/config/module.ini` khi relevant; **v0.4.4 patch thay `Feature.ini` + living-population `module.ini`**. Chuyển từng setting, không chép nguyên file cũ.
- [ ] **P0-05** Test NPC, quest, tên skill, item, system message, chat, Community Board, dấu Việt trước/sau update.
- [ ] **P0-06** Test Stop/restart/restore, kiểm tra level, vật phẩm, Clan, bot memory, raid timers, warehouse, Olympiad reward.

## P1 — Thế giới bắt đầu lại cùng bot
- [ ] **P1-01** So sánh **Wipe Server** và **Reset Living Population**, chụp log/kết quả, không xóa nhầm world chính.
- [ ] **P1-02** Kiểm tra level bắt đầu/đường phát triển của bot mới; thống kê ở 0/1/3/5/10/24 giờ.
- [ ] **P1-03** Test 100/200/500 bots, Cold Sim 4.0 on/off so tài nguyên; All bots live off/on trong staging.
- [ ] **P1-04** Player lvl 1–20: hỏi shout tìm bot gần cấp, mời/nhận party, quest, class master.
- [ ] **P1-04a** Hotfix 0.4.3: `me`/`inv me` trong shout → invite thật; `yes`/`im at Gludio gk` whisper → bot gửi invite, ETA, đi/teleport đến; `ill come to u` → bot chờ và đánh trả khi bị tấn công; `/invite BotName` từ xa; Party có leader.
- [ ] **P1-04b** Không còn lời hứa suông: thiếu leader, lệch cấp → thông báo đúng lý do, không tự nói đang đến.
- [ ] **P1-05** Healer/support buddy/pet/servitor: heal, buff, resurrect, tránh heal trùng, summoner dùng crystal/beastshots.
- [ ] **P1-05a** Hotfix 0.4.3: Heal/Greater Heal/Greater Group Heal hoàn tất khi casting speed thấp (WIT âm, thiếu gear, bị slow), thử cả alt companion và recruited bot.
- [ ] **P1-06** Clan bot: tạo, gia nhập `.clanjoin`, quest, warehouse, grudge, war/alliance, siege; ghi quan hệ sau restart.
- [ ] **P1-06a** v0.4.3: reset population **trên staging** giải tán Living Clans, giải phóng castle, xóa records, tách bot khỏi player clan; bot mới lập clan bình thường.
- [ ] **P1-06b** Bot gia nhập đúng Royal Guard / Order of Knights / Academy, không bị nhét vào main clan.
- [ ] **P1-07** Shout channel (event 30s, câu hỏi world thật; **Town Fake Trade Chat default True từ v0.4.3**, off ở v0.4.2), kiểm tra tiếng Việt có hoạt động không.
- [ ] **P1-07a** Quest stall v0.4.3: `QuestStallMinutes` mặc định 180; class/pet quest hoàn tất theo timer và có reward, side quest drop; bot hunt khởi đầu gần quái nhiệm vụ.
- [ ] **P1-07b** Khóa `LivingPopulation.json` trong staging: các save town stock, market, clan, siege, raid vẫn hoàn tất; test shutdown/restart.
- [ ] **P1-08** Thử 2+ client LAN: connect/party/trade/chat/teleport/logout/reconnect, firewall và IP nội bộ.

## P1 — v0.4.4: world, economy, party, Seven Signs
- [ ] **P1-13** Map: ~50 hunting grounds, các sub-area, bot đi giữa khu, quest hunting đúng quái/level, bot cũ chuyển area phù hợp.
- [ ] **P1-14** Crowd: bot chia sẻ bãi, ưu tiên Party khi đông, bám bãi >=30 phút, không tụ cả 500 bot vào một khu.
- [ ] **P1-15** Seven Signs: Dawn/Dusk, 6 Catacomb/8 Necropolis, stones→AA, cycle 7+7, Festival cùng phe >=5, không tính bot votes/score mặc định.
- [ ] **P1-16** Mammon và economy AA: unseal gear đúng upgrade, NPC price, AlwaysSpawned off.
- [ ] **P1-17** Pet/mount: Hatchling→Strider, Wyvern, Baby Buffalo/Cougar/Kookaburra, Beast Farm, warehouse.
- [ ] **P1-18** Town Private Buy/Sell Stores, Dwarven Manufacture 10% fee, shot purchases, không ghost stores.
- [ ] **P1-19** Hot Bot Party Matching room/waiting list, Cold→Hot vào party, Shout và recommend.
- [ ] **P1-20** Grand Boss `BotGrandBosses=True` default; bot không đánh khi player ở lair/đang đánh; False bảo vệ boss player; respawn không sai.
- [ ] **P1-21** Gear hợp lệ từ shop/drop/quest/craft; bỏ GM-only gear/hero weapon sai, BridgeWeapon, Dual Sword craft, recipe goals, supply smoothing.
- [ ] **P1-22** Soak memory/GC/CPU 1/3/6/12/24h và không freeze Cold Sim toàn cục; kiểm tra no phantom drop near Primeval Isle.
- [ ] **P1-23** Admin gear display; test-gear & TestGearAll luôn off production.
- [ ] **P1-24** Dấu Việt trong NPC Priest, Seven Signs, Festival, Mammon, store, party matching, mount/pet UI.

## P1 — v0.4.5: chính trị Clan và tiến trình endgame
- [ ] **P1-25** Castle management: tax, manor, gates/walls, mercenaries dùng Clan treasury; castle vô chủ không bán seed/mua crops, `ManorSteward` True thay đổi theo mong đợi.
- [ ] **P1-26** Clan Hall auctions & siege tại 6 khu, không động tới hall do player sở hữu/đăng ký; siege state tồn tại sau restart.
- [ ] **P1-27** Clan Skills lấy Reputation, AcademyGraduates chuyển main clan nếu còn slot.
- [ ] **P1-28** Bot Noblesse progression, ColdOlympiad mô phỏng, HotOlympiad queue thật, BotHeroes vũ khí/chat, player autopilot reward.
- [ ] **P1-29** BotDyes, BotAugmentation, BotFishingRewards, học Expand Inventory/Storage.
- [ ] **P1-30** RaceShares cho bot sinh mới, NamedBots=False và các bot aiSateriok/aiSonOfZion/aiTeras.
- [ ] **P1-31** Rates.ini: never-drop, No skill books, lượng drop chỉ nhân cho item stackable; `l2admin` rate pages đồng bộ; custom buylists chỉ được nạp khi `CustomBuyListLoad=True`.
- [ ] **P1-32** Navigation Elven Village/HERETIC catacomb nhiều tầng; Cursed Weapon bot field hunting, Queen Ant nurses trước; XML warnings.
- [ ] **P1-33** Việt hóa NPC Manor Manager, Clan Hall, Symbol Maker, Fishing Guild, Olympiad, Hero channel; server/client font và chuỗi mới.

## P1 — Client & AI

**Cảnh báo chung:** không có bài test nào được đánh dấu PASS chỉ dựa trên nội dung release note. [Bản hotfix + checklist chi tiết](RELEASE-LIVING-WORLDS-0.4.3.md).
- [ ] **P1-09** Dựng ma trận Interlude 737 Việt hóa / 746 Archive / Fermata; so hình ảnh, UI, quest, fonts, crashes.
- [ ] **P1-10** So tốc độ Ollama `gemma3:12b` vs model 4B; đo TTFT, token/sec, VRAM, 1/2/4 request.
- [ ] **P1-11** Kiểm tra `ollama ps` thực tế có GPU/CPU offload không; v0.4.2 giữ model nạp giải quyết timeout?
- [ ] **P1-12** Collect Logs: ZIP chứa cả hai server, phiên hiện tại và trước, không có secrets trước khi chia sẻ.

## P2 — Mở rộng / phát triển
- [ ] **P2-01** Xây script/Module telemetry đọc snapshot server để vẽ phân bố level bot và các sự kiện clan.
- [ ] **P2-02** Đánh giá nhu cầu module **giới hạn tốc độ tiến trình bot** sau khi benchmark, không mặc định upstream có sẵn.
- [ ] **P2-03** Việt hóa câu thoại mới và 1.700 template/profile mảnh v0.4.2 sau khi kiểm kê vị trí thật.
- [ ] **P2-04** Thử **Interlude+ v0.4.6 alpha** chỉ trên staging Archive client sạch; làm bảng compatibility riêng.
- [ ] **P2-05** Thử L2 Mod Manager v1.0.2 trên bản sao client, không patch đè file Việt hóa.

**V0.4.5:** [release và QA](RELEASE-LIVING-WORLDS-0.4.5.md).

**V0.4.4:** [release study và QA chi tiết](RELEASE-LIVING-WORLDS-0.4.4.md).

## Mẫu kết quả test

```markdown
### TEST-ID: P1-03 / 2026-xx-xx
- Trạng thái: PASS / FAIL / BLOCKED / NOT RUN
- Living Worlds version + commit/build:
- Module versions:
- Client/protocol:
- Host CPU/GPU/VRAM/RAM:
- Số bots; ColdModel; All bots live:
- Các bước tái hiện:
- Kết quả kỳ vọng:
- Kết quả thực tế:
- Log ZIP/ảnh/video: (đường dẫn bảo mật, đã che thông tin riêng)
- Bug upstream liên quan / ngày báo:
- Người xác nhận:
```

**Quy tắc:** Chỉ đổi item từ TODO sang DONE khi đã có log hoặc ảnh với version chính xác. Release note **không tính** là test pass.



## Bổ sung đã cài cục bộ — 1.0.34 (29/11 đồng bộ GitHub)
Hướng dẫn và bot chỉ lệnh đã cài main/demo, chính thức 1.0.34 theo yêu cầu chủ dự án ngày 24/11; nền vẫn v0.4.10. Có 24 trang, 27 chủ đề và 89 alias, QA 996 ca API/nhận diện, Java/HTML và ZIP/preflight qua; chưa chơi thử client. Xem [release notes](RELEASE-SHARE-1.0.34.md). Không cần bật/tắt wiki, phân loại từng tin nhắn. Giữ các chính sách/nghiên cứu 0.5.x ở trên; cập nhật game đang được chuẩn bị riêng, chưa coi đã cài.


## Đã cài và phát hành 1.0.4 / v0.5.2 — 29/11/2026
[OBSERVED] 1.0.4 là bản sau 1.0.34 theo yêu cầu chủ dự án. Cả main/demo lên v0.5.2, đủ 6 module, 928 script compile; 23 ca native loot, installer nâng/cài lặp/rollback và UI qua. Sửa tên Warlock, rà 9 trang/89 class GM không thiếu/trùng ID; cập nhật wiki/lệnh focus boss, dance/sing và đơn thu mua. Giữ Interlude, Ollama/gemma3:12b, tiến trình/cấu hình, không reset population. Chưa chơi thử client/Classic hoặc toàn bộ giao dịch Market/economy soak. [Chi tiết/QA](RELEASE-SHARE-1.0.4.md). Checkpoint này supersede trạng thái pending upstream ở phần lịch sử. Không so thứ tự 1.0.4 và 1.0.34 theo từng phần số; dùng danh sách release hỗ trợ.


## Bổ sung buff 2 giờ cùng 1.0.4 — 29/11/2026
[OBSERVED] Revision buff-duration-20261129: native duration list 66 buff + 26 Dance/Sing = 7200 giây; trang Thời lượng buff chỉnh riêng phút từng nhóm/0 = gốc. Giữ hiệu ứng đặc biệt/debuff, ID duration tự chỉnh ngoài nhóm. Native 9 mẫu + UI + fixture cập nhật cùng số phiên bản/cài lặp qua. Core/AI model/save không đổi; chưa test client HUD. Xem [release notes](RELEASE-SHARE-1.0.4.md). Giữ ZIP trước sửa trong history.

## Hotfix 1.0.4.1 / v0.5.3 — 29/11/2026
[OBSERVED] Main/demo v0.5.3: 928 script, 6 module, 23 native loot cases, cumulative installer/rerun/rollback qua. 15 trang Coins of Magic Việt hóa theo action native mới, 11 multisell XML hợp lệ. Giữ buff 2h/UI/AI/wiki đúng checksum 1.0.4, inventory và save; không reset. Chưa chơi hết quest hoặc test Classic client. [QA/phát hành](RELEASE-SHARE-1.0.4.1.md).

