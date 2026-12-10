# Living Worlds v0.5.16–v0.5.18 — đối chiếu bản Việt hóa 1.1

**[UPSTREAM / NOT RUN]** Ba changelog người dùng gửi ngày 10/12/2026. Bản 0.5.16 có mốc thông báo 06/12/2026 16:52; 0.5.17 và 0.5.18 có giờ tương đối trong đoạn chép. Không tự gán ngày phát hành tuyệt đối nếu chưa có feed. Feed chính thức không truy xuất được trong lượt này; chưa kiểm tra ZIP, hash, native diff hoặc client assets mới. 0.5.18 là bản mới nhất trong ba thông báo, không phải xác nhận không còn bản mới hơn.

**[OBSERVED — metadata]** `releases/latest.json`, source lock, Releases và Actions đều cho thấy bản phát hành hiện hành **1.1 / v0.5.15 build-15**, ngày 06/12/2026, 387 payload, ZIP 14.919.355 bytes, SHA256 `39b8e39815b3ebe204035316e8a0ce62543f12187811c5ad7c12510783a5d32f`. `releases/latest-build.json` vẫn là metadata lịch sử 1.0.9/v0.5.13; không dùng làm mốc mới nhất. [Release 1.1](RELEASE-SHARE-1.1.md), [LOG 1.1](../releases/LOG-1.1.txt). Chưa có release/Actions mới chứng minh tích hợp 0.5.16–0.5.18.

## 1. Nội dung chưa gộp theo changelog

### v0.5.16
- Cleric dưới lv40, cả .alt, dùng Heal cho sát thương thường, Battle Heal cho tình huống khẩn cấp. Living bot trả lời whisper cả khi EnableFakePlayers off. Stall figures lấy đúng ngoại hình, trang bị và clan crest của bot.
- Quest item multiplier áp monster drops của 38 quest farm lặp lại; quest đếm số lượng chính xác giữ nguyên. Tutorial không rơi Blue Gemstone mới sau khi nộp, Newbie Helper nhận viên còn thừa. Tutorial Book chỉ một link Back to the List.
- Icon Herb trong drop list; cửa sổ monster info bố cục HP/MP/stat; icon shadow two-handed sword; locate cursed weapon hiển thị vị trí holder kể cả Living bot.
- Classic: abandon quest thật sự hủy để nhận lại; Dwarven private workshop và đóng list rỗng không DC; death penalty icon, Shyness emote, tutorial question mark titles và Stakato Nest map (client files riêng).
- Công bố đổi GameServer.jar, quest/tutorial scripts, tutorial/monster info HTML, herb/sword item data và config editor. FakePlayers.ini chỉ rõ hơn mô tả EnableFakePlayers; giữ setting, backup before-v0.5.16.

### v0.5.17
- Bot chọn gear theo class/grade, coupon chỉ khi shadow weapon mạnh hơn, mua armor theo mục tiêu trước khi nâng weapon, lên kế hoạch town trip dựa tiền thật; gần grade kế tiếp mua weapon tạm rẻ hợp lý. Bot dưới lv20 ưu tiên newbie quest thưởng shots; mystic nhận spiritshots/staff. Miss Queen bỏ Traveler's Long Bow.
- `ClassChangeAtMaster` mới, mặc định off, Config Editor → Class changes: bot có thể đổi nghề tại class master mà không làm quest khi bật. Không tự bật hoặc áp bypass cho player. Bỏ BridgeWeapon khỏi living-population module.ini; merge config theo upstream/default/user, giữ lịch sử rollback.
- Đòn đánh 88% tại accuracy cân bằng (trước 80%), sàn khoảng 28%; shield block tên bắn 2,5 lần rate block thường; Skill Mastery hoạt động. `MaxAbnormalStateSuccessRate` 25→95 trong Player.ini (trần xác suất, không phải mọi debuff luôn 95%), giữ giá trị user đã chỉnh. Áp player/bot/monster. Soulshot thay đổi ở .17 **bị giới hạn lại bởi .18**, không giữ broad doubling.
- `attack freely` khi raid: bot phân tán đánh adds khác nhau, healer được xử lý sau theo thông báo, để boss đến khi dọn adds; lệnh khác kết thúc mode. Xem parser/alias và giữ `focus boss` cùng các lệnh hiện có.
- Quái không có facing cố định quay ngẫu nhiên, respawn vùng giãn vị trí; Zweihander và weapon cùng nhóm thiếu được bán ở shop vũ khí tier 2.
- Database loopback-only **đi cùng launcher update kế tiếp**; không coi đã áp chỉ vì server patch. Không tự thay portable launcher, không mở wildcard BindAddress hoặc DB ra LAN/Internet. Nếu cần LAN thật, kiểm tra firewall/credential và phạm vi bind, giữ nguyên lựa chọn owner.
- Sửa text NPC/quest starter/tutorial/newbie/Miss Queen, đúng giá/SP/class master. Rebase hội thoại Việt hóa trên native action/bypass/reward mới, không đè HTML cũ nguyên khối.
- Modules: clan tithe theo clan, chọn party loot recipients, hide/move stock spawns/teleport destinations, quest payouts, weapon proc skill, dye ngoài Symbol Maker list. Không tự thêm module mới. Đặc biệt test precedence với FakePlayerPartyLootToPlayers và bot-only economy, raid reward, không nhân đôi đồ.
- Control Panel: Highest level gear icons không che tên, bỏ Your party trống. Classic enchanted skills list/buff/shortcut/reuse, NPC target height, Drop and Spoil button server support. Client patch sửa reward display/layout, Gremlin icon, Giant's Cave/Stakato maps, rebuild/validation tools; button cần core mới, in-game checks pending.
- Công bố merge Player.ini và living-population module.ini; backup before-v0.5.17, giữ settings riêng.

