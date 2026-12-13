# AGENTS.md — Instructions for Codex / assistants

## 1.3 / v0.5.21 — 13/12/2026

[Patch tích lũy từ 1.0](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.3-build-21) · [Log đầy đủ](releases/LOG-1.3.txt) · [Kiểm thử](docs/RELEASE-SHARE-1.3.md) · [GitHub Actions](https://github.com/ronvotri/l2-tgds/actions/runs/49122063609).

Bản 1.3 gộp máy chủ v0.5.20 và v0.5.21. Bot nhận quà, mặc đồ theo yêu cầu và tham chiến theo bang. GM gõ `//vis` một lần để lưu lựa chọn hiện hình theo nhân vật. Bot thường không nhận quyền GM dùng chung. Cài thẳng patch 1.3 lên bản đầy đủ 1.0 hoặc bản đã cập nhật. Đã đối chiếu SHA-256 và kích thước ZIP với GitHub, sao lưu và kiểm tra dữ liệu bản chính cùng bản demo.

## 1.2 / v0.5.19 — 11/12/2026

[Patch tích lũy](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.2-build-19) · [Log đầy đủ](releases/LOG-1.2.txt) · [QA và phạm vi](docs/RELEASE-SHARE-1.2.md). Build19/run48612807552 đã build/publish thành công từ `2c1f39d759f3b9f4000de02c29c7f03b3ca4a3fd`; asset GitHub khớp digest/size ZIP local, không tải lại ZIP. 644 payload, SHA256 `5627d6a45ba7e2f45ff405e663db7cfeecd9705b238da7f54f88c0b94186311e`. Gộp .16–.19, giữ các sửa1.1 và save/config/model/buff120; Recorder tắt mặc định. Rebase97 trang Việt, UI/module và165 native core entries; nhặt hộ giữ ModuleLoot deny, AI grounding dùng trang Việt thực giao. Native loot25, update26, recorder10, buff9, Saga31/527, shots150+50 cast, Subclass8/62/2, custom bot93, party death5 đều qua. Main861 protected hashes và441 tệp save, demo437 tệp save giữ nguyên qua backup/cài; nguồn riêng v0.5.19-vi. Cả hai vẫn đóng như trước lượt cài. Windows full compile/CMD/PS5.1/installer/cap95-vs-custom/rollback qua. Không coi đây là client gameplay/soak hoặc xác nhận ca bless/Subclass người báo đã hết. Một full1.0 + một patch1.2; các ZIP/hash cũ giữ nguyên.

## Luật bắt buộc về log phát hành — yêu cầu chủ dự án 06/12/2026

- Log phải rõ ràng, đủ nội dung người chơi cần biết; không chỉ liệt kê vài lỗi vừa sửa rồi bỏ qua các tính năng của bản gốc đã gộp.
- Trước khi viết, đối chiếu changelog của tất cả phiên bản upstream nằm trong gói. Nêu đúng phiên bản gốc và nhóm các thay đổi đáng kể theo chức năng: bot/AI, chế tạo/giao dịch, chiến đấu/vật phẩm, thế giới/NPC, giao diện/cấu hình và các mục liên quan khác.
- Chỉ đưa vào log những tính năng đã tích hợp và những sửa lỗi đã thực hiện trong gói phát hành; phân biệt tính năng từ bản gốc với sửa riêng của bản Việt hóa khi cần. Không suy ra một lỗi đã hết chỉ vì build hoặc kiểm tra tự động qua.
- Mỗi mục giải thích cụ thể người chơi được thêm gì hoặc hành vi nào thay đổi. Với tính năng cần thao tác, thêm lệnh, ví dụ hoặc vị trí thiết lập phù hợp; tránh ghi chung chung như “nhiều cải tiến”, “sửa nhiều lỗi”.
- Theo yêu cầu chủ dự án, log cho người chơi không cần phần “chưa đưa vào” hoặc danh sách “lỗi chưa xác nhận”. Các tình trạng đó được theo dõi trong tài liệu QA/handoff kỹ thuật, không bắt buộc chèn vào log phát hành.
- Có thể viết bản thông báo Discord ngắn, nhưng phải có log đầy đủ đi kèm; bản ngắn không thay thế log đầy đủ. Dùng [log 1.1](releases/LOG-1.1.txt) làm ví dụ về mức độ chi tiết của các tính năng, không sao chép các mục ngoài phạm vi log mà chủ dự án đã bỏ yêu cầu.
- Giữ nội dung tính năng/sửa lỗi nhất quán giữa ghi chú GitHub Release, tài liệu phát hành và tệp LOG giao cho người chơi. Sửa câu chữ của log không phải lý do để đổi số bản hoặc dựng lại ZIP đã phát hành.

## 1.1 / v0.5.15 — 06/12/2026

[Patch tích lũy](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.1-build-15) · [Chi tiết và giới hạn](docs/RELEASE-SHARE-1.1.md). Windows Actions build15/run47595882439 đã build/publish thành công từ `7395a43ffdcbbf9a137a3e64e0d53c2613b4d551`; asset GitHub khớp ZIP local qua digest/size, không tải lại ZIP. 387 payload, SHA256 `39b8e39815b3ebe204035316e8a0ce62543f12187811c5ad7c12510783a5d32f`. Sửa custom bot `$cls`, bố cục form, bridge404 missing queue, giữ bot chết trong party online chờ hồi sinh; Việt hóa fallback. Native93 thiết kế/4 bộ học buff, party death5, Saga31/527, shot150 +50 cast, Subclass8 +62 lớp/2 HTML packet flows đều qua. Gemma3:12b thật trả PARTY/ASSIST tags trong bộ nhớ tạm; chưa kiểm tra client thật. Main601 protected hashes và441 tệp save giữ nguyên; demo437 tệp save giữ nguyên, đã sao lưu và cài1.1, cả hai vẫn đóng như trước lượt cài. Separate source v0.5.15-vi. Một full1.0 + một patch1.1; giữ AI/config/GM/buff120. Không khẳng định đã sửa báo cáo bless/Subclass, không reset world/quest hoặc tự chạy raid SQL. Classic client và launcher riêng chưa tích hợp.

## 1.0.9 / v0.5.13 — 05/12/2026

[Patch tích lũy](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.9-build-12) · [QA và giới hạn](docs/RELEASE-SHARE-1.0.9.md). GitHub Actions build12 đã build/publish thành công từ `b145e68d64b6bcb11dd9a13a086e9e4458631c4f`; digest/size asset khớp ZIP local, không tải lại ZIP để kiểm tra. 340 payload, SHA256 `34c28d232a6c472f1d5f58c8c3b7c07ffc0805b62f38244ef66fa16c7fed212b`. Một full1.0 + một patch mới nhất; giữ save, Việt hóa, AI gemma3:12b, cấu hình riêng và buff120 phút. Upstream công bố69 sửa trên68 quest; không khẳng định đã tự chơi hết. Native31 Saga/527 ca, shot15 tổ hợp/150 vòng, Subclass8 ca; chưa tái hiện lỗi auto BSS hoặc lỗi Subclass của người báo. Không bỏ điều kiện solo/quest, không phát item. AI sửa lệch cổng Ollama, tự bật binary đã cài khi phù hợp và đồng bộ address helper cũ của main.18 ca endpoint/startup và6 kênh Flask với model giả. Main556 protected hashes và demo505 khớp;437 save files mỗi bản giữ nguyên trong lượt cập nhật offline, demo giữ437 qua delta AI cuối. Main hiện chạy lại nên không so hash DB đang hoạt động với mốc offline. Classic client mới chưa cung cấp; gameplay đầy đủ/AI chat bằng model trong game/soak chưa kiểm thử.

## 1.0.8.1 — Saga encounter recovery / 04-12-2026

[Release build11](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.8.1-build-11) · [Chi tiết](docs/RELEASE-SHARE-1.0.8.1.md). Owner chose1.0.8.1. Shared AbstractSagaQuest recovers stale persisted flags when ephemeral NPCs are gone: guardian/Iron, Halisha, final pair. Preserve live ally/reward stage, ownership and native progression; no item grants or quest reset.31 Sagas/403 native cases pass;2232 Vietnamese dialogue pages have identical actions/no missing pages. Prior253 payloads byte-identical,254 total.159 fixture guards. Local compile/CMD/PS5.1/installer rollback/native6/loot23/buff9 pass; main471 protected hashes and437 save files each main/demo unchanged after backups. Keep frozen1.0/full cumulative policy and old1.0.8 artifact immutable. Source version remainsv0.5.12; no Classic/client/config/AI changes. Actions47185810415 build/publish succeeded; published asset size/digest matches local ZIP. Client full quest playthrough untested.


## 1.0.8 / v0.5.12 — 03/12/2026

[Release build10](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.8-build-10) · [Chi tiết/QA](docs/RELEASE-SHARE-1.0.8.md). Gộp4 tệp native,26 mục core,3613 mục sau gộp;253 payload. Dark/light field fix giữ lớp dịch và menu buff. Native SupportBand API giữ default khi chưa có module dùng; không thêm slider/lệnh người chơi. Giữ GM UTF8 BOM/PS5.1 gate, AI/wiki/quest/catalog/camp-pull/craft, cấu hình và buff120 phút. Main/demo đã cài qua backup, mỗi bản437 tệp save không đổi hash; main470 protected hashes đúng. Local ZIP/QA/native/real CMD+PS5.1/browser save/theme qua. Classic client assets mới chưa cung cấp, không áp P110 vào Interlude. Actions47091710101 build/publish thành công; asset GitHub khớp checksum ZIP local. Cumulative full1.0 + một ZIP; lịch sử dưới đây giữ nguyên.


## Current1.0.7 GM fix — gm-powershell51-utf8bom-20261202
Build9/run46889550298 passed+published. Owner's screenshot was reproduced exactly with Windows PowerShell5.1 ParseFile on build8 GM.ps1: UTF8 BOM was lost when the catalog button was added. Restore BOM; only3 payload bytes differ,252 other files unchanged. Never strip BOM from non-ASCII PS1 executed by powershell.exe. tools/test_powershell_ui.py now gates actual ZIP syntax (9 PS1) plus hidden WinForms GM handlers, enable/disable/no-op, backup/custom setting, help/catalog targets. Dialogs/external opens are mocked; no real General.ini or save changed in tests. Builder independently rejects nonASCII PS1 without BOM. Main/demo and separate source corrected with protected hashes/backups; rights/settings remain unchanged. ZIP source/current checksum in releases/latest.json; build8 history preserved (including renamed1.0.7.1 duplicate on E:). Do not issue a micro-patch or require reset/admin-mode/Windows locale changes. Explain this was packaging regression, not user error. See release notes. Old checkpoints below are history.

## Current 1.0.7 now includes v0.5.11 — 02/12/2026
Owner explicitly kept1.0.7 and requested merging v0.5.11. Current revision living-worlds-0511-vi-20261202; build8/run46879848066 passed+published. Metadata/latest points at actual build8 digest; build7/v0.5.10 preserved immutable in releases/builds and E: history, marked prerelease on GitHub with link to new ZIP. Do not require a micro-patch.85 reviewed core entries,3607 total;253 payload files,246 unchanged. Added native craft guide/wiki and fixed tradeReply preserving literal trade so craft collection reaches native handler; retain chot di→deal for older trades.928 compile/native6 modules/loot23/buff9/8CMD/installer+rollback passed. Main/demo updated from1.0.7 build7 with backups;437 save files each unchanged. Config/item/quest/catalog/buff120 unchanged, no redundant browser rerun. No actual craft transaction/Classic augmentation/live AI inference tested. See docs/RELEASE-SHARE-1.0.7.md. Prior v0.5.10 checkpoint below is historical.

## Checkpoint 02/12/2026 — 1.0.7 / v0.5.10
Owner approved1.0.7 (v0.5.9+v0.5.10). See docs/RELEASE-SHARE-1.0.7.md and actual releases/latest.json. Preserve cumulative1.0 policy and all old artifacts.253 recipes/core3605; native198 new/changed plus1 removed class reviewed. Item catalog generated from native+fixture XML (9215), quest grounding344 quests/9449 dialogue pages, no inferred event order or player quest state. Keep generated recipes (catalog/questindex) and rebuild on actual input changes; do not dump native binaries into Git. Legacy Vietnamese brain intentionally remains: LIVINGTRADE was ported into it with per-conversation locking; preserve social/news/wiki and fixed-price/item facts. Main/demo installed with offline backups;437 save files each unchanged, main470 protected hashes, AI bridges5000/15444. Local QA/Edge/API/native passed; Actions46873382804 rebuild/publish outcome is recorded in release metadata. Gameplay/Classic/full quest flows/live AI inference/long soak not run. Camp/pull DOES exist natively (PhantomPartyCommands/PhantomPartyMovement): party camp, directed bot/whisper pull1–3, stop pull, break camp; support refuses. Do not repeat earlier mistaken statement that it has no native lure. Vietnamese aliases/docs and model-free help tests cover this. Export local ZIP to E:\L2-Phat-Hanh, compare GitHub digest without downloading again.

## Checkpoint 01/12/2026 — 1.0.6 / v0.5.8
Owner confirmed share version1.0.6. Read docs/RELEASE-SHARE-1.0.6.md and releases/latest.json for actual publication. Merged v0.5.7+v0.5.8 from reviewed official patch, 237 cumulative recipes, 125 changed native core entries, 3545 reviewed entries. Local build/928 scripts/8 real cmd.exe ZIP cases/native6 modules/loot23/buff9/Edge menu+save passed. Main/demo installed with verified offline world backups;437 save files each unchanged. Preserve AI bridges main5000/demo15444, 120-minute defaults, all prior hash/INI history. No live client/soak/new taming or full quest playthrough. Export locally to E:\L2-Phat-Hanh then compare GitHub asset digest with the same local ZIP; do not download an already available artifact merely to check it. Current workflow run46648728239; wait for build+publish and record actual asset metadata. Older checkpoints below are historical.

## Current cloud build entry point — 30/11/2026
Owner correction: distribute ONE full cumulative ZIP from 1.0, including installer-only fixes; do not require or present a separate micro-patch. 1.0.5 was reissued as build-5 for ASCII/CRLF BAT, with real cmd.exe ZIP tests. Preserve broken build-4 as history; current checksum in releases/1.0.5.json.
Update 30/11/2026: owner authorized **1.0.5 / v0.5.6**. See docs/RELEASE-SHARE-1.0.5.md, source lock and actual build/release reports. Keep the World buffduration-menu fix; retain 120-minute defaults, original + Cloud-core compatibility hashes and INI snapshots. Classic P110 map ZIP is a separate release asset, never applied to Interlude automatically. Preserve baseline1.0 and every previous published checksum. Build/native verification is not Classic gameplay or a level-50 progression soak.
Read [docs/CLOUD-BUILD.md](docs/CLOUD-BUILD.md) first for build/update work. Canonical current published checkpoint: **1.0.5 / Living Worlds v0.5.6**, workflow build + publish succeeded; metadata/checksums in releases/1.0.5.json. Preserve old published hashes, including 1.0.4.1 original, Cloud rebuild and menu-fix variants. Older "latest", pending publication and documentation-first statements below are historical. Cloud builds no longer require installed E: files: use `build/`, `tools/` and `.github/workflows/build-update.yml`. Preserve cumulative 1.0 policy and frozen prior artifacts. Never treat compressed baseline/compile fixtures as delivered payload: update recipes explicitly. Native fixture guards, text context checks and core reference are release gates; review upstream changes before refreshing them. Do not bypass gates merely to make CI green. Run Windows Actions through artifact completion and return its download link; distinguish compile/native smoke from client gameplay. See the guide for version/INI history, source-only storage, model-free AI tests and publication.

## Nghiên cứu trước tích hợp — v0.5.0–v0.5.2 (lịch sử 28/11/2026)
Read [docs/RELEASE-LIVING-WORLDS-0.5.0-0.5.2.md](docs/RELEASE-LIVING-WORLDS-0.5.0-0.5.2.md) and [Issue #14](https://github.com/ronvotri/l2-tgds/issues/14) before any migration. Not integrated. Historical metadata at research time was 1.0.33 / v0.4.10; current checkpoint below is 1.0.4 / v0.5.2. Verify full/hotfix payloads and rebuild both server JARs with existing mods; retest loot OFF/ON against new economy, preserve Raid Curse/GM/locale/AI. Classic protocol 110 is optional, separate and unstable; retain Interlude, never copy system files across protocols. Population reset is recommended upstream but optional; never reset production or player worlds by default. Keep Ollama/gemma3:12b by default; KoboldCPP is optional. Do not change release metadata until actual build/QA.


## Latest verified release — 1.0.33 / Living Worlds v0.4.10
[OBSERVED 2026-11-21] Main/demo installed, startup 6 modules clean, 928 scripts compile, native loot 23 cases, HTML fallback and config UI pass; cumulative installer 1.0–1.0.32 plus rollback tested. Preserve immutable baseline and previous patches. See [docs/RELEASE-SHARE-1.0.33.md](docs/RELEASE-SHARE-1.0.33.md). Live gameplay/soak not run; AI wiki not exhaustive.


## Mission
Maintain this Vietnamese research-and-handoff repository about Lineage II Living Worlds, the owner's Vietnamese localization, AI bots, and client/mod compatibility. **Documentation-first** until actual server/client files and a safe test environment are provided.

## Non-negotiable rules
1. **Do not invent installed versions, code paths or tested results.** Clearly mark [UPSTREAM], [OBSERVED], [PLAN], [UNKNOWN], [ALPHA].
2. Never mutate or reset a production server, save, character database or translation files without an independently verified backup and rollback path.
3. Read `README.md`, `HANDOFF.md`, `docs/SOURCES-AND-CONTRIBUTING.md` and relevant `docs/QA-AND-BACKLOG.md` sections before coding.
4. **Separate version lines**: Living Worlds v0.4.2, Interlude+ v0.4.6 alpha, client protocol 737/746, Fermata and Mod Manager are different projects/version schemes.
5. Do not overwrite `FakePlayers.ini` or living-population `module.ini` with an old file; merge changed settings against new defaults. Never bulk-copy Interlude 737 `system` into 746.
6. Do not commit copyrighted client/server binaries, save databases, credentials, API keys, personal logs, external IPs or user data. Sanitize diagnostics.
7. Prefer staged, reversible changes and a concrete test plan. Maintain source citations/links in documentation.

## Workflow for future work
- Inspect repository and any user-provided backup or code first.
- Identify baseline server build, client protocol, module version and scope of Vietnamese translation.
- Create an issue/branch for a scoped change; record proposed files and risk.
- Implement only after identifying actual code/file format; avoid assumptions about private source files.
- Test in staging, preserve logs/metrics, add [OBSERVED] findings and update handoff + backlog.
- When work is incomplete, state blockers explicitly and leave a reproducible checkpoint.

## Current priorities
- [Issue #1](https://github.com/ronvotri/l2-tgds/issues/1): translation file manifest and verified backup.
- [Issue #2](https://github.com/ronvotri/l2-tgds/issues/2): fresh-world / level-progression benchmark.
- [Issue #3](https://github.com/ronvotri/l2-tgds/issues/3): 737/746/Fermata client compatibility.
- [Issue #4](https://github.com/ronvotri/l2-tgds/issues/4): Ollama latency/VRAM benchmark.
- [Issue #5](https://github.com/ronvotri/l2-tgds/issues/5): Interlude+ alpha sandbox evaluation.

## Definition of done
User-visible artifact or commit; docs reflect actual changes; no lost translations; build/version/log recorded; rollback known. **Writing a plan is not equivalent to modifying the game.**

## Share release policy (owner confirmed 2026-11-14)
- The full Vietnamese portable distribution already shared is release **1.0**, based on Living Worlds v0.4.5. Freeze its ZIP/checksum; never rebuild it from a played demo.
- Release **1.0.1** is the first cumulative patch, based on Living Worlds v0.4.6. Preserve each published patch and checksum.
- Every later patch must be **cumulative from 1.0**, including all earlier localization, launcher and compatibility changes still needed. A user installs 1.0 plus ONLY the latest patch; no sequential patch chain.
- Support both untouched 1.0 and already updated 1.0.x, plus re-running the same patch. Never downgrade a newer release or discard local settings/saves.
- Test those upgrade paths, configuration merge, protected-file checks, graceful save/shutdown and rollback. Changed core structure still requires rebuilding/merging the mods; never overlay an old JAR onto a new native core.
- Keep share release numbers (1.0.x), Living Worlds upstream versions and Interlude+ alpha versions distinct.
- Each update must include a short Vietnamese group announcement: version, 2–4 actual changes, latest-patch instruction, and save/AI preservation where verified. Save it with the release and return the copy-ready text to the owner; do not post to their group automatically.
- Public GitHub holds docs, original maintenance scripts, sanitized manifests/checksums and QA summaries. Keep game/AI binaries, databases, accounts, player memory and logs outside the repository.

## Latest verified checkpoint (2026-11-15)
Patch **1.0.2 / Living Worlds v0.4.7** is cumulative from 1.0. Genuine 1.0 and 1.0.1 upgrade paths converge; installer/config/save/rollback and server/AI/module smoke tests passed. Live dungeon gameplay remains NOT RUN. Preserve frozen 1.0 and 1.0.1 artifacts. See `docs/RELEASE-SHARE-1.0.2.md`.

## Latest local checkpoint — 1.0.3 / Living Worlds v0.4.9
See `docs/RELEASE-SHARE-1.0.3.md`. Tested cumulative installs from 1.0/1.0.1/1.0.2, config three-way defaults and overrides, guarded obsolete teleporter removal, runtime/AI/UI smoke. Keep localized AI entry compatibility until a separate modular migration is implemented and tested. Loot behavior is documented in `docs/BOT-LOOT.md`; do not silently force Living Population loot to players.

## Latest local checkpoint — 1.0.3
Optional FakePlayerPartyLootToPlayers is installed and default OFF, superseding the earlier loot-only documentation when enabled. See docs/RELEASE-SHARE-1.0.3.md. Preserve native behavior when OFF and bot-only economy. GitHub publication remains pending authentication; never claim a local commit was pushed.

Owner version correction 2026-11-19: Xenos HTML fix is release 1.0.31 (not 1.0.3); latest metadata and installer/demo retagged. See docs/RELEASE-SHARE-1.0.31.md. Preserve prior releases.

[OBSERVED 2026-11-19] Latest share release 1.0.32 adds optional local GM settings tools + account/item guide. Default unchanged; activate explicitly then restart. Preserve save/config. See docs/RELEASE-SHARE-1.0.32.md and maintenance/gm-tools. Public push still pending authentication.



## Bổ sung đã cài cục bộ — 1.0.34 (29/11 đồng bộ GitHub)
Hướng dẫn và bot chỉ lệnh đã cài main/demo, chính thức 1.0.34 theo yêu cầu chủ dự án ngày 24/11; nền vẫn v0.4.10. Có 24 trang, 27 chủ đề và 89 alias, QA 996 ca API/nhận diện, Java/HTML và ZIP/preflight qua; chưa chơi thử client. Xem [release notes](docs/RELEASE-SHARE-1.0.34.md). Không cần bật/tắt wiki, phân loại từng tin nhắn. Giữ các chính sách/nghiên cứu 0.5.x ở trên; cập nhật game đang được chuẩn bị riêng, chưa coi đã cài.


## Đã cài và phát hành 1.0.4 / v0.5.2 — 29/11/2026
[OBSERVED] 1.0.4 là bản sau 1.0.34 theo yêu cầu chủ dự án. Cả main/demo lên v0.5.2, đủ 6 module, 928 script compile; 23 ca native loot, installer nâng/cài lặp/rollback và UI qua. Sửa tên Warlock, rà 9 trang/89 class GM không thiếu/trùng ID; cập nhật wiki/lệnh focus boss, dance/sing và đơn thu mua. Giữ Interlude, Ollama/gemma3:12b, tiến trình/cấu hình, không reset population. Chưa chơi thử client/Classic hoặc toàn bộ giao dịch Market/economy soak. [Chi tiết/QA](docs/RELEASE-SHARE-1.0.4.md). Checkpoint này supersede trạng thái pending upstream ở phần lịch sử. Không so thứ tự 1.0.4 và 1.0.34 theo từng phần số; dùng danh sách release hỗ trợ.


## Bổ sung buff 2 giờ cùng 1.0.4 — 29/11/2026
[OBSERVED] Revision buff-duration-20261129: native duration list 66 buff + 26 Dance/Sing = 7200 giây; trang Thời lượng buff chỉnh riêng phút từng nhóm/0 = gốc. Giữ hiệu ứng đặc biệt/debuff, ID duration tự chỉnh ngoài nhóm. Native 9 mẫu + UI + fixture cập nhật cùng số phiên bản/cài lặp qua. Core/AI model/save không đổi; chưa test client HUD. Xem [release notes](docs/RELEASE-SHARE-1.0.4.md). Giữ ZIP trước sửa trong history.

## Hotfix 1.0.4.1 / v0.5.3 — 29/11/2026
[OBSERVED] Main/demo v0.5.3: 928 script, 6 module, 23 native loot cases, cumulative installer/rerun/rollback qua. 15 trang Coins of Magic Việt hóa theo action native mới, 11 multisell XML hợp lệ. Giữ buff 2h/UI/AI/wiki đúng checksum 1.0.4, inventory và save; không reset. Chưa chơi hết quest hoặc test Classic client. [QA/phát hành](docs/RELEASE-SHARE-1.0.4.1.md).
