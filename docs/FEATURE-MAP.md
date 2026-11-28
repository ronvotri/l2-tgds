# Bản đồ hệ thống Living Worlds

## Thay đổi v0.5.0–v0.5.2 [UPSTREAM / NOT RUN]
- **Living economy:** hunter giữ/bán loot, crafter mua nguyên liệu; shop [Offline] khi bot đi săn; Market trên Community Board lọc/search/radar; player đặt tối đa 5 buy orders hiệu lực 48h, bot đáp ứng; bot trade shop player. Giá động, shot stalls, AA refill; economy mặc định bật, TownCrowd off giữ stalls.
- **Raid/quest/gear:** raid mặc định 75%, simulation thắng trước khi đi, clan goals, focus boss; class quest lần 2 từ lv36, giữ quest kills, không nghỉ, empty-zone knowledge; mage hồi MP và mua vũ khí đúng grade.
- **Party:** Clan bot vào party theo yêu cầu; healer/buffer hỗ trợ PvP, sing/dance/buff all giữa trận, mage dance/fighter songs/no songs/songs on, không tan đội khi nghỉ, không auto potions duel.
- **Classic 110** song song Interlude (cùng character, login 12306); hotfix 0.5.1 Clan và 0.5.2 shots; vẫn cần QA. **KoboldCPP** là backend AI chat tùy chọn, không thay thuật toán săn quái.
- Monitor economy, clan tithe tối đa 50%, reset population khuyên nhưng không bắt buộc. [Chi tiết](RELEASE-LIVING-WORLDS-0.5.0-0.5.2.md).


> Mục đích: tránh nhầm **AI chiến thuật server**, **AI hội thoại** và **NPC giả lập** khi lập kế hoạch phát triển.

## Các loại nhân vật

| Tên | Vai trò | Tình trạng theo changelog |
|---|---|---|
| **Living Population** | Cộng đồng bot tiến triển riêng: lên cấp, săn quái, đồ, tiền, quest, party, clan | Từ v0.2.x; mở rộng xã hội v0.3.8/v0.4.2; v0.4.3 sửa quest bị kẹt; v0.4.4 thêm bãi săn, crowd learning, Party Matching, Seven Signs; v0.4.5 Castle/Clan Hall/Olympiad/Noblesse |
| **Town Fake Players** | Nhân vật tạo không khí thành phố, shop/trade | Có cấu hình FakePlayers.ini; v0.4.2 say/shout/trade tắt mặc định; **v0.4.3 trade bật True**, shout vẫn dành cho living bots |
| **Field Phantoms** | Bot săn ngoài đồng riêng; không đồng nghĩa Living Population | Có công tắc PhantomFieldHunters (mặc định off từ v0.2.6) |
| **Party Phantoms / Support Buddies** | Đồng đội đi cùng người chơi, heal/buff/combat | v0.4.1 nâng cấp chăm toàn bộ party/pet |
| **.alt / Account Companions** | Nhân vật phụ tài khoản được dùng như đồng đội (module) | Lỗi summoner được đề cập và sửa ở v0.4.2 |
| **Brain / Ollama** | Lớp tạo/hiểu hội thoại tùy chọn | Không phải hệ thống tạo chiến thuật săn quái |
| **Iron Bot** | Bot trợ giúp cộng đồng Discord | Không chạy gameplay; fingerprint theo phiên bản repo để tránh trả lời lỗi thời |

## Chu kỳ đời sống bot

