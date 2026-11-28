# Runbook cập nhật Living Worlds mà không mất Việt hóa/save

## Ưu tiên nâng cấp v0.5.0–v0.5.2 (nghiên cứu 2026-11-28)
**[UPSTREAM / NOT RUN]** [Changelog và QA](RELEASE-LIVING-WORLDS-0.5.0-0.5.2.md) · [Issue #14](https://github.com/ronvotri/l2-tgds/issues/14). Mốc đích nghiên cứu 0.5.2, mốc đã phát hành theo metadata **1.0.33 / v0.4.10**.
- Cần xác thực Full/hotfix chain, đừng mặc định 0.5.2 chứa toàn bộ payload. Classic cần **GameServer.jar + LoginServer.jar**, login 12306; client 110 tải riêng. Tái tạo mod Việt trên core mới, không chép JAR cũ.
- 6 config công bố thay ở 0.5.0: NPC.ini, NpcStatMultipliers.ini, FakePlayers.ini, login Server.ini, living-population module.ini/clans.ini. Nguồn ghi backup `config-backup\\before-v0.4.11\\` dù tiêu đề 0.5.0; kiểm tra đường thực. Setting raid/economy chưa tùy chỉnh nhận defaults mới (raid giảm 25%, economy on). Merge ba chiều, giữ tùy chỉnh.
- Backup SQL/save/bot state/market/Clan/Castle/raid/AI/client, test upgrade giữ bot trước. Reset Living Population **khuyên, không bắt buộc**; hủy raid đang chạy và có nguy cơ mất Clan/castle bot. Không reset/wipe tự động.
- Retest loot 23 cases và economy, Raid Curse, lệnh Việt, locale/HTML, GM, one-click, AI; giữ Interlude là lựa chọn hiện hành, Classic tùy chọn.
- Bản chia sẻ vẫn 1.0 + **một patch cộng dồn mới nhất**. Không đổi metadata/hashes/ZIP đã công bố; QA và rollback trước phát hành.


> Checklist dành cho **bản server cá nhân đã Việt hóa**. Không thay thế hướng dẫn cụ thể của launcher/phát hành đúng version. Đã có kiểm kê và lượt cập nhật cục bộ 1.0.1 ngày 2026-11-14; xem [báo cáo](RELEASE-SHARE-1.0.1.md).

## Lưu ý updater Living Worlds v0.4.10 — trích changelog
**[UPSTREAM · NOT RUN]** Patch v0.4.10 được công bố **bảo toàn setting đã chỉnh và backup config tự động** vào `config-backup\\before-v0.4.10\\`; 5 file trong đợt cập nhật: `FakePlayers.ini`, `PhantomOlympiad.ini`, `CommunityBoard.ini`, `Player.ini`, `living-population/clans.ini`. `FakePlayerBaseNpcId` và Olympiad roster size chưa tùy chỉnh sẽ nhận **default mới**. Để có Modules panel chia module tự thêm/core cần tải `LivingWorld.exe` mới từ release page. Nếu cài rất cũ, tác giả yêu cầu Full.

**Quan trọng:** Đây là cơ chế được công bố nhưng **chưa có kiểm thử file thực**. Vẫn phải backup **server, DB/save, client Việt hóa, AI/runtime**, đối chiếu backup được tạo, test user-modified vs untouched config và rollback. **Không coi thư mục config-backup là bản sao world**. Đừng tự gộp v0.4.10 vào patch Việt hóa 1.0.2 đã phát hành. [Tài liệu v0.4.10](RELEASE-LIVING-WORLDS-0.4.10-PARTIAL.md) · [Issue #13](https://github.com/ronvotri/l2-tgds/issues/13).

## Lưu ý Living Worlds v0.4.9 Combat & Rules — trích 2026-11-17
Đã ghi nhận thay đổi Magic Crit ×4, Interlude EXP/Party/Raid drops, `DropGroupIndependentRolls`, Clan C5, 60+ Mobius fixes, `Player.ini` thêm `CraftingInCombat` và `DisableCp` đều off mặc định. **Đã xác định là changelog v0.4.9 theo người dùng; chưa kiểm tra gói patch, file bị ghi đè và cách nâng cấp, nên chưa thể làm thao tác update**. Đợi đối chiếu đúng release/payload, backup và test staging; giữ nguyên full 1.0 + patch cộng dồn 1.0.2 hiện tại. [Chi tiết](RELEASE-LIVING-WORLDS-0.4.9-COMBAT-RULES.md).

## Bản chia sẻ Việt hóa
Bản đầy đủ **1.0** là mốc bất biến. **Chỉ cài patch cộng dồn mới nhất**, không cài lần lượt các patch trung gian. Đã có **1.0.2 cho Living Worlds v0.4.7**, gồm sửa của 1.0.1; nâng trực tiếp từ 1.0 hoặc 1.0.1. Giữ mọi patch và checksum đã phát hành; quy trình xây patch kế tiếp tại [SHARE-RELEASES](SHARE-RELEASES.md). Dùng installer Việt hóa cho bản chia sẻ, không dùng updater upstream ghi đè.

## Chú ý Living Worlds v0.4.7-patch [UPSTREAM]
- Nếu **bản upstream đang cài cũ hơn v0.4.4**, nhà phát triển yêu cầu **Full download** thay vì riêng patch.
- **Patch đè 5 file**: `living-population/module.ini`, `General.ini`, `Rates.ini`, `Feature.ini`, `test-gear/module.ini` (xác nhận đường dẫn chính xác trên máy trước khi sửa). Back up và 3-way merge config.
- Nếu dùng custom shop lists, kiểm tra `CustomBuyListLoad` trong `General.ini`; nếu có chính sách Grand Boss riêng, kiểm tra `BotGrandBosses` trong living-population module.ini; giữ rates/EXP/drop/Seven Signs/tùy chọn test-gear cũ nếu vẫn phù hợp.
- **Không** reset database/world chỉ vì changelog nói sửa dungeon; không có thông báo bắt buộc reset.
- **Đối với gói Việt hóa đã chia sẻ:** đã phát **1.0.2 / v0.4.7**, test nâng từ 1.0 và 1.0.1, cài lặp và rollback. [Báo cáo](RELEASE-SHARE-1.0.2.md). Các lần sau tiếp tục cộng dồn từ 1.0; không dùng nguyên upstream patch để ghi đè Việt hóa.
- Checklist về Party/dungeon: [v0.4.7-patch](RELEASE-LIVING-WORLDS-0.4.7-PATCH.md).

## Nguyên tắc 0: Không ghi đè bản chính để thử

- Ghi **server version hiện tại → target version**; nếu cách hơn **một bản**, changelog v0.4.x khuyên dùng **Full download**, không chỉ Patch.
- Chụp danh mục module, client protocol, các chỉnh sửa tùy biến và mã hash file; dành một bản sao **staging** để test.
- Cất bản sao **database, toàn bộ server, client Việt hóa, module tùy chỉnh và config** ra nơi riêng, không cùng thư mục cài sẽ ghi đè.
- Sao lưu **bí mật ngoài GitHub** (đừng commit mật khẩu, database, log riêng tư).

## Lưu ý riêng v0.4.4 [UPSTREAM]
- Patch v0.4.4 **ghi đè `Feature.ini` và `living-population/module.ini`**. Khác v0.4.3, thông báo **không nói ghi đè `FakePlayers.ini`**; với gói Full, phải tự kiểm kê file thực bị thay.
- Kiểm tra lại những mặc định có tác động: `BotGrandBosses=True` (bot có thể giết boss lúc người thật vắng), `BotFestivalCountsForScore=False`, `MammonAlwaysSpawned` off, `TestGearAll` off.
- Sao lưu economy/Seal Stones/AA, Seven Signs cycles, clan/castle, pet/mount, stock/store và full DB trước khi nâng cấp; backup cả client Việt hóa rồi diff.
- **Lưu ý phạm vi cấu hình:** changelog đề cập `BotFestivalCountsForScore` ở Feature.ini lẫn danh sách module.ini; cần đối chiếu file và Config Editor bản phát hành trước khi chỉnh thực tế.
- Kiểm tra cập nhật đến v0.4.4 trên **staging** và chạy soak test nhiều giờ để xác minh các lỗi memory/lag; không mặc định hotfix đã test xong.

## Lưu ý riêng v0.4.5 [UPSTREAM]
- Patch **ghi đè `living-population/module.ini`, `General.ini`, `Rates.ini`**. Không mặc nhiên coi `Feature.ini` hay `FakePlayers.ini` bị thay theo patch 0.4.5, dù bản **Full** vẫn phải diff toàn cây file.
- **`CustomBuyListLoad=False` mặc định mới.** Nếu dùng shop lists do bạn tự tạo/Việt hóa/tùy chỉnh, cần đặt **True** để server nạp chúng. Điều này không nhất thiết xóa file shop, nhưng dễ khiến người chơi hiểu nhầm chúng biến mất.
- `Rates.ini` có diễn giải mới; xử lý drop amount **chỉ item stackable**, có never-drop list và công tắc không rơi sách kỹ năng; kiểm tra cách merge rates cũ/mới.
- Server có mới Clan Hall auctions/sieges, Castle tax/Manor, Noble/Olympiad/Hero: backup **DB, castle ownership, clan hall ownership, Olympiad status, inventory, shop lists** trước khi chạy staging.
- Nếu castle vô chủ không bán seed/nhận crop, đây là **thay đổi retail mặc định**; `ManorSteward=True` có thể phục hồi stock manor toàn castle; kiểm tra vị trí setting trong cấu hình thực.

## Trước khi update

- [ ] Ghi version cũ/mới, link bản phát hành và thời điểm backup.
- [ ] Nếu có lỗi, dùng **Collect logs** để ghi log phiên hiện tại và phiên trước; kiểm tra ZIP đã tạo.
- [ ] Nhấn **Stop** và chờ hẳn tới khi server tắt/saving hoàn tất; v0.4.1 công bố khắc phục lưu living bot sau khi DB đóng.
- [ ] Lưu **database + tiến trình player/clan/quest/raid**, toàn bộ `game/`, `login/` và mọi folder được launcher dùng, cấu hình, module và client.
- [ ] Kiểm tra có thể đọc backup, ghi hash SHA-256 (nếu có thể, restore bản copy riêng để kiểm tra).

### Ví dụ kiểm kê file (PowerShell; chỉ đọc)

```powershell
Get-ChildItem "D:\LivingWorlds-Backup" -Recurse -File |
  Get-FileHash -Algorithm SHA256 |
  Select-Object Path, Hash |
  Export-Csv "D:\LivingWorlds-backup-manifest.csv" -NoTypeInformation -Encoding UTF8
```

**Đổi đường dẫn thành đường dẫn thực tế.** Đừng chạy lệnh reset hoặc xóa database trước khi xác nhận bản sao.

## Những file đặc biệt cần chú ý

| Bản được công bố | File có nguy cơ bị thay |
|---|---|
| v0.4.7-patch | `living-population/module.ini`, `General.ini`, `Rates.ini`, `Feature.ini`, `test-gear/module.ini` |
| v0.4.5 | `living-population/module.ini`, `General.ini`, `Rates.ini` theo thông báo |
| v0.4.4 | `Feature.ini` và living-population `module.ini` theo changelog |
| v0.4.1, v0.4.2 **và v0.4.3** | `FakePlayers.ini`, `game/modules/living-population/config/module.ini` (đường dẫn thực tế cần xác nhận ở bản cài) |
| v0.3.0 | `FakePlayers.ini`, living-population `module.ini`, vùng `data/zones.xml`, `data/zone_combat.tsv` |
| Một số v0.2.x | `FakePlayers.ini`, living-population `module.ini` |
| Bản Full nói chung | **Chưa kiểm kê** — phải diff danh sách file trong gói thay vì đoán |
| v0.4.1 | `Rates.ini` **được công bố không bị patch thay**, nhưng có thêm giá trị mặc định mới |

**v0.4.3 cần kiểm tra:** `FakePlayerTradeChat = True` trở thành **mặc định** (v0.4.2 off), trong khi Shout của Town Fake Bot không tự bật lại; `QuestStallMinutes` mặc định 180 phút. **Reset Living Population không chỉ thay bot mà còn giải tán Living Clans, xóa clan records, giải phóng castle của chúng và cho bot rời player clan trước khi reset.** Không test reset trên production.

**Không chép đè `module.ini`/ `FakePlayers.ini` cũ lên mới.** Phải diff và chỉ chuyển từng giá trị cần giữ; vì setting/default mới có thể được bổ sung.

## Sau khi update (trên staging)

- [ ] So sánh cây file old/new: **added / removed / modified**.
- [ ] Tách các file có nội dung đã Việt hóa: NPC HTML, scripts, properties, hệ thống client `.dat`, font, UI, mô tả module.
- [ ] Với file đã thay ở upstream: dùng **3-way merge** (base upstream cũ → upstream mới → custom Việt hóa) thay vì chép đè.
- [ ] Khởi động server test, xem log lỗi; check NPC/quest/đồ/skill/chat Việt hóa có dấu.
- [ ] Test Living Population, clan, party/healer/pet, Shout, Olympiad, Raid, Cold Sim và `.alt` Summoner.
- [ ] v0.4.3: bot nhận Party **thực sự gửi invite/tới người chơi**; lời hứa sai biến mất; `/invite BotName` từ xa; healer tốc độ niệm chậm cast xong.
- [ ] v0.4.3: Trade Chat Town Bot mặc định **True**, class/pet quest kẹt được giải quyết sau timeout và side quest bị bỏ.
- [ ] v0.4.3: kiểm tra save town stock, market, clan, siege, raid độc lập với file `LivingPopulation.json` đang bị chương trình khác mở (chỉ thử khóa file trên staging).
- [ ] v0.4.3: nếu định **Reset Living Population**, backup và chụp snapshot castle/clan/unit/records trước; kiểm thử các tác động lên staging.
- [ ] v0.4.3: lời mời vào **Royal Guard / Order of Knights / Academy** đưa bot vào đúng unit.
- [ ] v0.4.5: test Castle tax/manor/mercenaries, đấu giá/đánh Clan Hall, tiến trình Noblesse/Olympiad/Hero, player autopilot rewards, Dyes/Augment/Fishing; test custom buylists với `CustomBuyListLoad=True` nếu có, rates mới; các lỗi pathfinding/cursed weapons/Queen Ant. [Checklist](RELEASE-LIVING-WORLDS-0.4.5.md).
- [ ] v0.4.4: thử Seven Signs/Festival, Party Matching/Private Stores/Manufacture, hot/cold bot, pets/mounts, Grand Boss policy, gear legality, crawl các sub-area và memory after long sessions. [Checklist chi tiết](RELEASE-LIVING-WORLDS-0.4.4.md).
- [ ] Chạy đủ lâu để kiểm tra lag; Stop server, chạy lại, xem DB và nhân vật/bot còn đúng.
- [ ] Thử Fermata/746 **sau khi** Interlude client chuẩn đã qua smoke test.
- [ ] Đánh dấu kết quả [OBSERVED] kèm version + thiết bị + bước tái hiện.

## Khi cập nhật v0.4.2 → v0.4.3

- [UPSTREAM] Nếu cách **hơn một phiên bản**, dùng gói **Full**, không chỉ patch.
- Backup kỹ `FakePlayers.ini`, living-population `module.ini` và **database**. Sau khi patch, xác minh default Trade Chat và giá trị quest stall.
- Bản sửa **không phải** giấy bảo đảm rằng mọi dữ liệu Việt hóa được giữ nguyên: vẫn cần diff package; với bản Full phải kiểm kê danh sách file bị ghi đè thực tế.

## Rollback (không được phép làm kiểu nửa vời)

1. Dừng server ở staging hoặc production đúng cách.
2. Restore **cả server files + database tương ứng cùng thời điểm backup**, tránh mix schema DB mới với server cũ.
3. Restore client/config/mod nếu đã thay đổi; khởi động test với một player.
4. Bảo toàn log lỗi và báo cáo riêng để điều tra, không xóa log/backup có ích.
5. Không cho client nhiều máy kết nối vào lúc rollback chưa hoàn tất.

## Lưu ý liên quan Interlude+
Bản alpha v0.4.6 có **installer backup file nó thay** nhưng không thay thế được backup server/database thủ công. Client pack **chỉ hướng đến Archive Client**; không cài thử trên server Việt hóa chính.

## Việt hóa 1.0.3 / v0.4.9 đã triển khai
[OBSERVED] Xử lý config-updates bằng merge ba chiều, không để startup áp lại; giữ override, nhận mặc định mới nếu chưa đổi. Chỉ backup/xóa teleporter others/30162.xml đúng hash, giữ bản ở IvoryTower. Giữ AI Việt compatibility entry và kiểm tra wiki/news; runtime bản chính đã sửa đường Python hỏng. [Báo cáo](RELEASE-SHARE-1.0.3.md).
