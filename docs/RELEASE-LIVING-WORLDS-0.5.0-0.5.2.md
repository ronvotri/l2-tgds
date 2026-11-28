# Living Worlds v0.5.0–v0.5.2 — Classic protocol 110, thị trường sống và cải tiến raid

> **[UPSTREAM]** Tổng hợp ba thông báo v0.5.0, v0.5.1 và v0.5.2 do chủ dự án cung cấp ngày **2026-11-28**. Các ngày phát hành chính xác, gói ZIP và client Classic thực tế chưa được đối chiếu trong lượt nghiên cứu này. Không coi changelog là [OBSERVED] hoặc bằng chứng đã cập nhật bản Việt hóa.
>
> **Mốc trước khi tích hợp:** theo [releases/latest.json](../releases/latest.json), bản phát hành Việt hóa là **1.0.33 / Living Worlds v0.4.10**, revision `raid-curse-option-20261123`, metadata ngày 2026-11-23. [Báo cáo build/QA](RELEASE-SHARE-1.0.33.md). Chưa thay đổi metadata, ZIP, source hoặc save để lên 0.5.x.

## 1. Classic client — ra mắt ở v0.5.0, chưa ổn định

- Classic **protocol 110** kết nối song song với Interlude vào cùng server, dùng **cùng tài khoản và nhân vật**. Classic đăng nhập trên port **12306**; Interlude giữ port riêng. Không phải đổi thế giới Interlude thành chronicle Classic.
- Classic tải riêng từ kênh links của cộng đồng. **Chỉ protocol 110; ngay cả client khác cùng protocol cũng không được bảo đảm tương thích.** Ưu tiên đúng client tác giả cung cấp.
- Công bố đã hoạt động: login/character selection, di chuyển, combat, loot, gear/inventory, NPC talk/quest, teleport, party/phantom, warehouse, private stores/NPC shops, shortcuts, clan crests, Community Board, automatic soulshots.
- Tác giả cảnh báo client build **unstable**, còn lỗi hiển thị, DC và chức năng chưa đầy đủ dù đã regression test. Các hotfix ngay sau đó là bằng chứng cần tiếp tục QA.

### v0.5.1 — Clan trên Classic
- Sửa mất kết nối ngay khi đăng nhập nhân vật có Clan.
- Sửa danh sách thành viên, Clan Skills, cập nhật trạng thái và đặc quyền.
- Sửa mời vào Clan theo tên hoặc mục tiêu đang chọn, kể cả Academy.

### v0.5.2 — Automatic shots trên Classic
- Sửa DC khi bật automatic spiritshots/blessed spiritshots.
- Sửa cập nhật thanh auto-shot cho soulshots, spiritshots và pet/summon shots.

**Không đồng nghĩa mọi lỗi Classic đã hết ở 0.5.2.** Không gộp client 110 với Fermata, Interlude 737/746 hoặc Interlude+ alpha. Không chép nguyên folder system, .dat hoặc font của Interlude sang Classic. Ưu tiên giữ Interlude Việt hóa là đường chơi ổn định, thử Classic riêng với cùng world trên bản sao test, rồi đánh giá UI/packet/item mapping và lớp dịch. Chỉ sử dụng port 12306 cho Classic theo thông báo; chưa kiểm tra các port khác hoặc cách bind. Không mở LAN/Internet ngoài nhu cầu.

## 2. Economy — thay đổi lớn nhất của thế giới sống

| Hệ thống | v0.5.0 công bố |
|---|---|
| Luồng hàng | Hunter giữ/bán loot; crafter đặt mua nguyên liệu, hunter đáp ứng; giá town stock biến động theo hàng bán |
| Offline stalls | Living bot giữ shop [Offline] ở town trong khi đi săn; tập trung phần lớn tại Giran |
| Market tab | Community Board có icon item, shop bot/player, hàng bot thu mua, món Merchant chế tạo được; search, town/grade/sort filters; Find đánh dấu stall trên radar |
| Player buy orders | Tối đa **5 đơn** với thời hạn **48 giờ**; bot đáp ứng; player nhận hàng tại town đặt đơn |
| Player private stores | Bot đi đến shop online hoặc offline của player để mua/bán |
| Gear | Bot ưu tiên mua trang bị từ bot khác, đặt làm món không ai bán |
| Shots | Stalls bổ sung khi crafter thiếu hàng: Gludio/Dion cho D, Giran cho C trở lên; shot crafter làm việc trong town |
| Ancient Adena | AA vendors Giran mở thường xuyên và được refill |
| Loot | Đồ rác rẻ bán NPC; loot raid hiếm giữ lại cho raider |
| Config | Tất cả tính năng economy công bố bật mặc định; Control Panel → Living Population → Economy |

