# HANDOFF — L2-TGDS / Living Worlds

## 1.3 / v0.5.21 — 13/12/2026

[Patch tích lũy từ 1.0](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.3-build-21) · [Log đầy đủ](releases/LOG-1.3.txt) · [Kiểm thử](docs/RELEASE-SHARE-1.3.md) · [GitHub Actions](https://github.com/ronvotri/l2-tgds/actions/runs/49122063609).

Bản 1.3 gộp máy chủ v0.5.20 và v0.5.21. Bot nhận quà, mặc đồ theo yêu cầu và tham chiến theo bang. GM gõ `//vis` một lần để lưu lựa chọn hiện hình theo nhân vật. Bot thường không nhận quyền GM dùng chung. Cài thẳng patch 1.3 lên bản đầy đủ 1.0 hoặc bản đã cập nhật. Đã đối chiếu SHA-256 và kích thước ZIP với GitHub, sao lưu và kiểm tra dữ liệu bản chính cùng bản demo.

## 1.2 / v0.5.19 — 11/12/2026

[Patch tích lũy](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.2-build-19) · [Log đầy đủ](releases/LOG-1.2.txt) · [QA và phạm vi](docs/RELEASE-SHARE-1.2.md). Build19/run48612807552 đã build/publish thành công từ `2c1f39d759f3b9f4000de02c29c7f03b3ca4a3fd`; asset GitHub khớp digest/size ZIP local, không tải lại ZIP. 644 payload, SHA256 `5627d6a45ba7e2f45ff405e663db7cfeecd9705b238da7f54f88c0b94186311e`. Gộp .16–.19, giữ các sửa1.1 và save/config/model/buff120; Recorder tắt mặc định. Rebase97 trang Việt, UI/module và165 native core entries; nhặt hộ giữ ModuleLoot deny, AI grounding dùng trang Việt thực giao. Native loot25, update26, recorder10, buff9, Saga31/527, shots150+50 cast, Subclass8/62/2, custom bot93, party death5 đều qua. Main861 protected hashes và441 tệp save, demo437 tệp save giữ nguyên qua backup/cài; nguồn riêng v0.5.19-vi. Cả hai vẫn đóng như trước lượt cài. Windows full compile/CMD/PS5.1/installer/cap95-vs-custom/rollback qua. Không coi đây là client gameplay/soak hoặc xác nhận ca bless/Subclass người báo đã hết. Một full1.0 + một patch1.2; các ZIP/hash cũ giữ nguyên.

## Kiểm tra mới 11/12/2026 — upstream v0.5.19

[Kết quả feed/ZIP và các điểm cần gộp](docs/RESEARCH-LW-0.5.19.md): đã xác minh bốn patch .16–.19; ZIP .19 10.066.981 byte/CRC qua,179 tệp native đổi/mới và165 mục core khác so với nền1.1. Combat Recorder mới mặc định tắt. Source lock/game/save vẫn ở1.1/v0.5.15; chưa công bố tích hợp. Nghiên cứu .16–.18 bên dưới giữ làm lịch sử và gate chi tiết.

## Nghiên cứu 10/12/2026 — v0.5.16–v0.5.18 [UPSTREAM / NOT RUN]
[Đối chiếu/QA](docs/RESEARCH-LW-0.5.16-0.5.18.md) · [Issue #22](https://github.com/ronvotri/l2-tgds/issues/22). Mốc đã kiểm tra vẫn 1.1 / v0.5.15 build15, 387 payload; releases/latest.json và source lock là mốc hiện hành, latest-build.json cũ. Nâng thẳng .18 sau khi xác minh đủ .16/.17 payload. .18 giới hạn Soulshot skill power về whitelist retail, bỏ broad doubling của .17; giữ thay đổi hit rate, debuff cap 25→95 (custom giữ), shield block/Skill Mastery theo native diff. Bot gear đúng nghề, Heal/whisper/stalls, 38 repeatable quest, ClassChangeAtMaster OFF, BridgeWeapon removal, attack freely adds. Merge INI/UI/HTML Việt, giữ các sửa 1.1 và regression shots, party death, custom bot, Saga, loot, AI, config/buff120. DB loopback đổi với launcher kế tiếp; Classic client assets chưa có. Chưa kiểm tra ZIP/feed hoặc build. Không đổi metadata/số share; 1.2 chỉ là đề xuất. Cumulative full1.0 và log đầy đủ theo AGENTS.md.


## 1.1 / v0.5.15 — 06/12/2026

[Patch tích lũy](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.1-build-15) · [Chi tiết và giới hạn](docs/RELEASE-SHARE-1.1.md). Windows Actions build15/run47595882439 đã build/publish thành công từ `7395a43ffdcbbf9a137a3e64e0d53c2613b4d551`; asset GitHub khớp ZIP local qua digest/size, không tải lại ZIP. 387 payload, SHA256 `39b8e39815b3ebe204035316e8a0ce62543f12187811c5ad7c12510783a5d32f`. Sửa custom bot `$cls`, bố cục form, bridge404 missing queue, giữ bot chết trong party online chờ hồi sinh; Việt hóa fallback. Native93 thiết kế/4 bộ học buff, party death5, Saga31/527, shot150 +50 cast, Subclass8 +62 lớp/2 HTML packet flows đều qua. Gemma3:12b thật trả PARTY/ASSIST tags trong bộ nhớ tạm; chưa kiểm tra client thật. Main601 protected hashes và441 tệp save giữ nguyên; demo437 tệp save giữ nguyên, đã sao lưu và cài1.1, cả hai vẫn đóng như trước lượt cài. Separate source v0.5.15-vi. Một full1.0 + một patch1.1; giữ AI/config/GM/buff120. Không khẳng định đã sửa báo cáo bless/Subclass, không reset world/quest hoặc tự chạy raid SQL. Classic client và launcher riêng chưa tích hợp.

## 1.0.9 / v0.5.13 — 05/12/2026

[Patch tích lũy](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.9-build-12) · [QA và giới hạn](docs/RELEASE-SHARE-1.0.9.md). GitHub Actions build12 đã build/publish thành công từ `b145e68d64b6bcb11dd9a13a086e9e4458631c4f`; digest/size asset khớp ZIP local, không tải lại ZIP để kiểm tra. 340 payload, SHA256 `34c28d232a6c472f1d5f58c8c3b7c07ffc0805b62f38244ef66fa16c7fed212b`. Một full1.0 + một patch mới nhất; giữ save, Việt hóa, AI gemma3:12b, cấu hình riêng và buff120 phút. Upstream công bố69 sửa trên68 quest; không khẳng định đã tự chơi hết. Native31 Saga/527 ca, shot15 tổ hợp/150 vòng, Subclass8 ca; chưa tái hiện lỗi auto BSS hoặc lỗi Subclass của người báo. Không bỏ điều kiện solo/quest, không phát item. AI sửa lệch cổng Ollama, tự bật binary đã cài khi phù hợp và đồng bộ address helper cũ của main.18 ca endpoint/startup và6 kênh Flask với model giả. Main556 protected hashes và demo505 khớp;437 save files mỗi bản giữ nguyên trong lượt cập nhật offline, demo giữ437 qua delta AI cuối. Main hiện chạy lại nên không so hash DB đang hoạt động với mốc offline. Classic client mới chưa cung cấp; gameplay đầy đủ/AI chat bằng model trong game/soak chưa kiểm thử.

## Nghiên cứu 04/12/2026 — Classic map/Party Matching, module combat/support/PvP [UPSTREAM / VERSION UNKNOWN]
[Chi tiết và QA](docs/RESEARCH-CLASSIC-MAPS-MODULE-COMBAT-20261204.md) · [Issue #19](https://github.com/ronvotri/l2-tgds/issues/19). Mốc phát hành đã kiểm tra: 1.0.8.1 / v0.5.12 build11, Saga 31/403 cases. Changelog mới không ghi số phiên bản; chưa xác minh upstream feed/gói server hoặc RAR MediaFire. Classic World Info/maps, Party Matching refusal, fonts/interfaces/icons/item models; client patch riêng P110, không áp Interlude. Module hit/heal outcome, test-character ignore, Living PvP draft, per-member Phantom buffs/skip songs/dances/cost override; config Give Item enchant. Đọc API thật, giữ mặc định và không tự tạo module mới. Chưa build/tích hợp/phát hành; bảo toàn Saga recovery, GM PS5.1 BOM, buff120, AI/save và full1.0 cumulative.


## 1.0.8.1 — Saga encounter recovery / 04-12-2026

[Release build11](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.8.1-build-11) · [Chi tiết](docs/RELEASE-SHARE-1.0.8.1.md). Owner chose1.0.8.1. Shared AbstractSagaQuest recovers stale persisted flags when ephemeral NPCs are gone: guardian/Iron, Halisha, final pair. Preserve live ally/reward stage, ownership and native progression; no item grants or quest reset.31 Sagas/403 native cases pass;2232 Vietnamese dialogue pages have identical actions/no missing pages. Prior253 payloads byte-identical,254 total.159 fixture guards. Local compile/CMD/PS5.1/installer rollback/native6/loot23/buff9 pass; main471 protected hashes and437 save files each main/demo unchanged after backups. Keep frozen1.0/full cumulative policy and old1.0.8 artifact immutable. Source version remainsv0.5.12; no Classic/client/config/AI changes. Actions47185810415 build/publish succeeded; published asset size/digest matches local ZIP. Client full quest playthrough untested.


## 1.0.8 / v0.5.12 — 03/12/2026

[Release build10](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.8-build-10) · [Chi tiết/QA](docs/RELEASE-SHARE-1.0.8.md). Gộp4 tệp native,26 mục core,3613 mục sau gộp;253 payload. Dark/light field fix giữ lớp dịch và menu buff. Native SupportBand API giữ default khi chưa có module dùng; không thêm slider/lệnh người chơi. Giữ GM UTF8 BOM/PS5.1 gate, AI/wiki/quest/catalog/camp-pull/craft, cấu hình và buff120 phút. Main/demo đã cài qua backup, mỗi bản437 tệp save không đổi hash; main470 protected hashes đúng. Local ZIP/QA/native/real CMD+PS5.1/browser save/theme qua. Classic client assets mới chưa cung cấp, không áp P110 vào Interlude. Actions47091710101 build/publish thành công; asset GitHub khớp checksum ZIP local. Cumulative full1.0 + một ZIP; lịch sử dưới đây giữ nguyên.


## Nghiên cứu 03/12/2026 — Living Worlds v0.5.12 [UPSTREAM / NOT RUN]
[Chi tiết và checklist](docs/RESEARCH-LW-0.5.12.md) · [Issue #18](https://github.com/ronvotri/l2-tgds/issues/18). Mốc phát hành xác nhận từ releases/latest.json vẫn **1.0.7 / v0.5.11 build-9** (GM PS5.1 UTF8 BOM fix). v0.5.12 sửa radar/minimap, shop/model/interface và hồi sinh Feather/siege camp của Classic; updated client files chưa nhận, tách P110 khỏi Interlude. Module API chỉnh ngưỡng HP/MP healer/recharge từng thành viên, raid override, emergency priority; không đổi default nếu chưa có module sử dụng. Dark mode dropdown/form cần merge trên UI Việt; giữ buff 120 phút/menu fix và config bridge. Chưa tải/đối chiếu payload mới, chưa build, chưa chọn số share. Giữ cumulative 1.0, cả hash build7/8/9, save/AI, GM BOM gate, BAT CRLF, không reset hoặc micro-patch.


## Current1.0.7: GM UTF8/PowerShell5.1 repair — build9

User correctly opened QUAN-LY-GM; GM.ps1 lacked UTF8 BOM after adding catalog button. Exact line20/21 parser errors reproduced. Only3 BOM bytes changed, all other252 payload files match build8/v0.5.11. New real PS5.1 ZIP parsing and hidden GM handler/settings/backup gate passes locally and Actions46889550298. Main/demo/separate source fixed without changing General.ini or save. Latest release build9/checksum in releases/latest.json; old build8 and renamed1.0.7.1 retained under E: history. Full cumulative1.0.7 only, no small patch. Keep nonASCII PS1 BOM and test exact powershell.exe, not only pwsh or Python syntax. Actual in-game GM must be enabled then server saved/stopped/restarted; no default GM permission change.

## Current 1.0.7 expanded to v0.5.11 — 02/12/2026

Owner requested same share version. Build8/run46879848066 published and main/demo installed,437 save files each unchanged. Keep build7/v0.5.10 as history; local E:\L2-Phat-Hanh\1.0.7\history\v0.5.10-build7 and immutable repo build metadata. Current ZIP includes any-crafter orders/Market job status/recipe learning/stall fixes/Classic augmentation, plus Vietnamese craft guide and literal trade preservation. No config/client file change.253 recipes,246 unchanged; UI/catalog/quest/buff120 hashes retained. Source/current checksum in releases/latest.json. No actual craft transaction or Classic client test. Never chain a small repair ZIP; distribute one cumulative latest1.0.7 from1.0. Prior checkpoints below are historical.

## 02/12/2026 — 1.0.7 / Living Worlds v0.5.10

Main/demo updated with verified save/config preservation; local QA complete. [Release/limits](docs/RELEASE-SHARE-1.0.7.md), [GM/item/spawn/camp wiki](docs/GM-ITEMS-AND-HUNTING.md). Catalog9215 items + CSV/HTML/GM button, in-game pages, bot guide topics and344-quest reference index. Native camp/pull exists: camp then whisper tank/DD pull1–3; stop pull/break camp. Owner corrected the earlier missing-lure assumption. Legacy brain gained LIVINGTRADE without removing Vietnamese AI/social/news; config bridge now handles scoped map/history resources. Single latest cumulative ZIP from frozen full1.0; keep120min defaults, all earlier hashes and names.txt/titles.txt. Main/demo437 save files each unchanged. Actions46873382804; actual asset checksum/status in releases/latest.json after publication. Export E:\L2-Phat-Hanh and compare asset digest; no repeat download. No full gameplay/quest/AI inference/soak verification. Older checkpoints below are historical.

## 01/12/2026 — 1.0.6 / Living Worlds v0.5.8

Owner approved 1.0.6. Local build/QA/main+demo install complete, save/config retained. Includes v0.5.7 taming/quest fixes and v0.5.8 shops/party/module/Classic fixes. See [release and QA](docs/RELEASE-SHARE-1.0.6.md), source lock and actual release metadata. Preserve main AI port5000/demo15444, all Vietnamese mods,120min buff defaults. Single cumulative ZIP from immutable full1.0; E:\L2-Phat-Hanh is local export location. Compare local ZIP hash with GitHub asset digest; no repeat download. Actions run46648728239 rebuilds/publishes the source; actual outcome in releases/latest.json. Gameplay/Classic/AI inference/soak not run. Prior status below is historical.

## Nghiên cứu mới 01/12/2026 — v0.5.7 và Content Forge [UPSTREAM / NOT RUN]
[Chi tiết](docs/RESEARCH-LW-0.5.7-CONTENT-FORGE.md) · [Issue #16](https://github.com/ronvotri/l2-tgds/issues/16) · [Issue #17](https://github.com/ronvotri/l2-tgds/issues/17). Checkpoint theo releases/latest.json: **1.0.5 / v0.5.6 build-5**, installer-crlf-20261130; giữ mốc full1.0 và patch cũ. Ưu tiên fix taming gây kẹt lv1 (test ON/OFF), Living friend sau restart, quest NPC grants không nhân với quest drop rate, Classic/GM Alt+G. Giữ toàn bộ mod/taming data, buff 120 phút/menu fix, ASCII/CRLF BAT; không reset. File interface Classic mới chưa nhận, khác map fix. Forge alpha chỉ thử trên clone, content pack riêng; shops/teleport/enchant scrolls/pets/dyes/zones cần core chưa merge theo thông báo. Chưa build hoặc phát hành 0.5.7; không tự đặt số share.


## Mốc hiện tại và build Cloud — 30/11/2026

1.0.5 / Living Worlds v0.5.6, đã build/phát hành qua GitHub Actions 46288186606. Menu buff đã gộp, mặc định 120 phút và map P110 đính kèm riêng. Xem docs/RELEASE-SHARE-1.0.5.md và releases/latest-build.json. Đọc [CLOUD-BUILD.md](docs/CLOUD-BUILD.md) và chạy workflow Build Vietnamese update. Nguồn/delta/fixture trong build/, công cụ trong tools/; không phụ thuộc E: hoặc private model/save. Các mốc latest/pending bên dưới là lịch sử. Giữ full1.0 và artifact cũ; không ghi checksum artifact dựng lại vào release đã phát hành. Các kiểm tra native/script/installer không thay kiểm tra client gameplay.


## Ưu tiên nghiên cứu mới 2026-11-28 — Living Worlds v0.5.0–v0.5.2 [UPSTREAM / NOT RUN]
Đọc [nghiên cứu + ma trận QA](docs/RELEASE-LIVING-WORLDS-0.5.0-0.5.2.md) và [Issue #14](https://github.com/ronvotri/l2-tgds/issues/14) trước khi tích hợp. Mốc hiện hành xác nhận từ releases/latest.json: **1.0.33 / v0.4.10, revision raid-curse-option-20261123** (metadata 23/11). Giữ baseline 1.0 và patch cũ; chưa phát hành/built 0.5.x.
- Classic 110 dùng cùng account/character, login 12306, **client riêng và chưa ổn định**; 0.5.1 Clan, 0.5.2 automatic shots. Giữ Interlude Việt hóa, không ép Classic hoặc chép system/locale chéo.
- Cần xác thực payload Full/hotfix, cả GameServer.jar + LoginServer.jar. Merge NPC.ini, NpcStatMultipliers.ini, FakePlayers.ini, login Server.ini, living-population module.ini và clans.ini theo factory. Nguồn ghi backup before-v0.4.11 dù bản 0.5.0: kiểm tra, không đoán.
- Market mặc định bật, bot giữ loot/craft/trade, offline stalls, player buy orders. Port và retest nhặt hộ OFF/ON (23 native cases), bảo toàn bot-only economy, rare raid loot, trades/market/warehouse; giữ GM tools, Raid Curse, HTML fallback, Việt hóa/AI/launcher.
- Raid mặc định 75% (100 retail), focus boss, quest từ lv36, support orders; KoboldCPP backend tùy chọn, không đổi Ollama/gemma3:12b mặc định.
- Reset population là khuyến nghị tùy chọn, có nguy cơ đổi Clan/castle/chợ/raid; test upgrade giữ bot trước, reset chỉ ở clone. Cumulative patch từ 1.0 và mọi bản đã hỗ trợ, giữ save/config/AI và rollback. Không tự đặt số patch tiếp theo.


## Latest verified release — 1.0.33 / Living Worlds v0.4.10
[OBSERVED 2026-11-21] Main/demo installed, startup 6 modules clean, 928 scripts compile, native loot 23 cases, HTML fallback and config UI pass; cumulative installer 1.0–1.0.32 plus rollback tested. Preserve immutable baseline and previous patches. See [docs/RELEASE-SHARE-1.0.33.md](docs/RELEASE-SHARE-1.0.33.md). Live gameplay/soak not run; AI wiki not exhaustive.


## Mới nhất — 1.0.3
[OBSERVED 2026-11-18] Thêm công tắc nhặt hộ cho cả Phantom/Living; mặc định tắt. Native inventory 23 ca và UI bật/lưu đã qua, chưa chơi thử client. Installer 1.0–1.0.3/rollback đã qua. [Báo cáo](docs/RELEASE-SHARE-1.0.3.md). Giữ bản đầy đủ 1.0 và mọi patch cũ.

Cập nhật: **2026-11-17**. Đọc [AGENTS.md](AGENTS.md) trước khi làm tiếp.

## Cập nhật vừa triển khai
**1.0.3 / Living Worlds v0.4.9** đã cài trên bản chính/demo. [Báo cáo](docs/RELEASE-SHARE-1.0.3.md). Có merge config ba chiều, guarded teleporter removal và AI runtime repair. Bản chia sẻ dùng AI Việt compatibility entry, chưa migrate toàn bộ sang brain_service mới. [Nhặt đồ bot](docs/BOT-LOOT.md). Các thử gameplay combat/PK/Rift vẫn chưa chạy.

## Trạng thái đã kiểm chứng [OBSERVED]
- Máy chủ chính và demo chia sẻ đã lên **Living Worlds v0.4.9**, giữ bản dịch và các mod.
- Bản đầy đủ đang chia sẻ được chốt là **1.0**, nền upstream v0.4.5. ZIP gốc không thay đổi, không chứa save demo.
- Patch mới nhất **1.0.3**, cộng dồn từ 1.0; test nâng từ 1.0 sạch và từ 1.0.1 cho cùng payload. [Metadata](releases/1.0.3.json).
- Patch đầu tiên **1.0.1**, khoảng 7,8 MB, nền upstream v0.4.6; SHA256 và metadata tại [releases/1.0.1.json](releases/1.0.1.json).
- Người dùng muốn **mỗi người chơi một thế giới riêng trên máy họ**, không phải nhiều người vào một server chung.
- Giữ model **gemma3:12b** đã có. Bản chia sẻ đóng gói runtime và AI; không đổi sang model nhỏ khi chưa được yêu cầu.
- Launcher không còn tự tắt server theo tiến trình client trung gian. Dùng Lưu và tắt để lưu đúng cách.
- Config Editor tự nhận thư mục bản cài và tự mở khi chơi. Tên item/skill/quest item giữ tiếng Anh, mô tả và giao diện Việt hóa.
- Chat riêng dùng ông nếu đã chọn nam, bà nếu chọn nữ; kênh chung dùng bạn/mọi người, không ghép nguyên cụm hai cách gọi.
- 928 scripts đã biên dịch; cả hai bản khởi động đủ 6 module, không có lỗi startup. Giữ inventory bản gốc; 437 tệp dữ liệu demo không đổi bởi bước cài patch.
- Cấu hình mới được đối chiếu ngữ nghĩa; đã thử giữ giá trị riêng, thêm mặc định mới, cài lại cùng patch, phát hiện code drift và rollback lỗi ghi.
- Chưa kiểm thử gameplay dungeon/raid trực tiếp, hiển thị client sau lượt này hoặc memory/lag qua nhiều giờ. Không biến release note thành kết quả test PASS.

## Quy ước bắt buộc cho các lần sau
**1.0 + patch mới nhất = bản hiện tại.** Không bắt người chơi tải lại 13 GB hay cài từng patch trung gian.
1. Giữ nguyên mốc 1.0 và mọi patch đã phát hành, gồm 1.0.1.
2. Gộp tất cả thay đổi còn cần từ 1.0.1 vào patch kế tiếp, cộng thay đổi upstream/Việt hóa mới.
3. Tái tạo core từ upstream mới + mod đã kiểm kê; không dùng JAR cũ đè lên core mới.
4. Test từ 1.0 sạch, từ bản đã cập nhật và chạy lại cùng patch. Giữ cấu hình, database, thú, clan, bot và lựa chọn xưng hô.
5. Trả một thông báo tiếng Việt ngắn để chủ dự án đăng group. Mẫu: [announcements/1.0.3.txt](announcements/1.0.3.txt).
6. Xem [quy trình cộng dồn](docs/SHARE-RELEASES.md), [báo cáo 1.0.2](docs/RELEASE-SHARE-1.0.2.md) và [runbook](docs/UPGRADE-RUNBOOK.md).

## Mốc cục bộ để tìm lại
- Bản gốc: `E:\L2`; lớp dịch riêng: `E:\L2-VietHoa`.
- Gói đầy đủ 1.0 và demo: `E:\L2-Chia-Se-v0.4.5`.
- Lưu trữ phát hành, baseline và patch: `E:\L2-Phat-Hanh`.
- Tên thư mục v0.4.5 không quyết định phiên bản demo hiện tại; đọc `portable.json`, `share-release.json` và `launcher/version.txt`.
- Backup SQL, save, log, bộ game và model nằm cục bộ; không đưa lên repo công khai.

- [Issue #10](https://github.com/ronvotri/l2-tgds/issues/10): phần build/cài/smoke đã xong qua 1.0.2; còn gameplay dungeon/Party và bãi tân thủ. Không đóng chỉ vì server khởi động.

## Nghiên cứu còn mở
- Đánh raid với 4 đội phụ và kiểm tra di chuyển/né AOE; soak memory/GC dài giờ.
- Benchmark 100/200/500 bots, GPU/VRAM, độ trễ AI và tiến trình thế giới mới.
- Kiểm thử client 737/746/Fermata song song. Chưa thay client mặc định từ những trao đổi nghiên cứu.
- Interlude+ v0.4.6 alpha là dự án/module khác, không phải Living Worlds v0.4.6.
- Các checklist cũ chưa được kiểm thử vẫn giữ TODO; xem [QA](docs/QA-AND-BACKLOG.md). Không đóng các issue về gameplay chỉ vì server khởi động thành công.

Owner correction 2026-11-18: loot option belongs to release 1.0.3, revision loot-option-20261118. No public 1.0.4. Older ZIPs retained in local history; latest 1.0.3 checksum supersedes earlier 1.0.3.

[OBSERVED 2026-11-19] Revised 1.0.3 fixes lazy-cache missing-language fallback (Xenos/Clan/Alliance) and corrupted _Script quest links. Native reproduction and installer tests passed; live client clicks pending. See latest release doc and metadata.

Owner version correction 2026-11-19: Xenos HTML fix is release 1.0.31 (not 1.0.3); latest metadata and installer/demo retagged. See docs/RELEASE-SHARE-1.0.31.md. Preserve prior releases.

[OBSERVED 2026-11-19] Latest share release 1.0.32 adds optional local GM settings tools + account/item guide. Default unchanged; activate explicitly then restart. Preserve save/config. See docs/RELEASE-SHARE-1.0.32.md and maintenance/gm-tools. Public push still pending authentication.

Latest 1.0.32 revision visible-ui-hotfix-20261119 fixes Hidden startup suppressing WinForms. Actual child visibility/singleton/callback tests passed; live Panel + GM visible, server unchanged. UiWindow.ps1 is required by GM/Shared.


---

## Nghiên cứu bổ sung từ GitHub trước lượt cập nhật này

# HANDOFF — L2-TGDS / Living Worlds
Cập nhật: **2026-11-18**. Đọc [AGENTS.md](AGENTS.md) trước khi làm tiếp.

## Ghi nhận mới 2026-11-18 [UPSTREAM v0.4.10 · PARTIAL]
Đã nhận **4 mục changelog** Community Board/Clans/Launcher/Updating. Patch v0.4.10 công bố **giữ setting người dùng đã chỉnh**, backup cấu hình tại `config-backup\\before-v0.4.10\\`; 5 file liên quan: `FakePlayers.ini`, `PhantomOlympiad.ini`, `CommunityBoard.ini`, `Player.ini`, `living-population/clans.ini`. Dịch vụ tắt tự ẩn nút; có danh sách ẩn button/module tabs; `Player.ini` có `DaysBeforeAcceptNewMemberWhenDismissed` (0 tắt chờ); **`LivingWorld.exe` mới** để panel Modules chia core/custom. Default mới được áp dụng cho `FakePlayerBaseNpcId` và kích thước Olympiad roster nếu người dùng chưa chỉnh. [Chi tiết](docs/RELEASE-LIVING-WORLDS-0.4.10-PARTIAL.md) · [Issue #13](https://github.com/ronvotri/l2-tgds/issues/13). **Chưa có ZIP/EXE/test/cài v0.4.10. Bản Việt hóa phát hành ghi nhận vẫn 1.0 + patch 1.0.2 / LW v0.4.7.**

## Ghi nhận mới 2026-11-17 [UPSTREAM v0.4.9 — user confirmed]
Người dùng gửi **hai phần changelog mà người dùng xác nhận thuộc Living Worlds v0.4.9** về Combat & Rules sát Interlude: Magic Crit ×4 (cả PvP), level-gap EXP/Party bonus/raid drops, `DropGroupIndependentRolls` on, Clan C5/Seal of Strife, 60+ L2J Mobius base fixes, `Player.ini` có `CraftingInCombat` và `DisableCp` (đều off mặc định). **Chỉ ghi nghiên cứu, chưa cập nhật build/install/patch, chưa có QA gameplay.** [Tài liệu](docs/RELEASE-LIVING-WORLDS-0.4.9-COMBAT-RULES.md) · [Issue #12](https://github.com/ronvotri/l2-tgds/issues/12). **Mốc bản Việt hóa có báo cáo hiện vẫn là 1.0.2 / Living Worlds v0.4.7**; v0.4.9 mới là nhãn changelog, chưa có bằng chứng đã tích hợp.

## Cập nhật vừa triển khai
**1.0.2 / Living Worlds v0.4.7** đã build/cài trên bản gốc và demo, giữ Việt hóa. [Báo cáo](docs/RELEASE-SHARE-1.0.2.md). Gameplay dungeon trong [changelog](docs/RELEASE-LIVING-WORLDS-0.4.7-PATCH.md) vẫn cần test.

## Trạng thái đã kiểm chứng [OBSERVED]
- Máy chủ chính và demo chia sẻ đã lên **Living Worlds v0.4.7**, giữ bản dịch và các mod.
- Bản đầy đủ đang chia sẻ được chốt là **1.0**, nền upstream v0.4.5. ZIP gốc không thay đổi, không chứa save demo.
- Patch mới nhất **1.0.2**, cộng dồn từ 1.0; test nâng từ 1.0 sạch và từ 1.0.1 cho cùng payload. [Metadata](releases/1.0.2.json).
- Patch đầu tiên **1.0.1**, khoảng 7,8 MB, nền upstream v0.4.6; SHA256 và metadata tại [releases/1.0.1.json](releases/1.0.1.json).
- Người dùng muốn **mỗi người chơi một thế giới riêng trên máy họ**, không phải nhiều người vào một server chung.
- Giữ model **gemma3:12b** đã có. Bản chia sẻ đóng gói runtime và AI; không đổi sang model nhỏ khi chưa được yêu cầu.
- Launcher không còn tự tắt server theo tiến trình client trung gian. Dùng Lưu và tắt để lưu đúng cách.
- Config Editor tự nhận thư mục bản cài và tự mở khi chơi. Tên item/skill/quest item giữ tiếng Anh, mô tả và giao diện Việt hóa.
- Chat riêng dùng ông nếu đã chọn nam, bà nếu chọn nữ; kênh chung dùng bạn/mọi người, không ghép nguyên cụm hai cách gọi.
- 927 scripts đã biên dịch; cả hai bản khởi động đủ 6 module, không có lỗi startup. Giữ inventory bản gốc; 437 tệp dữ liệu demo không đổi bởi bước cài patch.
- Cấu hình mới được đối chiếu ngữ nghĩa; đã thử giữ giá trị riêng, thêm mặc định mới, cài lại cùng patch, phát hiện code drift và rollback lỗi ghi.
- Chưa kiểm thử gameplay dungeon/raid trực tiếp, hiển thị client sau lượt này hoặc memory/lag qua nhiều giờ. Không biến release note thành kết quả test PASS.

## Quy ước bắt buộc cho các lần sau
**1.0 + patch mới nhất = bản hiện tại.** Không bắt người chơi tải lại 13 GB hay cài từng patch trung gian.
1. Giữ nguyên mốc 1.0 và mọi patch đã phát hành, gồm 1.0.1.
2. Gộp tất cả thay đổi còn cần từ 1.0.1 vào patch kế tiếp, cộng thay đổi upstream/Việt hóa mới.
3. Tái tạo core từ upstream mới + mod đã kiểm kê; không dùng JAR cũ đè lên core mới.
4. Test từ 1.0 sạch, từ bản đã cập nhật và chạy lại cùng patch. Giữ cấu hình, database, thú, clan, bot và lựa chọn xưng hô.
5. Trả một thông báo tiếng Việt ngắn để chủ dự án đăng group. Mẫu: [announcements/1.0.2.txt](announcements/1.0.2.txt).
6. Xem [quy trình cộng dồn](docs/SHARE-RELEASES.md), [báo cáo 1.0.2](docs/RELEASE-SHARE-1.0.2.md) và [runbook](docs/UPGRADE-RUNBOOK.md).

## Mốc cục bộ để tìm lại
- Bản gốc: `E:\L2`; lớp dịch riêng: `E:\L2-VietHoa`.
- Gói đầy đủ 1.0 và demo: `E:\L2-Chia-Se-v0.4.5`.
- Lưu trữ phát hành, baseline và patch: `E:\L2-Phat-Hanh`.
- Tên thư mục v0.4.5 không quyết định phiên bản demo hiện tại; đọc `portable.json`, `share-release.json` và `launcher/version.txt`.
- Backup SQL, save, log, bộ game và model nằm cục bộ; không đưa lên repo công khai.

- [Issue #10](https://github.com/ronvotri/l2-tgds/issues/10): phần build/cài/smoke đã xong qua 1.0.2; còn gameplay dungeon/Party và bãi tân thủ. Không đóng chỉ vì server khởi động.

## Nghiên cứu còn mở
- Đánh raid với 4 đội phụ và kiểm tra di chuyển/né AOE; soak memory/GC dài giờ.
- Benchmark 100/200/500 bots, GPU/VRAM, độ trễ AI và tiến trình thế giới mới.
- Kiểm thử client 737/746/Fermata song song. Chưa thay client mặc định từ những trao đổi nghiên cứu.
- Interlude+ v0.4.6 alpha là dự án/module khác, không phải Living Worlds v0.4.6.
- Các checklist cũ chưa được kiểm thử vẫn giữ TODO; xem [QA](docs/QA-AND-BACKLOG.md). Không đóng các issue về gameplay chỉ vì server khởi động thành công.

Latest 1.0.33 revision shutdown-single-notice-20261121: timer reentrant popup fix; cancel intentional Config close monitors when stopping. Server shutdown logic/save untouched. Timer/message pump regression tests passed.



## Bổ sung đã cài cục bộ — 1.0.34 (29/11 đồng bộ GitHub)
Hướng dẫn và bot chỉ lệnh đã cài main/demo, chính thức 1.0.34 theo yêu cầu chủ dự án ngày 24/11; nền vẫn v0.4.10. Có 24 trang, 27 chủ đề và 89 alias, QA 996 ca API/nhận diện, Java/HTML và ZIP/preflight qua; chưa chơi thử client. Xem [release notes](docs/RELEASE-SHARE-1.0.34.md). Không cần bật/tắt wiki, phân loại từng tin nhắn. Giữ các chính sách/nghiên cứu 0.5.x ở trên; cập nhật game đang được chuẩn bị riêng, chưa coi đã cài.


## Đã cài và phát hành 1.0.4 / v0.5.2 — 29/11/2026
[OBSERVED] 1.0.4 là bản sau 1.0.34 theo yêu cầu chủ dự án. Cả main/demo lên v0.5.2, đủ 6 module, 928 script compile; 23 ca native loot, installer nâng/cài lặp/rollback và UI qua. Sửa tên Warlock, rà 9 trang/89 class GM không thiếu/trùng ID; cập nhật wiki/lệnh focus boss, dance/sing và đơn thu mua. Giữ Interlude, Ollama/gemma3:12b, tiến trình/cấu hình, không reset population. Chưa chơi thử client/Classic hoặc toàn bộ giao dịch Market/economy soak. [Chi tiết/QA](docs/RELEASE-SHARE-1.0.4.md). Checkpoint này supersede trạng thái pending upstream ở phần lịch sử. Không so thứ tự 1.0.4 và 1.0.34 theo từng phần số; dùng danh sách release hỗ trợ.


## Bổ sung buff 2 giờ cùng 1.0.4 — 29/11/2026
[OBSERVED] Revision buff-duration-20261129: native duration list 66 buff + 26 Dance/Sing = 7200 giây; trang Thời lượng buff chỉnh riêng phút từng nhóm/0 = gốc. Giữ hiệu ứng đặc biệt/debuff, ID duration tự chỉnh ngoài nhóm. Native 9 mẫu + UI + fixture cập nhật cùng số phiên bản/cài lặp qua. Core/AI model/save không đổi; chưa test client HUD. Xem [release notes](docs/RELEASE-SHARE-1.0.4.md). Giữ ZIP trước sửa trong history.

## Hotfix 1.0.4.1 / v0.5.3 — 29/11/2026
[OBSERVED] Main/demo v0.5.3: 928 script, 6 module, 23 native loot cases, cumulative installer/rerun/rollback qua. 15 trang Coins of Magic Việt hóa theo action native mới, 11 multisell XML hợp lệ. Giữ buff 2h/UI/AI/wiki đúng checksum 1.0.4, inventory và save; không reset. Chưa chơi hết quest hoặc test Classic client. [QA/phát hành](docs/RELEASE-SHARE-1.0.4.1.md).