- **Khởi đầu và lên cấp:** bot sinh theo đợt, chọn khu săn theo level, dùng teleport, học kỹ năng, thay gear, làm nhiệm vụ (kể cả class/side/pet/Saga), có kho riêng. **v0.4.3:** quest hunt bắt đầu gần quái nhiệm vụ; class/pet quest không tiến triển quá 3 giờ sẽ được giải quyết theo timer và nhận thưởng, side quest bị drop.
- **Kinh tế:** loot thật đi vào kho/chợ; bot mua bán thành phố, đặt gear từ Sateya, craft, trao đổi vật phẩm qua cửa hàng cá nhân; Giran là trung tâm hàng dư.
- **Đồng đội:** living bots tự party, chọn vai trò, raid boss; người chơi có thể tìm party trong Shout. Bot mời người chơi bằng whisper trước, chênh tối đa 10 level (v0.3.9). **v0.4.3:** khi bot nhận lời Party, nó thực sự gửi invite, đi bộ/teleport đến player (có trả tiền Gatekeeper), hoặc đứng đợi khi player hẹn tới; `/invite BotName` dùng từ xa. Lời hứa không có party thật sẽ bị chặn.
- **Clans:** bot thành lập/gia nhập/đóng góp, lên cấp clan, clan warehouse, raid, siege, academy/sub-unit; v0.4.2 nhớ quan hệ, chiến tranh, liên minh, thù hận.
- **Giao tiếp:** ~1700 câu thoại/mảnh hồ sơ được chuẩn bị sẵn giúp bot phát biểu ngay cả khi tắt Brain; trả lời thông tin dựa trên sự kiện thật. Các mẫu nhận diện tiếng Việt chưa được xác minh.
- **Offline/out of sight:** **Cold Sim 4.0** (v0.3.8) cho bot ngoài tầm nhìn chiến đấu với quái thật, loot thật, party có tank/heal/buff; thiết lập về mô hình cũ: `ColdModel = 2`.
- **Nghỉ ngơi:** v0.4.1 có bot thoát ra trong giờ nghỉ (mặc định khoảng một nửa số bot đang nghỉ), số còn lại đi dạo.

## Điều kiện cấu hình có thể gây hiểu nhầm

| Thiết lập/tính năng | Ý nghĩa |
|---|---|
| `PopulationSize` / Number of bots | Số bot trong quần thể; v0.4.2 công bố mặc định 500, trước đó 100 |
| `All bots live` | Bot hoạt động ở thế giới theo cơ chế nặng tài nguyên; **không mặc định bật** |
| `PhantomFieldHunters` | Phantom săn ngoài đồng; khác Living Population; mặc định off từ v0.2.6 |
| `FakePlayerTownFollowsLivingPopulation` | Town fake bot cấp/grade tương ứng thế giới đang phát triển |
| `FakePlayerTradeChat` | Town Fake Bot Trade Chat: **off ở v0.4.2 → True mặc định từ v0.4.3**; Shout Living Bot vẫn giữ riêng |
| `QuestStallMinutes` | v0.4.3: mặc định **180 phút** không tiến triển sau khi săn; class/pet quest hoàn thành theo timer và có thưởng, side quest bỏ |
| `PhantomSkillFallbackMode = HYBRID` | Về hành vi fallback skill cũ của phantom (v0.4.1) |
| `DowntimeLogoutPercent` | Tỷ lệ bot nghỉ thì log off |
| `ColdModel = 2` | Trở về mô hình mô phỏng cũ thay vì Cold Sim 4.0 |

**Lưu ý:** Reset Living Population **v0.4.3** đồng thời giải tán toàn bộ Living Clan, giải phóng castle và xóa clan records; bot nằm trong clan player rời đi trước. **Không thực hiện trên thế giới chính mà chưa backup.**

Tên cài đặt phụ thuộc phiên bản. Không đưa cấu hình cũ nguyên xi vào server mới mà chưa kiểm tra mặc định mới.

## QA quan trọng ở v0.4.3
- Healer cast chậm (WIT thấp, slow/no gear) giờ được phép niệm hết `Heal`/`Greater Heal`/`Greater Group Heal`, cả .alt và recruited bots.
- Save town stock/market/clan/siege/raid không bị bỏ qua chỉ vì `LivingPopulation.json` đang mở/khóa.
- Bot được mời vào đúng Royal Guard, Order of Knights hoặc Academy thay vì ép vào main clan.