- `FakePlayerTownCrowd` cho phép tắt crowd trong town mà **giữ bot stalls**. Không đồng nhất Town Fake crowd với Living Bot shops.
- Control Panel monitor thêm tổng Adena kiếm được, Adena/giờ, Adena theo grade; Market view có **Economy health**.
- `PlayerClanTithePercent` có thể đặt tới **50%**, không phải mặc định thu 50%.
- [PLAN] Đây là nền tảng để người chơi chuyên craft/trade tham gia kinh tế; chưa kiểm chứng giá cân bằng, nguồn cung ổn định, hoặc thu nhập bền vững x1.
- **Tương thích tùy chọn nhặt hộ Việt hóa**: đọc [BOT-LOOT.md](BOT-LOOT.md). `FakePlayerPartyLootToPlayers` mặc định False. Khi port core mới, test cả OFF/ON, Random/By turn/Finders keepers, khoảng cách/túi đầy, spoil/Adena, Phantom/Living, autopilot và party chỉ có bot. Không ép đồ của hunter/rare raid loot/đơn hàng chuyển sang player ngoài chính sách nhặt hộ đã có; không phá ledger/inventory/chợ hoặc nhân đôi loot. Kiểm tra gift, enchant/augmentation, kho, giao dịch và market qua restart.

## 3. Raids

- Raid bosses và minions **yếu hơn 25% mặc định** ở HP, attack, defense, regen. Điều chỉnh trong `NPC.ini`; **100 = retail**. 75% tương ứng mức giảm 25%; đọc chính xác khóa trong gói thật, không đoán tên.
- Bot mô phỏng thử khả năng thắng trước khi đi (thời gian đánh, damage, tank/heal); chỉ đi nếu dự kiến thắng.
- Thành viên raid nhận newbie buffs trước; bot không có vũ khí không đi raid; reset population hủy raid đang diễn ra.
- Clan chọn boss live chưa bị nhóm khác claim, bỏ boss đã quá cấp, duy trì ít nhất hai mục tiêu.
- Lệnh party mới **`focus boss`**: DPS tập trung boss thay vì dọn adds trước.
- Giữ các mod và hướng dẫn Raid Curse/tùy chọn Raid Curse từ 1.0.33 (revision 2026-11-23); test riêng không tự xóa hay thay đổi mặc định người chơi.
- Nếu muốn cảm giác retail/x1, cân nhắc đặt thông số raid tương ứng 100 sau khi đối chiếu cấu hình; không tự đổi production. EXP x1 không tự động đồng nghĩa sức mạnh raid retail.
- Chính sách Grand Boss (BotGrandBosses) và các thay đổi cũ cần retest; changelog mới không nói chúng bị loại.

## 4. Quest, hunting, gear

- Quest chuyển nghề lần hai có thể khởi đầu từ **level 36**, theo kịp tiến trình lên cấp. Hunt bám đúng quest mobs; bot đi bộ tới chúng; thành viên party giữ quest kills. Bot làm class quest **không nghỉ/AFK**.
- Bot chia sẻ tin về bãi săn trống để tạm bỏ qua; đánh giá combat theo kỹ năng thực nên không bỏ nhầm quái vừa sức; mage ngồi hồi MP trước khi đánh.
- Bot trên D grade đổi coupon dư và tiết kiệm mua vũ khí đúng grade; chuyến đổi coupon trước gear shopping.
- Shadow weapon chỉ hao khi đi săn; giữ vũ khí dự phòng, ưu tiên món đã đặt mua hơn shadow. Nuker dùng staff hoặc caster weapon một tay + shield.
- Giữ chest keys, nạp shots đang có, crafter không vũ khí mua món tạm.
- Không có công bố mọi bot khởi đầu đồng loạt lv1 hoặc tốc độ level đồng bộ với player. Quan sát phân bố bot, quest stalls, grade và chợ từ world mới và world cũ.

