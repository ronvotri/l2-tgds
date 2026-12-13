# L2-TGDS · Lineage II Living Worlds — Sổ tay nghiên cứu & phát triển

## 1.3 / v0.5.21 — 13/12/2026

[Patch tích lũy từ 1.0](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.3-build-21) · [Log đầy đủ](releases/LOG-1.3.txt) · [Kiểm thử](docs/RELEASE-SHARE-1.3.md) · [GitHub Actions](https://github.com/ronvotri/l2-tgds/actions/runs/49122063609).

Bản 1.3 gộp máy chủ v0.5.20 và v0.5.21. Bot nhận quà, mặc đồ theo yêu cầu và tham chiến theo bang. GM gõ `//vis` một lần để lưu lựa chọn hiện hình theo nhân vật. Bot thường không nhận quyền GM dùng chung. Cài thẳng patch 1.3 lên bản đầy đủ 1.0 hoặc bản đã cập nhật. Đã đối chiếu SHA-256 và kích thước ZIP với GitHub, sao lưu và kiểm tra dữ liệu bản chính cùng bản demo.

## 1.2 / v0.5.19 — 11/12/2026

[Patch tích lũy](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.2-build-19) · [Log đầy đủ](releases/LOG-1.2.txt) · [QA và phạm vi](docs/RELEASE-SHARE-1.2.md). Build19/run48612807552 đã build/publish thành công từ `2c1f39d759f3b9f4000de02c29c7f03b3ca4a3fd`; asset GitHub khớp digest/size ZIP local, không tải lại ZIP. 644 payload, SHA256 `5627d6a45ba7e2f45ff405e663db7cfeecd9705b238da7f54f88c0b94186311e`. Gộp .16–.19, giữ các sửa1.1 và save/config/model/buff120; Recorder tắt mặc định. Rebase97 trang Việt, UI/module và165 native core entries; nhặt hộ giữ ModuleLoot deny, AI grounding dùng trang Việt thực giao. Native loot25, update26, recorder10, buff9, Saga31/527, shots150+50 cast, Subclass8/62/2, custom bot93, party death5 đều qua. Main861 protected hashes và441 tệp save, demo437 tệp save giữ nguyên qua backup/cài; nguồn riêng v0.5.19-vi. Cả hai vẫn đóng như trước lượt cài. Windows full compile/CMD/PS5.1/installer/cap95-vs-custom/rollback qua. Không coi đây là client gameplay/soak hoặc xác nhận ca bless/Subclass người báo đã hết. Một full1.0 + một patch1.2; các ZIP/hash cũ giữ nguyên.

## 1.1 / v0.5.15 — 06/12/2026

[Patch tích lũy](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.1-build-15) · [Chi tiết và giới hạn](docs/RELEASE-SHARE-1.1.md). Windows Actions build15/run47595882439 đã build/publish thành công từ `7395a43ffdcbbf9a137a3e64e0d53c2613b4d551`; asset GitHub khớp ZIP local qua digest/size, không tải lại ZIP. 387 payload, SHA256 `39b8e39815b3ebe204035316e8a0ce62543f12187811c5ad7c12510783a5d32f`. Sửa custom bot `$cls`, bố cục form, bridge404 missing queue, giữ bot chết trong party online chờ hồi sinh; Việt hóa fallback. Native93 thiết kế/4 bộ học buff, party death5, Saga31/527, shot150 +50 cast, Subclass8 +62 lớp/2 HTML packet flows đều qua. Gemma3:12b thật trả PARTY/ASSIST tags trong bộ nhớ tạm; chưa kiểm tra client thật. Main601 protected hashes và441 tệp save giữ nguyên; demo437 tệp save giữ nguyên, đã sao lưu và cài1.1, cả hai vẫn đóng như trước lượt cài. Separate source v0.5.15-vi. Một full1.0 + một patch1.1; giữ AI/config/GM/buff120. Không khẳng định đã sửa báo cáo bless/Subclass, không reset world/quest hoặc tự chạy raid SQL. Classic client và launcher riêng chưa tích hợp.

## 1.0.9 / v0.5.13 — 05/12/2026

[Patch tích lũy](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.9-build-12) · [QA và giới hạn](docs/RELEASE-SHARE-1.0.9.md). GitHub Actions build12 đã build/publish thành công từ `b145e68d64b6bcb11dd9a13a086e9e4458631c4f`; digest/size asset khớp ZIP local, không tải lại ZIP để kiểm tra. 340 payload, SHA256 `34c28d232a6c472f1d5f58c8c3b7c07ffc0805b62f38244ef66fa16c7fed212b`. Một full1.0 + một patch mới nhất; giữ save, Việt hóa, AI gemma3:12b, cấu hình riêng và buff120 phút. Upstream công bố69 sửa trên68 quest; không khẳng định đã tự chơi hết. Native31 Saga/527 ca, shot15 tổ hợp/150 vòng, Subclass8 ca; chưa tái hiện lỗi auto BSS hoặc lỗi Subclass của người báo. Không bỏ điều kiện solo/quest, không phát item. AI sửa lệch cổng Ollama, tự bật binary đã cài khi phù hợp và đồng bộ address helper cũ của main.18 ca endpoint/startup và6 kênh Flask với model giả. Main556 protected hashes và demo505 khớp;437 save files mỗi bản giữ nguyên trong lượt cập nhật offline, demo giữ437 qua delta AI cuối. Main hiện chạy lại nên không so hash DB đang hoạt động với mốc offline. Classic client mới chưa cung cấp; gameplay đầy đủ/AI chat bằng model trong game/soak chưa kiểm thử.

## 1.0.8.1 — Saga encounter recovery / 04-12-2026

[Release build11](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.8.1-build-11) · [Chi tiết](docs/RELEASE-SHARE-1.0.8.1.md). Owner chose1.0.8.1. Shared AbstractSagaQuest recovers stale persisted flags when ephemeral NPCs are gone: guardian/Iron, Halisha, final pair. Preserve live ally/reward stage, ownership and native progression; no item grants or quest reset.31 Sagas/403 native cases pass;2232 Vietnamese dialogue pages have identical actions/no missing pages. Prior253 payloads byte-identical,254 total.159 fixture guards. Local compile/CMD/PS5.1/installer rollback/native6/loot23/buff9 pass; main471 protected hashes and437 save files each main/demo unchanged after backups. Keep frozen1.0/full cumulative policy and old1.0.8 artifact immutable. Source version remainsv0.5.12; no Classic/client/config/AI changes. Actions47185810415 build/publish succeeded; published asset size/digest matches local ZIP. Client full quest playthrough untested.


## 1.0.8 / v0.5.12 — 03/12/2026

[Release build10](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.8-build-10) · [Chi tiết/QA](docs/RELEASE-SHARE-1.0.8.md). Gộp4 tệp native,26 mục core,3613 mục sau gộp;253 payload. Dark/light field fix giữ lớp dịch và menu buff. Native SupportBand API giữ default khi chưa có module dùng; không thêm slider/lệnh người chơi. Giữ GM UTF8 BOM/PS5.1 gate, AI/wiki/quest/catalog/camp-pull/craft, cấu hình và buff120 phút. Main/demo đã cài qua backup, mỗi bản437 tệp save không đổi hash; main470 protected hashes đúng. Local ZIP/QA/native/real CMD+PS5.1/browser save/theme qua. Classic client assets mới chưa cung cấp, không áp P110 vào Interlude. Actions47091710101 build/publish thành công; asset GitHub khớp checksum ZIP local. Cumulative full1.0 + một ZIP; lịch sử dưới đây giữ nguyên.


## 1.0.7 — đã sửa lỗi mở Quyền GM trên Windows

[ZIP mới nhất build9](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.7-build-9) · [QA/nguyên nhân](docs/RELEASE-SHARE-1.0.7.md). Sửa mã hóa GM.ps1 với Windows PowerShell5.1, giữ đầy đủ v0.5.11 và tùy chỉnh/save. Người chơi đã làm đúng hướng dẫn; đây là lỗi đóng gói đã được tái hiện và thêm gate kiểm thử form/nút GM. Tải lại patch1.0.7 mới nhất; vẫn full1.0 + một ZIP. Sau cài, mở QUAN-LY-GM.bat, bật GM rồi lưu/tắt và mở lại server trước khi //admin. Các build dưới đây là lịch sử.

## 1.0.7 đã bổ sung v0.5.11 (02/12/2026)

[ZIP mới nhất — build8](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.7-build-8) · [Nội dung/QA](docs/RELEASE-SHARE-1.0.7.md) · [Craft/item/camp wiki](docs/GM-ITEMS-AND-HUNTING.md). Thêm đặt chế tạo với Living bot thợ gear, đơn craft trong Market và hướng dẫn bot/wiki; sửa giữ lệnh trade để nhận món. Đã có1.0.7 cũ chỉ cần tải lại ZIP mới và chạy cập nhật. Giữ save/AI/cấu hình/buff120. Build7/v0.5.10 dưới đây được giữ làm lịch sử; current checksum ở releases/latest.json.

## Phát hành mới nhất — 1.0.7 / v0.5.10 (02/12/2026)

[Tải patch tích lũy](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.7-build-7) · [Nội dung/QA](docs/RELEASE-SHARE-1.0.7.md) · [Wiki tạo item, bãi quái, camp/pull](docs/GM-ITEMS-AND-HUNTING.md) · [Checksum](releases/1.0.7.json) · [Thông báo group](announcements/1.0.7.txt). Gộp v0.5.9–v0.5.10, bot tùy chỉnh/tặng đồ/WTS-WTB, danh mục HTML/CSV9.215 ID và hướng dẫn hỏi bot tự nhiên với nguồn344 quest. Chỉ cần full1.0 + patch mới nhất; giữ save/AI/Việt hóa/cấu hình/buff120 phút. Build/publish GitHub và cài main/demo đã qua; giới hạn gameplay được ghi trong QA. Các mốc dưới đây là lịch sử.

## Phát hành mới nhất — 1.0.6 / v0.5.8 (01/12/2026)

Đã gộp v0.5.7–v0.5.8, build/QA trên máy và GitHub thành công. [ZIP tích lũy từ full1.0](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.6-build-6) · [Nội dung và giới hạn QA](docs/RELEASE-SHARE-1.0.6.md) · [Checksum](releases/1.0.6.json) · [Thông báo group](announcements/1.0.6.txt). Sửa bot/taming, bot đóng shop khi vào đội, vật phẩm nhiệm vụ, module và Classic. Giữ Việt hóa/AI/save/cấu hình/buff mặc định120 phút; một patch mới nhất là đủ. Các mốc 1.0.5 và nghiên cứu bên dưới là lịch sử.

> Kho tài liệu tiếng Việt để **theo dõi Living Worlds**, bảo vệ dự án **Việt hóa Lineage II**, thử nghiệm AI bot và chuẩn bị cho việc phát triển tiếp bằng GitHub/Codex.
>
> **Cập nhật tài liệu:** 2026-12-01. **Đây không phải source code chính thức của Living Worlds**, cũng không chứa client game, bản quyền tài nguyên, database hay bản sao save.

## Build patch bằng Codex Cloud

Đã có nguồn Việt hóa/mod và quy trình GitHub Actions dựng patch cộng dồn, tự kiểm tra rồi phát hành ZIP tải trực tiếp. [Tải patch](https://github.com/ronvotri/l2-tgds/releases) · [Hướng dẫn Cloud/build](docs/CLOUD-BUILD.md) · [QA build/phát hành thật](docs/CLOUD-BUILD-QA-2026-11-29.md). Không cần truy cập máy chủ của chủ dự án. Nền hiện tại **1.0.5 / v0.5.6**, đã build/phát hành và kiểm tra lại artifact. Xem [QA/phát hành 1.0.5](docs/RELEASE-SHARE-1.0.5.md).

## Bản chia sẻ hiện tại
- **1.0**: ZIP đầy đủ bất biến, nền Living Worlds v0.4.5.
- **1.0.5 mới nhất**: Living Worlds v0.5.6; sửa bot kẹt chuyển nghề/bãi săn và Dance/Sing trong trận, cập nhật wiki/lệnh hat lai/nhay lai, sửa menu thời lượng buff. Giữ mặc định 120 phút, Việt hóa, AI và cấu hình/save. Map Classic P110 là asset riêng.
- Có **1.0–1.0.4.1 chỉ cài patch 1.0.5**, không cần chuỗi patch trung gian.
- [Nội dung/QA](docs/RELEASE-SHARE-1.0.5.md) · [Metadata/checksum](releases/1.0.5.json) · [Thông báo group](announcements/1.0.5.txt).
- GitHub lưu docs/công cụ/checksum; ZIP game/AI và save phân phối riêng. [Luật nhặt đồ](docs/BOT-LOOT.md).

## Nghiên cứu 01/12/2026 — v0.5.7 và Content Forge Alpha
**[UPSTREAM / chưa tích hợp]** v0.5.7 sửa bot kẹt lv1 khi Beast Collar Taming bật, hồi HP/MP trong town, học skill theo nhóm, giữ Living friend qua restart, quest drop multiplier và Classic/GM Alt+G. Content Forge v1.0.0-alpha là tool tạo nội dung Interlude tùy chọn, một số loại content còn cần core mới chưa merge. [Nghiên cứu/QA](docs/RESEARCH-LW-0.5.7-CONTENT-FORGE.md) · [Update #16](https://github.com/ronvotri/l2-tgds/issues/16) · [Forge #17](https://github.com/ronvotri/l2-tgds/issues/17). Mốc phát hành vẫn **1.0.5 / v0.5.6 build-5**, không đổi metadata/ZIP. Chưa kiểm tra app, gói 0.5.7 hoặc interface Classic.

## Nghiên cứu upstream mới — v0.5.0–v0.5.2 (2026-11-28)
**[UPSTREAM / chưa tích hợp]** Classic protocol 110 (login 12306) song song Interlude, dùng chung account/character; client riêng còn bất ổn. Market sống, offline bot stalls, buy orders (tối đa 5, 48h), raid yếu hơn 25% mặc định, quest/class gear/support mới, KoboldCPP tùy chọn. v0.5.1 sửa Clan trên Classic, v0.5.2 sửa auto shots/DC. Reset Living Population được khuyên nhưng **không bắt buộc**; không tự reset. [Nghiên cứu và QA](docs/RELEASE-LIVING-WORLDS-0.5.0-0.5.2.md) · [Issue #14](https://github.com/ronvotri/l2-tgds/issues/14).
**Ghi chú lịch sử:** nghiên cứu trên đã được tích hợp đến 1.0.4.1 / v0.5.3; xem mốc hiện tại ở trên. Không đổi số bản phát hành hoặc artifact chỉ vì nhận changelog.

## Đọc từ đâu?

| Tài liệu | Nội dung |
|---|---|
| [Living Worlds v0.4.9 — Combat & Interlude rules](docs/RELEASE-LIVING-WORLDS-0.4.9-COMBAT-RULES.md) | Magic Crit ×4, EXP/Party/Raid loot, Clan C5, Seal of Strife, 60+ bugfix Mobius; **đã tích hợp thành 1.0.3; gameplay riêng chưa test** |
| [Hotfix Living Worlds v0.4.7-patch](docs/RELEASE-LIVING-WORLDS-0.4.7-PATCH.md) | Bot theo Party vào Elven Ruins, sửa sai tầng dungeon, bot rời bãi newbie, giới hạn Party theo cấp |
| [Living Worlds v0.4.5](docs/RELEASE-LIVING-WORLDS-0.4.5.md) | Castle tax/manor, Clan Hall auctions/sieges, Noblesse/Olympiad/Hero, dyes/augments, Rates/shops |
| [Living Worlds v0.4.4](docs/RELEASE-LIVING-WORLDS-0.4.4.md) | Seven Signs/Festival, ~50 bãi săn, pet/mount, party matching, cửa hàng bot, grand bosses, sửa memory |
| [Hotfix v0.4.3](docs/RELEASE-LIVING-WORLDS-0.4.3.md) | Sửa bot nhận lời Party, healer cast chậm, quest kẹt, world saves và reset living clan |
| [Lịch sử cập nhật](docs/UPSTREAM-TIMELINE.md) | Tổng hợp bản phát hành Living Worlds v0.2.2 → v0.4.7-patch từ những changelog đã thu thập |
| [Bản đồ hệ thống](docs/FEATURE-MAP.md) | Living Population, Phantom, .alt, Clan, kinh tế, ký ức, Cold Sim, AI Brain |
| [Kế hoạch khởi tạo thế giới](docs/FRESH-WORLD-PLAN.md) | Chơi lại từ level 1 và cùng phát triển với bot; những gì đã có và chưa được xác nhận |
| [Client & Việt hóa](docs/CLIENTS-AND-VIET-HOA.md) | Interlude 737/746, Fermata, Archive client, nguy cơ đối với bản dịch |
| [Quy trình cập nhật an toàn](docs/UPGRADE-RUNBOOK.md) | Backup, so sánh cấu hình/bản dịch, test, rollback |
| [Ollama & hiệu năng](docs/OLLAMA-AND-PERFORMANCE.md) | Chọn model nhanh, phân biệt AI hội thoại và AI chiến thuật, nhiều máy dùng chung |
| [Interlude+ alpha](docs/INTERLUDE-PLUS-ALPHA.md) | Module mở rộng v0.4.6 alpha và các rủi ro tương thích |
| [Checklist kiểm thử & backlog](docs/QA-AND-BACKLOG.md) | P0/P1/P2, bài test cụ thể và mẫu ghi nhận kết quả |
| [Nguồn & quy tắc nghiên cứu](docs/SOURCES-AND-CONTRIBUTING.md) | Phân biệt công bố từ tác giả với kiểm thử thực tế |
| [Bàn giao cho Codex](HANDOFF.md) | Điểm bắt đầu, trạng thái và nguyên tắc tránh làm hỏng bản Việt hóa |

## Mục tiêu dự án

1. Chơi **Lineage II Interlude offline từ level 1** trong thế giới có bot tự săn, lên cấp, quest, party, giao thương và lập clan.
2. Xây dựng cảm giác **cùng tiến triển với cộng đồng bot**, không nhầm việc bot *phát triển độc lập* với cơ chế *đồng bộ cấp độ* (chưa được xác nhận).
3. **Giữ nguyên và phát triển bản Việt hóa**, kể cả khi nâng cấp server hoặc thử client mới.
4. Ưu tiên **phản hồi AI nhanh và server ổn định**, có khả năng kết nối từ nhiều máy LAN.
5. Quản lý các thử nghiệm qua tài liệu, issue, log, checkpoint; không thay đổi server sản xuất nếu chưa có backup và kiểm thử.

## Trạng thái nghiên cứu và kiểm thử

| Hạng mục | Trạng thái ghi nhận |
|---|---|
| Living Worlds | **v0.4.7 [OBSERVED]**: đã gộp Việt hóa 1.0.2, khởi động bản gốc/demo đủ 6 module và AI; chưa chơi thử dungeon trực tiếp. [Báo cáo](docs/RELEASE-SHARE-1.0.2.md). |
| Living Population | Công bố mặc định **500 bot** ở v0.4.2, tạo theo đợt ~3 giờ |
| v0.4.7-patch | Bot theo người chơi vào Elven Ruins, sửa dungeon z/floor; bot rời bãi newbie sớm, Party bot 3/5/7/9 theo level; upstream patch ghi đè **5 config** |
| v0.4.5 mở rộng | Bot Clan quản trị Castle/Clan Hall, Noblesse và Olympiad/Hero, sử dụng dyes/augments; patch thay **module.ini, General.ini, Rates.ini**; `CustomBuyListLoad=False` mặc định |
| v0.4.4 mở rộng | Bot có Party Matching, Seven Signs, Festival, stores thật, pets/mounts và Grand Boss (**on mặc định**); patch thay **Feature.ini + living-population module.ini** |
| Party & Quest v0.4.3 | Bot đồng ý Party sẽ gửi lời mời/đến thật, chữa quest chuyển nghề kẹt; Trade Chat Town Bot bật mặc định trở lại |
| Bot xã hội | Ghi nhớ tối đa 10 người chơi; shout, clan war, alliance đã được công bố |
| AI Brain/Ollama | Tùy chọn, **không bắt buộc để bot săn/lên cấp**; v0.4.2 nêu cải thiện giữ model đã nạp |
| Client Interlude | Nhóm khuyên **protocol 746** thay 737 để tương thích Fermata tốt hơn; không có nghĩa 737 bị vô hiệu hóa |
| Fermata | Đã công bố **patch tương thích ban đầu** với Living Worlds; phải test từng chức năng |
| Interlude+ | **v0.4.6 alpha của module**, không phải phiên bản server Living Worlds; client pack chỉ nhắm Archive Client |
| Server Việt hóa của người dùng | [OBSERVED] đã kiểm kê, sao lưu SQL và giữ lớp Việt hóa riêng cục bộ; repo chỉ lưu manifest phát hành sạch và QA, không chứa save hay game binaries. |
| Chạy thử thực tế | [OBSERVED] 927 Java scripts biên dịch; server/AI/module startup, giữ save/config, cài lặp và rollback đã kiểm tra. [Báo cáo 1.0.2](docs/RELEASE-SHARE-1.0.2.md). |

## Quản lý công việc qua GitHub Issues

| Ưu tiên | Việc | Issue |
|---|---|---|
| P0 | Kiểm kê file Việt hóa và backup có thể khôi phục | [#1](https://github.com/ronvotri/l2-tgds/issues/1) |
| P1 | Đo bot cùng phát triển trong thế giới mới từ level 1 | [#2](https://github.com/ronvotri/l2-tgds/issues/2) |
| P1 | So sánh client 737/746/Fermata và tiếng Việt | [#3](https://github.com/ronvotri/l2-tgds/issues/3) |
| P1 | Benchmark Ollama 12B/4B và nhiều máy | [#4](https://github.com/ronvotri/l2-tgds/issues/4) |
| P2 | Thử Interlude+ alpha trên staging | [#5](https://github.com/ronvotri/l2-tgds/issues/5) |
| P1 | Kiểm chứng hotfix v0.4.3, Party/Quest/Reset Clan/Save | [#6](https://github.com/ronvotri/l2-tgds/issues/6) |
| P1 | Kiểm chứng v0.4.4: Seven Signs, Party Matching, bot stores, Grand Boss, memory | [#7](https://github.com/ronvotri/l2-tgds/issues/7) |
| P1 | Kiểm chứng v0.4.5: Castle, Clan Hall, Olympiad, Manor, Rates & CustomBuyList | [#8](https://github.com/ronvotri/l2-tgds/issues/8) |
| P1 | v0.4.7-patch: dungeon, newbie, Party caps, chuẩn bị patch Việt hóa cộng dồn | [#10](https://github.com/ronvotri/l2-tgds/issues/10) |
| P1 | **v0.4.9**: combat Interlude/EXP/drop, Mobius fixes và Player.ini | [#12](https://github.com/ronvotri/l2-tgds/issues/12) |

**Cho Codex và các phiên làm việc sau:** đọc [AGENTS.md](AGENTS.md) và [HANDOFF.md](HANDOFF.md) trước khi sửa bất cứ thứ gì. Có sẵn mẫu Issue cho [changelog](.github/ISSUE_TEMPLATE/release-research.md) và [QA/bug](.github/ISSUE_TEMPLATE/test-report.md).

## Nguyên tắc an toàn

- **Không đưa lên GitHub công khai** mật khẩu, token, địa chỉ IP công khai cá nhân, database người chơi, log chứa thông tin riêng tư, client/asset có bản quyền.
- Phân biệt: **[UPSTREAM]** tác giả công bố; **[OBSERVED]** đã test có log; **[PLAN]** đề xuất; **[UNKNOWN]** chưa được xác minh.
- Mọi lần cập nhật phải có bản sao server, database, bản Việt hóa và danh sách file tùy chỉnh; tuyệt đối không chép đè cấu hình cũ lên cấu hình mới một cách mù quáng.
- Giữ client Interlude gốc hoạt động song song khi thử Fermata hoặc Interlude+.
- Không nhầm bản Việt hóa với bản mod AI, và không nhầm **Interlude+ v0.4.6** với bản **Living Worlds v0.4.6**.

## Nguồn tham khảo

- [Living Worlds](https://livingworlds.pages.dev/) · [Thư mục module](https://livingworlds.pages.dev/modules)
- [Kênh Discord thông báo đã được chia sẻ](https://discord.com/channels/1528476427979067524/1528476428587237499)
- [Fermata](https://fermata.gg/) · [L2 Mod Manager](https://github.com/BeardBear33/L2-Mod-Manager/releases)
- [Niên biểu nguồn và giới hạn xác minh](docs/SOURCES-AND-CONTRIBUTING.md)

---
**Ghi chú:** Repo này hiện ưu tiên làm **sổ tay nghiên cứu**. Muốn tích hợp kỹ thuật về sau, hãy kiểm kê phiên bản, file hiện có, quyền sử dụng và chụp backup trước khi triển khai.


---

## Nghiên cứu bổ sung từ GitHub trước lượt cập nhật này

# L2-TGDS · Lineage II Living Worlds — Sổ tay nghiên cứu & phát triển

> Kho tài liệu tiếng Việt để **theo dõi Living Worlds**, bảo vệ dự án **Việt hóa Lineage II**, thử nghiệm AI bot và chuẩn bị cho việc phát triển tiếp bằng GitHub/Codex.
>
> **Cập nhật tài liệu:** 2026-11-21. **Đây không phải source code chính thức của Living Worlds**, cũng không chứa client game, bản quyền tài nguyên, database hay bản sao save.

## Bản chia sẻ hiện tại
- **1.0:** bản đầy đủ đã chia sẻ, nền Living Worlds v0.4.5; giữ nguyên làm mốc.
- **1.0.2 mới nhất:** patch cộng dồn lên Living Worlds v0.4.7, đã kiểm tra ngày 2026-11-15; gồm sửa lỗi của 1.0.1.
- **1.0.1:** giữ nguyên ZIP/checksum đã phát hành.
- **Từ nay: cài 1.0 + patch mới nhất**, không cần cài lần lượt các patch trung gian. Ai đã cập nhật 1.0.x cũng dùng cùng patch mới nhất khi được hỗ trợ.
- [Nội dung và kiểm thử 1.0.2](docs/RELEASE-SHARE-1.0.2.md) · [Patch cộng dồn](docs/SHARE-RELEASES.md) · [Thông báo group](announcements/1.0.2.txt).
- Repo lưu tài liệu, checksum và báo cáo sạch; ZIP game/AI và patch chứa tài nguyên game được phân phối riêng, không nằm trong Git.

## Đọc từ đâu?

| Tài liệu | Nội dung |
|---|---|
| [Living Worlds v0.4.10 — trích changelog](docs/RELEASE-LIVING-WORLDS-0.4.10-PARTIAL.md) | Community Board ẩn nút, Clan cooldown, launcher Modules chia nhóm, patch tự backup và giữ config |
| [Living Worlds v0.4.9 — Combat & Interlude rules](docs/RELEASE-LIVING-WORLDS-0.4.9-COMBAT-RULES.md) | Magic Crit ×4, EXP/Party/Raid loot, Clan C5, Seal of Strife, 60+ bugfix Mobius; **v0.4.9 theo xác nhận người dùng, chưa tích hợp vào patch 1.0.2** |
| [Hotfix Living Worlds v0.4.7-patch](docs/RELEASE-LIVING-WORLDS-0.4.7-PATCH.md) | Bot theo Party vào Elven Ruins, sửa sai tầng dungeon, bot rời bãi newbie, giới hạn Party theo cấp |
| [Living Worlds v0.4.5](docs/RELEASE-LIVING-WORLDS-0.4.5.md) | Castle tax/manor, Clan Hall auctions/sieges, Noblesse/Olympiad/Hero, dyes/augments, Rates/shops |
| [Living Worlds v0.4.4](docs/RELEASE-LIVING-WORLDS-0.4.4.md) | Seven Signs/Festival, ~50 bãi săn, pet/mount, party matching, cửa hàng bot, grand bosses, sửa memory |
| [Hotfix v0.4.3](docs/RELEASE-LIVING-WORLDS-0.4.3.md) | Sửa bot nhận lời Party, healer cast chậm, quest kẹt, world saves và reset living clan |
| [Lịch sử cập nhật](docs/UPSTREAM-TIMELINE.md) | Tổng hợp bản phát hành Living Worlds v0.2.2 → v0.4.7-patch từ những changelog đã thu thập |
| [Bản đồ hệ thống](docs/FEATURE-MAP.md) | Living Population, Phantom, .alt, Clan, kinh tế, ký ức, Cold Sim, AI Brain |
| [Kế hoạch khởi tạo thế giới](docs/FRESH-WORLD-PLAN.md) | Chơi lại từ level 1 và cùng phát triển với bot; những gì đã có và chưa được xác nhận |
| [Client & Việt hóa](docs/CLIENTS-AND-VIET-HOA.md) | Interlude 737/746, Fermata, Archive client, nguy cơ đối với bản dịch |
| [Quy trình cập nhật an toàn](docs/UPGRADE-RUNBOOK.md) | Backup, so sánh cấu hình/bản dịch, test, rollback |
| [Ollama & hiệu năng](docs/OLLAMA-AND-PERFORMANCE.md) | Chọn model nhanh, phân biệt AI hội thoại và AI chiến thuật, nhiều máy dùng chung |
| [Interlude+ alpha](docs/INTERLUDE-PLUS-ALPHA.md) | Module mở rộng v0.4.6 alpha và các rủi ro tương thích |
| [Checklist kiểm thử & backlog](docs/QA-AND-BACKLOG.md) | P0/P1/P2, bài test cụ thể và mẫu ghi nhận kết quả |
| [Nguồn & quy tắc nghiên cứu](docs/SOURCES-AND-CONTRIBUTING.md) | Phân biệt công bố từ tác giả với kiểm thử thực tế |
| [Bàn giao cho Codex](HANDOFF.md) | Điểm bắt đầu, trạng thái và nguyên tắc tránh làm hỏng bản Việt hóa |

## Mục tiêu dự án

1. Chơi **Lineage II Interlude offline từ level 1** trong thế giới có bot tự săn, lên cấp, quest, party, giao thương và lập clan.
2. Xây dựng cảm giác **cùng tiến triển với cộng đồng bot**, không nhầm việc bot *phát triển độc lập* với cơ chế *đồng bộ cấp độ* (chưa được xác nhận).
3. **Giữ nguyên và phát triển bản Việt hóa**, kể cả khi nâng cấp server hoặc thử client mới.
4. Ưu tiên **phản hồi AI nhanh và server ổn định**, có khả năng kết nối từ nhiều máy LAN.
5. Quản lý các thử nghiệm qua tài liệu, issue, log, checkpoint; không thay đổi server sản xuất nếu chưa có backup và kiểm thử.

## Trạng thái nghiên cứu và kiểm thử

| Hạng mục | Trạng thái ghi nhận |
|---|---|
| Living Worlds | **v0.4.7 [OBSERVED]**: đã gộp Việt hóa 1.0.2, khởi động bản gốc/demo đủ 6 module và AI; chưa chơi thử dungeon trực tiếp. [Báo cáo](docs/RELEASE-SHARE-1.0.2.md). |
| Living Population | Công bố mặc định **500 bot** ở v0.4.2, tạo theo đợt ~3 giờ |
| v0.4.7-patch | Bot theo người chơi vào Elven Ruins, sửa dungeon z/floor; bot rời bãi newbie sớm, Party bot 3/5/7/9 theo level; upstream patch ghi đè **5 config** |
| v0.4.5 mở rộng | Bot Clan quản trị Castle/Clan Hall, Noblesse và Olympiad/Hero, sử dụng dyes/augments; patch thay **module.ini, General.ini, Rates.ini**; `CustomBuyListLoad=False` mặc định |
| v0.4.4 mở rộng | Bot có Party Matching, Seven Signs, Festival, stores thật, pets/mounts và Grand Boss (**on mặc định**); patch thay **Feature.ini + living-population module.ini** |
| Party & Quest v0.4.3 | Bot đồng ý Party sẽ gửi lời mời/đến thật, chữa quest chuyển nghề kẹt; Trade Chat Town Bot bật mặc định trở lại |
| Bot xã hội | Ghi nhớ tối đa 10 người chơi; shout, clan war, alliance đã được công bố |
| AI Brain/Ollama | Tùy chọn, **không bắt buộc để bot săn/lên cấp**; v0.4.2 nêu cải thiện giữ model đã nạp |
| Client Interlude | Nhóm khuyên **protocol 746** thay 737 để tương thích Fermata tốt hơn; không có nghĩa 737 bị vô hiệu hóa |
| Fermata | Đã công bố **patch tương thích ban đầu** với Living Worlds; phải test từng chức năng |
| Interlude+ | **v0.4.6 alpha của module**, không phải phiên bản server Living Worlds; client pack chỉ nhắm Archive Client |
| Server Việt hóa của người dùng | [OBSERVED] đã kiểm kê, sao lưu SQL và giữ lớp Việt hóa riêng cục bộ; repo chỉ lưu manifest phát hành sạch và QA, không chứa save hay game binaries. |
| Chạy thử thực tế | [OBSERVED] 927 Java scripts biên dịch; server/AI/module startup, giữ save/config, cài lặp và rollback đã kiểm tra. [Báo cáo 1.0.2](docs/RELEASE-SHARE-1.0.2.md). |

## Quản lý công việc qua GitHub Issues

| Ưu tiên | Việc | Issue |
|---|---|---|
| P0 | Kiểm kê file Việt hóa và backup có thể khôi phục | [#1](https://github.com/ronvotri/l2-tgds/issues/1) |
| P1 | Đo bot cùng phát triển trong thế giới mới từ level 1 | [#2](https://github.com/ronvotri/l2-tgds/issues/2) |
| P1 | So sánh client 737/746/Fermata và tiếng Việt | [#3](https://github.com/ronvotri/l2-tgds/issues/3) |
| P1 | Benchmark Ollama 12B/4B và nhiều máy | [#4](https://github.com/ronvotri/l2-tgds/issues/4) |
| P2 | Thử Interlude+ alpha trên staging | [#5](https://github.com/ronvotri/l2-tgds/issues/5) |
| P1 | Kiểm chứng hotfix v0.4.3, Party/Quest/Reset Clan/Save | [#6](https://github.com/ronvotri/l2-tgds/issues/6) |
| P1 | Kiểm chứng v0.4.4: Seven Signs, Party Matching, bot stores, Grand Boss, memory | [#7](https://github.com/ronvotri/l2-tgds/issues/7) |
| P1 | Kiểm chứng v0.4.5: Castle, Clan Hall, Olympiad, Manor, Rates & CustomBuyList | [#8](https://github.com/ronvotri/l2-tgds/issues/8) |
| P1 | v0.4.7-patch: dungeon, newbie, Party caps, chuẩn bị patch Việt hóa cộng dồn | [#10](https://github.com/ronvotri/l2-tgds/issues/10) |
| P1 | **v0.4.9**: combat Interlude/EXP/drop, Mobius fixes và Player.ini | [#12](https://github.com/ronvotri/l2-tgds/issues/12) |
| P0/P1 | **v0.4.10**: kiểm tra config backup/merge, UI Community Board, launcher mới | [#13](https://github.com/ronvotri/l2-tgds/issues/13) |

**Cho Codex và các phiên làm việc sau:** đọc [AGENTS.md](AGENTS.md) và [HANDOFF.md](HANDOFF.md) trước khi sửa bất cứ thứ gì. Có sẵn mẫu Issue cho [changelog](.github/ISSUE_TEMPLATE/release-research.md) và [QA/bug](.github/ISSUE_TEMPLATE/test-report.md).

## Nguyên tắc an toàn

- **Không đưa lên GitHub công khai** mật khẩu, token, địa chỉ IP công khai cá nhân, database người chơi, log chứa thông tin riêng tư, client/asset có bản quyền.
- Phân biệt: **[UPSTREAM]** tác giả công bố; **[OBSERVED]** đã test có log; **[PLAN]** đề xuất; **[UNKNOWN]** chưa được xác minh.
- Mọi lần cập nhật phải có bản sao server, database, bản Việt hóa và danh sách file tùy chỉnh; tuyệt đối không chép đè cấu hình cũ lên cấu hình mới một cách mù quáng.
- Giữ client Interlude gốc hoạt động song song khi thử Fermata hoặc Interlude+.
- Không nhầm bản Việt hóa với bản mod AI, và không nhầm **Interlude+ v0.4.6** với bản **Living Worlds v0.4.6**.

## Nguồn tham khảo

- [Living Worlds](https://livingworlds.pages.dev/) · [Thư mục module](https://livingworlds.pages.dev/modules)
- [Kênh Discord thông báo đã được chia sẻ](https://discord.com/channels/1528476427979067524/1528476428587237499)
- [Fermata](https://fermata.gg/) · [L2 Mod Manager](https://github.com/BeardBear33/L2-Mod-Manager/releases)
- [Niên biểu nguồn và giới hạn xác minh](docs/SOURCES-AND-CONTRIBUTING.md)

---
**Ghi chú:** Repo này hiện ưu tiên làm **sổ tay nghiên cứu**. Muốn tích hợp kỹ thuật về sau, hãy kiểm kê phiên bản, file hiện có, quyền sử dụng và chụp backup trước khi triển khai.



## Bổ sung đã cài cục bộ — 1.0.34 (29/11 đồng bộ GitHub)
Hướng dẫn và bot chỉ lệnh đã cài main/demo, chính thức 1.0.34 theo yêu cầu chủ dự án ngày 24/11; nền vẫn v0.4.10. Có 24 trang, 27 chủ đề và 89 alias, QA 996 ca API/nhận diện, Java/HTML và ZIP/preflight qua; chưa chơi thử client. Xem [release notes](docs/RELEASE-SHARE-1.0.34.md). Không cần bật/tắt wiki, phân loại từng tin nhắn. Giữ các chính sách/nghiên cứu 0.5.x ở trên; cập nhật game đang được chuẩn bị riêng, chưa coi đã cài.


## Đã cài và phát hành 1.0.4 / v0.5.2 — 29/11/2026
[OBSERVED] 1.0.4 là bản sau 1.0.34 theo yêu cầu chủ dự án. Cả main/demo lên v0.5.2, đủ 6 module, 928 script compile; 23 ca native loot, installer nâng/cài lặp/rollback và UI qua. Sửa tên Warlock, rà 9 trang/89 class GM không thiếu/trùng ID; cập nhật wiki/lệnh focus boss, dance/sing và đơn thu mua. Giữ Interlude, Ollama/gemma3:12b, tiến trình/cấu hình, không reset population. Chưa chơi thử client/Classic hoặc toàn bộ giao dịch Market/economy soak. [Chi tiết/QA](docs/RELEASE-SHARE-1.0.4.md). Checkpoint này supersede trạng thái pending upstream ở phần lịch sử. Không so thứ tự 1.0.4 và 1.0.34 theo từng phần số; dùng danh sách release hỗ trợ.