## World & hoạt động từ v0.4.4 [UPSTREAM]
- **~50 bãi săn mới** và chia vùng lớn thành sub-area theo level/loại quái/tầng; bot đi giữa sub-area bằng chân, không cần về town qua Gatekeeper.
- **Crowd learning**: quan sát bãi từng săn, thông tin clan/party/láng giềng, giờ đông; bot tìm party khi vùng đông, bám bãi ít nhất **30 phút** và chỉ đổi khi có bãi rõ ràng tốt hơn.
- **Seven Signs**: bot chọn Dawn (clan/alliance giữ castle), Dusk (không); 6 Catacombs, 8 Necropolises; đổi seal stones thành AA; bot không vote seal; Festival party bot >=5 cùng phe, **không tính điểm theo mặc định**; Mammon unseal gear khi có lợi.
- **Towns**: bot AFK mở Private Buy/Sell Stores, dwarf crafters mở Manufacture Store phí **10%**, bot mua shots. **Hot Bots** vào Party Matching/party rooms; Cold Bots có thể chuyển Hot để nhập party đang có Hot Bot.
- **Pets**: Hatchling→Strider, castle lords dùng Wyvern, baby pets (Buffalo/Cougar/Kookaburra), Beast Farm, warehouse giữ pet items.
- **Boss**: bot có thể đánh **8 Grand Boss khi player vắng**; `BotGrandBosses=True` mặc định, đặt False nếu muốn giữ boss cho người chơi (cần backup trước).
- **Performance**: theo changelog đã fix hidden bot copies trong hate lists, buff timers và caches tăng vô hạn; cần kiểm thử soak 6–24h. Xem [v0.4.4 đầy đủ](RELEASE-LIVING-WORLDS-0.4.4.md).

## Clan, Castle và nhân vật cấp cao ở v0.4.5 [UPSTREAM]
- **ClanCastleOps/CastleMercenaries/BotManor**: bot Clan quản trị thuế, Manor, phòng thủ/thuê lính ở Castle; Manor tại castle vô chủ không bán seed hay mua crop theo retail, `ManorSteward=True` khôi phục stock Manor mọi Castle.
- **ClanHalls/HallSieges**: đấu giá và sử dụng Clan Hall; đánh Fortress of Resistance, Devastated Castle, Fortress of the Dead, Rainbow Springs, Bandit Stronghold, Wild Beast Reserve; bot để yên hall của Clan người chơi hoặc đã được Clan người chơi đăng ký; save siege qua restart.
- **ClanSkills/AcademyGraduates**: dùng Clan Reputation học Clan Skills; bot tốt nghiệp Academy chuyển vào main clan nếu còn slot.
- **NoblessePath/ColdOlympiad/HotOlympiad/BotHeroes**: bot thực hiện tiến trình Noblesse; bot Cold đấu Olympiad mô phỏng, Hot tham gia queue thật; Hero bot dùng đúng vũ khí và Hero Chat.
- **BotDyes/BotAugmentation/BotFishingRewards**: Dyes, Life Stones, thu hoạch cá/rương, mở rộng Inventory/Storage.
- **RaceShareHuman/Elf/DarkElf/Orc/Dwarf**: tỷ lệ chủng tộc của **bot sinh mới**, chưa có chứng cứ tự đổi bot hiện hữu; `NamedBots=False` tắt ba bot tên riêng.
- **General.ini**: `CustomBuyListLoad=False` mặc định, có custom buylist thì phải bật True sau cập nhật; Rates.ini có bộ lọc never-drop/No skill books và chỉ tăng lượng đồ stackable.
- **Fixes**: Elven Village deck, Heretic Catacomb nhiều tầng, Zariche/Akamanah bot không đứng town, Queen Ant ưu tiên Nurse Ants; giảm startup XML warnings.