## 5. Party và support

- Bot trong Clan của người chơi vào party khi được yêu cầu.
- Healer/buffer tiếp tục heal/buff trong PvP thay vì chuyển sang tấn công.
- `sing`, `dance`, `buff all` hoạt động giữa trận.
- Lệnh mới: `mage dance`, `fighter songs`, `no songs`, `songs on`. Singer chọn bài phù hợp nhóm và chỉ hát khi nhóm trong tầm.
- Nghỉ không làm tan party, sửa vòng lặp join/leave.
- **Không auto potion trong duel.**
- [PLAN] Giữ/kiểm thử lệnh tiếng Việt và chat ông–tui/bà–tui từ bản chia sẻ; chưa biết cú pháp alias Việt cho các lệnh mới trước khi xem command parser.

## 6. Sửa lỗi khác
- Bot mất cursed weapon không còn giữ karma khổng lồ.
- Olympiad period kết thúc khi server tắt được đóng đúng lúc khởi động, cấp hero/rewards.
- Monster khác tầng không tham gia trận.
- Siege dates đúng khi tăng tốc thời gian; sửa crash Plains of Dion.

## 7. AI chat — KoboldCPP

- Brain có thể dùng **KoboldCPP**, runtime AI cục bộ miễn phí. Theo thông báo: chạy **Configure-Brain → choice 7 (KoboldCPP)**, khởi động KoboldCPP với model phù hợp, bot dùng runtime đó để chat.
- Đây là lựa chọn backend hội thoại, không phải thay AI chiến đấu/Cold Sim. Không có bằng chứng nhanh hơn Ollama hoặc tương thích mọi model.
- Bản chia sẻ hiện giữ Ollama/gemma3:12b và lớp AI Việt compatibility entry; **không thay backend/model mặc định**. Test lựa chọn tự nguyện riêng, tiếng Việt, context/wiki, personality, xưng hô, độ trễ/VRAM và reconnect. Không khẳng định menu upstream giống menu portable Việt hóa.

## 8. Nâng cấp: server core, config và reset