### v0.5.18 (hotfix)
- Chỉ bot theo hướng archer (Hawkeye/Silver Ranger/Phantom Ranger) chọn bow; Treasure Hunter/Plainswalker/Abyss Walker dùng dagger, archer dùng bow. Bot đang cầm sai đổi tại lần về town tiếp theo.
- Soulshot nhân đôi **power** chỉ nhóm skill retail Interlude thực sự hỗ trợ (ví dụ Power Strike, Triple Slash, Power Shot, Stun Attack, Hammer Crush), không phải x2 toàn bộ final damage. Whirlwind và các skill vật lý khác, toàn bộ monster/raid boss skills trở lại hành vi trước 0.5.17. Các ví dụ không phải whitelist đầy đủ; đọc core thật.
- Không có danh sách payload/config riêng trong đoạn hotfix; phải xác minh gói cuối có đủ .16/.17, không mặc định cumulative.

## 2. Điểm phải giữ từ bản Việt hóa 1.1

- 387 recipe hiện hành; source lock có base 0.5.0, previous 0.5.13 và patch 0.5.15. Không bỏ các archive/recipe cũ nếu vẫn có payload cần chúng.
- Taming, GM/catalog, AI gemma3:12b và fallback Việt 35 rules/10 triggers, craft nguyên liệu/shots, custom bot class ID/form/queue404, party death giữ bot online chờ revive, wiki/quest/camp-pull, nhặt hộ, Raid Curse, buff/Dance/Sing 120 phút, dark mode, 31 Saga recovery, Subclass/shot diagnostics. Không coi lỗi bless/Subclass người báo đã được sửa chỉ vì kiểm thử trước qua.
- Cumulative full1.0 + một ZIP, không micro-patch, preserve all release/revision/core hashes, INI history và save/DB/pet/AI. Giữ PowerShell5.1 BOM, BAT ASCII/CRLF, installer rollback.
- Classic client và standalone launcher là phạm vi riêng. User chưa gửi file mới, chỉ có chữ Client Patch. Không dùng file map cũ thay thế, không tự áp Classic vào Interlude.
- Log đầy đủ theo AGENTS.md: liệt kê các thay đổi upstream đã gộp theo chức năng, phân biệt mod Việt hóa, có lệnh/vị trí cấu hình. Không công bố chưa tích hợp hay chưa test là thành quả. Giữ giới hạn ở tài liệu kỹ thuật, không bắt buộc chèn vào log người chơi.

## 3. QA ưu tiên [NOT RUN]
- P0: xác minh feed/ZIP/hash .16–.18, native diff và đầy đủ các tệp qua từng bản; source lock, recipes, core reference, fixture guards, full script compile, HTML/XML/locale; giữ mọi mod, không overlay JAR cũ.
- P0 combat: accuracy equal/min, shield arrow multiplier, Skill Mastery, debuff cap default/custom và xung đột debuff/taming; skill power shots whitelist vs Whirlwind/monster/raid, normal attack, crit, SS/BSS repeated consume/recharge, 15 tổ hợp/150 vòng + 50 casts cũ. Không lấy v0.5.17 broad doubling. Test PvE/PvP/Raid cân bằng.
- P0 config: ba-way merge Player.ini MaxAbnormalStateSuccessRate, FakePlayers.ini description, living-population ClassChangeAtMaster/BridgeWeapon; kiểm tra untouched vs modified, 120 phút buff giữ nguyên, rollback. ClassChangeAtMaster off mặc định. Không tự mở DB LAN.
- P1 bot: class/grade weapon eligibility kể cả đường lên nghề, town swap, coupon/budget/armor, newbie quests, Cleric heal vs emergency, .alt, whisper fakeplayers off với AI/fallback, real stall appearance.
- P1 quest/world: 38 repeatables và exact-count quest, Blue Gemstone/Tutorial navigation, respawn/facing/shop, cursed weapon radar; đối chiếu native actions và không mất Saga fix.
- P1 party/module: attack freely adds, lệnh khác kết thúc, focus boss/aliases, support/party death, native loot23 OFF/ON và module recipient override/craft/market. Không sửa production khi test.
- P1 UI: Monster info/icons, Highest level card, Phantoms, Class changes, save/dark mode/buff/menu/custom bots. Classic P110 riêng nếu có assets; không đánh dấu client gameplay PASS khi chỉ kiểm tra server.
- P0 installer: from 1.0 và 1.1 build15 cùng mọi release supported, rerun/drift/downgrade/config/save/rollback. QA native 93 design, party death5, Saga31/527, Subclass8/62/2, shots, loot23, buff9, CMD/PS5.1 và model/FAQ. Ghi evidence theo test thật.
- Chỉ publish khi có artifact/QA và chủ dự án chốt số share (đề xuất 1.2, chưa phê duyệt). Không đổi release metadata hiện hành chỉ vì nghiên cứu.

Nguồn: ba changelog người dùng gửi và tài liệu repo đã đọc, [metadata](../releases/latest.json), [source lock](../build/sources.lock.json), [log 1.1](../releases/LOG-1.1.txt), [workflow build15](https://github.com/ronvotri/l2-tgds/actions/runs/47595882439).