Tài liệu đầy đủ: [v0.4.5](RELEASE-LIVING-WORLDS-0.4.5.md).

## Hotfix v0.4.7-patch — dungeon và tiến trình tân thủ [UPSTREAM]
- Living Bot trong Party theo người chơi vào **Elven Ruins**, dùng Gatekeeper có phí, đến entrance phía **bên trong**. Bot/quái không còn bị mắc trên mặt đất phía trên **Elven Fortress** hoặc đáy biển phía trên Elven Ruins; bot không chase quái khác tầng.
- Bot rời newbie area khi quái yếu: Human Talking Island và Dark Elf **lv9**, Orc/Dwarf **lv10**, Elf **lv11**. Bot lv5+ khi bãi đông chuyển qua fields thay vì đồng loạt tìm Party.
- Living Bot Party có giới hạn thành viên theo level: **3 (<20), 5 (20–39), 7 (40–51), 9 (52+)**; nếu vượt giới hạn thì thành viên **cao level nhất rời trước**. Chưa chắc chắn quy tắc tương tự áp dụng cho Party player-only.
- Cần test staging và kiểm tra bản Việt hóa; [chi tiết](RELEASE-LIVING-WORLDS-0.4.7-PATCH.md).

## Cấu hình UI, Clan và Launcher v0.4.10 [UPSTREAM · PARTIAL]
- **Community Board**: Tự ẩn nút của các dịch vụ tắt (Buffer/Merchant/Gatekeeper/Delevel/Premium); thêm hide list cho tên nút, bao gồm tab module; chỉnh trong Control Panel → Community Board. Chưa biết tên option `.ini` chính xác.
- **Clan cooldown**: `DaysBeforeAcceptNewMemberWhenDismissed` trong `Player.ini` tính số ngày phải đợi sau khi dismiss thành viên trước khi nhận người mới; `0` tắt chờ, default giữ luật cũ (không rõ số ngày).
- **Launcher**: Modules panel chia core modules và modules người dùng; cần `LivingWorld.exe` mới từ release page.
- **Update config**: patch công bố backup các file cấu hình đã chỉnh vào `config-backup\\before-v0.4.10\\` và bảo toàn giá trị tùy chỉnh. **Chưa QA; backup config không thay thế bản sao server/DB.** [Chi tiết và checklist](RELEASE-LIVING-WORLDS-0.4.10-PARTIAL.md).

## Các giả thuyết cần kiểm chứng trên một world mới

- [UNKNOWN] Có thể bắt đầu **toàn bộ** living bots tại level 1 cùng nhân vật mới hay không?
- [UNKNOWN] Có tùy chọn giới hạn tốc độ lên cấp/sức mạnh của bots so với player không?
- [UNKNOWN] Tần suất clan war/alliances thực tế ở population 100, 200, 500 là bao nhiêu?
- [UNKNOWN] Các câu hỏi Shout tiếng Việt có được hệ thống mẫu định tuyến đúng hay không?
- [UNKNOWN] CPU/RAM và lưu DB khi 500 bot + Cold Sim 4.0 + AI Brain + nhiều client LAN?
- [UNKNOWN] Kết quả thực tế khi dùng client Việt hóa/Fermata/Interlude+ với hệ thống guild/chat/quest mới?

## Hướng phát triển đề xuất [PLAN]
Thay vì can thiệp thẳng vào AI upstream:
1. Làm bộ **world telemetry** nhỏ: snapshot số bot theo band cấp, số clan, số party, raid/siege/war và giờ online.
2. Tạo bộ **benchmark có kịch bản** chạy với các cấu hình 100/200/500 bots và Ollama on/off.
3. Tạo **smoke tests** cho Việt hóa, quest, shop, clan, party, Summoner, client 737/746/Fermata.
4. Chỉ xem xét module đồng bộ tiến trình nếu log cho thấy bot vượt người chơi quá nhanh và upstream chưa có cấu hình tương ứng.