- **Cả GameServer.jar và LoginServer.jar được cập nhật** (Classic login cần cả hai). Không dùng JAR Việt hóa 0.4.10 cũ đè lên core 0.5.x; tái tạo các mod trên core đích. Kiểm tra gói 0.5.2 có đủ payload từ 0.5.0/0.5.1 hay cần Full/các upstream patches; không tự giả định hotfix là cumulative.
- Các file thay theo thông báo **v0.5.0**: `NPC.ini`, `NpcStatMultipliers.ini`, `FakePlayers.ini`, login `Server.ini`, living-population `module.ini` và `clans.ini`. Updater công bố giữ setting đã chỉnh; nếu raid percentages/economy switches chưa chỉnh thì nhận defaults mới.
- Changelog ghi nguyên văn đường backup **`config-backup\before-v0.4.11\`**, dù tiêu đề là v0.5.0. **Có lệch nhãn version; phải kiểm tra file thực, không sửa đoán thành before-v0.5.0.**
- Bản rất cũ cần Full. Cần xác định đường nâng từ bản 1.0.33 (0.4.10) sang 0.5.2 qua release feed và payload thực. Bản chia sẻ Việt hóa vẫn tuân thủ **full 1.0 + một patch cộng dồn mới nhất**, dù quá trình build nội bộ có thể cần nhiều upstream patches.
- Backup **server, DB/save, client, bot state, chợ/Clan/Castle/raid timers, AI, config** trước update. Merge ba chiều factory cũ/mới/user, giữ thiết lập thật và custom mod/locale; test rollback, không dựa vào config-backup để khôi phục world.
- **Reset Living Population được tác giả khuyên vì economy thay đổi, không bắt buộc.** Reset không phải restart và không phải Wipe Server. Theo v0.4.3, reset còn có thể giải tán Living Clans, giải phóng castle chúng nắm, xóa clan records và khiến bot rời Clan người chơi; v0.5.0 hủy raid đang diễn ra. Kiểm tra tác động hiện hành trên staging; không tự reset production hoặc tích hợp reset mặc định vào installer.
- [PLAN] Thử upgrade giữ bot cũ trước; nếu dữ liệu chợ/tiến trình bất thường thì thử population reset trên bản sao khác, so sánh economy, quyền Clan/Castle, raid và save. Chỉ cho người chơi chủ động lựa chọn sau cảnh báo/backup.
- Client Classic là **gói tải riêng/tùy chọn**; không buộc mọi người tải lại full 1.0 hoặc tải Classic để chơi Interlude; không đưa game binaries vào GitHub.

## 9. QA đề xuất — NOT RUN

| ID | Kịch bản / tiêu chí |
|---|---|
| 050-P0-01 | Xác minh release 0.5.0–0.5.2, Full/hotfix chain, nguồn client 110, checksum, cả hai JAR, config diff, đường backup thực |
| 050-P0-02 | Rebuild mod Việt hóa: locale/HTML fallback, GM tools, nhặt hộ, Raid Curse, launcher, AI; bảo vệ baseline 1.0 và tất cả artifact/hash cũ |
| 050-P0-03 | Cumulative installer từ 1.0 và các 1.0.x đang hỗ trợ (đặc biệt 1.0.33), rerun, downgrade/drift, rollback, không reset save |
| 050-P0-04 | Cấu hình user/default 6 file, raid percentages, economy switches; không chép nguyên config cũ; login port conflict, LAN scope |
| 050-P0-05 | Upgrade không reset population; clone test reset, kiểm tra clan/castle/raids/market/DB; restore đúng snapshot |
| 050-P0-06 | Native loot OFF/ON regression 23 case cũ + hunter/crafter orders, raid loot, player stalls và bảo toàn bot-only economy |
| 050-P1-01 | Interlude smoke gameplay trước; Classic 110 riêng: login cùng character đã có Clan, inventory/gear, teleport, quest, Party/phantom, shops, CB; logout rồi chuyển client, không trùng session |
| 050-P1-02 | Classic hotfix: Clan roster/skill/status/privilege/invite name/target/Academy; auto soul/spirit/blessed/pet shots & thanh trạng thái, không DC; test cả hai client |
| 050-P1-03 | Market lọc item/town/grade/sort, Find radar; 5 đơn tối đa/48h, goods collection đúng town, hết hạn, kiểm tra inventory/Adena, private store online/offline |
| 050-P1-04 | Giá động, shop [Offline] khi bot săn, shot restock theo grade, AA vendor refill, vendor junk/raid loot, TownCrowd off giữ stalls, tithe/monitor; restart, không duplication |
| 050-P1-05 | Raid 75% mặc định vs 100 retail, dự đoán thắng, newbie buffs, vũ khí, clan goals/claims, focus boss, Raid Curse option |
| 050-P1-06 | Class quest lv36, party quest kills, đúng bãi/tầng, empty-zone knowledge, no AFK, MP/gear/coupons/shadow/chest keys |
| 050-P1-07 | Clan-party invite, PvP healer/buffer, tất cả song/dance/buff orders, range/rest/no join-leave loop, duel potions off |
| 050-P1-08 | Cursed karma, offline-ended Olympiad rewards, siege speed, Plains of Dion; soak 6/12/24h với 100/200/500 bot, market + cả hai client |
| 050-P1-09 | Việt hóa Market/Community Board, quest/Clan messages, gear/icons, xưng hô và lệnh; Classic UI/font riêng, không phá Interlude |
| 050-P2-01 | KoboldCPP tùy chọn so Ollama hiện có, wiki/tin tức/cá tính/tiếng Việt, RAM/VRAM/latency và installer fallback |

**Definition of done:** [OBSERVED] với version/build, client/protocol, config diff, payload hash, QA PASS/FAIL có bằng chứng; giữ log riêng tư cục bộ. Không đánh dấu gameplay PASS vì startup/compile. Không phát hành patch 1.0.x mới khi chưa build/test. Không tự chọn số release Việt hóa tiếp theo.

Nguồn: ba changelog người dùng cung cấp; [kênh Discord đã lưu](https://discord.com/channels/1528476427979067524/1528476428587237499), [release feed](https://updates.l2livingworlds.space/releases.json) (chưa truy xuất trong lượt này). [Runbook](UPGRADE-RUNBOOK.md) · [QA](QA-AND-BACKLOG.md) · [Client](CLIENTS-AND-VIET-HOA.md) · [Handoff](../HANDOFF.md).
