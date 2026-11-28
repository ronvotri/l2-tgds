# Việt hóa 1.0.4 — Living Worlds v0.5.2

**1.0.4 là bản kế tiếp SAU 1.0.34**, theo yêu cầu chủ dự án ngày 29/11/2026. Không sắp thứ tự bằng từng phần số phiên bản. Có bản đầy đủ 1.0 hoặc 1.0.x đã phát hành chỉ cài patch cộng dồn mới nhất này. Giữ nguyên ZIP 1.0, 1.0.34 và các patch cũ.

## Nội dung đã tích hợp

- [OBSERVED] Cài core **GameServer.jar và LoginServer.jar v0.5.2** lên bản chính và demo; giữ Interlude Việt hóa. Đối chiếu feed và ZIP 0.5.0/0.5.1/0.5.2: gói 0.5.2 chứa đủ đường dẫn của hai gói trước; CRC qua. Các core mới giữ hook locale/HTML fallback, menu Việt, chat aliases và nhặt hộ; không chép JAR 0.4.10 cũ lên 0.5.2.
- [UPSTREAM] Chợ Living bot, cửa hàng khi bot đi săn, đơn thu mua người chơi trên Alt+B, giá biến động, cải tiến raid/gear/quest/party. Việt hóa giao diện chợ, thông báo đơn mua, thiết lập kinh tế mới và phản hồi lệnh boss/song.
- [OBSERVED] Giữ lớp UI cấu hình Việt và tùy chọn nhặt hộ/Raid Curse, gộp default mới với cấu hình người dùng. Mặc định raid mới 75% được nhận khi chưa chỉnh; cấu hình riêng tiếp tục được giữ qua installer.
- [OBSERVED] AI giữ Ollama/gemma3:12b và entry Việt hiện có, wiki/tính cách/quan hệ/xưng hô. Gộp wiring lựa chọn KoboldCPP và menu setup mới; giữ hook chạy Python đóng gói ở `--auto`. Không tự đổi backend, model hoặc gọi cloud. Chưa chuyển toàn bộ entry Việt sang framework brain_service upstream mới.
- [OBSERVED] **Không reset Living Population hoặc database.** Khuyến nghị reset population của tác giả chỉ là lựa chọn, không được đưa vào installer. Không cài Classic client hoặc chép system/font chéo protocol.

## Wiki/lệnh bot mới

Mở `.lenhgame`. Hướng dẫn trong game và catalog bot được bổ sung cùng lượt:

| Lệnh / tính năng | Hướng dẫn |
|---|---|
| `focus boss` | Chat Tổ đội; ưu tiên boss thay vì lính |
| `mage dance`, `fighter songs` | Chọn dance cho pháp sư / song cho nhóm vật lý |
| `no songs`, `songs on` | Tắt/bật duy trì bài hát trong trận |
| `sing`, `dance`, `buff all` | Có thể yêu cầu giữa giao chiến nếu bot có skill, đủ MP và trong tầm |
| Alt+B → Chợ → Đơn của bạn | Đặt ở thành, giữ Adena trước; tối đa 5 đơn/48 giờ, nhận hàng tại thành đặt đơn; tên item tiếng Anh hoặc ID, không đặt món NPC có bán |
| Hỏi về Warlock | Bot giải thích vị trí GM, ID 14 và lỗi tên dịch cũ |

Không cần bật/tắt wiki: mỗi tin được phân loại riêng. Các câu `focus boss`/`mage dance` thực sự không bị FAQ nhận nhầm thành câu hỏi. Điều kiện thực thi lệnh vẫn do server quyết định, không phải lời hứa của AI. Đã bổ sung buff hỗ trợ và Dance/Sing mặc định 2 giờ; xem mục bên dưới.

## Sửa và rà class GM

[OBSERVED] Warlock không bị mất khỏi server: nút `admin_setclass 14` tồn tại trong trang Human Mage, nhưng bản dịch cũ ghi **Ma thuật sĩ**. Đã giữ tên class tiếng Anh trên cả 9 trang chuyển nghề GM. Rà theo `classList.xml`: **89 class, 89 nút, không thiếu ID, không trùng ID**, đường dẫn các trang tồn tại; Warlock 14 → Arcana Lord 96 đúng dữ liệu. Các chữ viết tắt gốc như `Elem. Summoner` là nhãn upstream theo kích thước nút, không phải class bị thiếu.

Đổi nghề GM cần chọn đúng nhân vật làm mục tiêu. Lượt này không đổi class, cấp độ hay quest của nhân vật người chơi. Phạm vi rà là bảng GM, không coi mọi quest chuyển nghề đã được chơi thử.

## Kiểm chứng và giới hạn

| Kiểm tra | Kết quả |
|---|---|
| Java scripts + module sources | 928 script biên dịch; JVM/hook và parser tìm đội/mana/trade qua |
| Main/demo startup | Đủ 6 module, 0 refused, log lỗi game mới rỗng; đăng ký login thành công |
| Nhặt hộ native | 23 ca inventory thật trên demo: Phantom/Living, mọi chế độ chia/spoil/Adena, không người nhận, bật/tắt; actors/items QA dọn, source tạm đã bỏ |
| Installer | Fixture 1.0 thật và 1.0.1/1.0.2/1.0.3/1.0.31/1.0.32/1.0.33/1.0.34 → 1.0.4 cho payload giống nhau; cài lặp, cấu hình riêng, default mới, drift/downgrade, lỗi ghi/rollback qua |
| Save | SQL main sao lưu có dấu hoàn tất; inventory Lonelybaby 156 dòng item giữ nguyên. 437 tệp demo database/memory/address giữ nguyên tại bước cài, archive trước cài đã xác minh từng hash |
| UI | Edge headless không lỗi JS; nút nhặt hộ/Raid Curse và các thiết lập kinh tế mới có Việt hóa |
| AI | Demo HTTP hỏi chợ thành công sau warmup model thật. Main `setup_brain --auto` chạy đúng Python đóng gói và trả HTTP FAQ; warmup chỉ tắt ở tiến trình QA đó. 28 ca FAQ API ở 7 chế độ qua cho mỗi wiring Ollama/KoboldCPP; không cần provider cho FAQ |
| Artifact | CRC và mọi payload SHA256 qua; không DB/save/player memory/model/.env trong patch; payload portable cổng AI đúng |

[NOT RUN] Chưa chơi thử client hoặc Classic 110, chưa chạy mọi giao dịch Market/đơn mua, raid/quest thực tế hay economy soak. KoboldCPP chỉ kiểm tra config/API wiring, chưa chạy model KoboldCPP thật. Việc startup/hook/loot qua không chứng minh toàn bộ thị trường mới cân bằng hoặc mọi câu AI đúng.

Main auto-start có bước warm model trước khi mở HTTP nên có thể cần chờ; lỗi hook Python do upstream ghi đè đã được phát hiện và gộp lại. Không thay cấu hình warmup của người chơi.

## Cài đặt, sao lưu và phát hành

Giải nén cạnh `CHOI-NGAY.bat` và `Du-lieu`, chạy **CAP-NHAT-1.0.4.bat**, chờ thông báo xong rồi mở lại game. Installer lưu/tắt dịch vụ và sao lưu file trước khi ghi. Không dùng updater upstream ghi đè trực tiếp bộ portable Việt hóa.

Main backup: `E:\L2\backup\truoc-v052-20261129-001122` (SQL + files-before.tar). Demo world backup `Sao-luu-cap-nhat/world-before-v052-*`, archive từng file đã đối chiếu; installer backup `Sao-luu-cap-nhat/1.0.4-*`. Lớp dịch riêng chuyển sang `E:\L2-VietHoa\versions\v0.5.2-vi`. Các bổ sung AI runtime/provider/class FAQ có bản sao nhỏ riêng. Muốn rollback sau khi đã chơi cần đối chiếu SQL/world tương ứng; không chỉ chép JAR cũ trên DB mới.

ZIP **L2-VietHoa-Patch-1.0-len-1.0.4.zip**: 11.161.867 byte; SHA256 `258e819737fb566a2a11b37846b9d6a5db05d032b49a93a01b10db038c09246e`. Game/AI binaries và save phân phối riêng, không đưa lên GitHub.

Nguồn: [release feed chính thức](https://updates.l2livingworlds.space/releases.json), [patch v0.5.2](https://updates.l2livingworlds.space/releases/v0.5.2-patch/L2J-Offline-Patch.zip), [nghiên cứu 0.5.x](RELEASE-LIVING-WORLDS-0.5.0-0.5.2.md), [hướng dẫn 1.0.34](PLAYER-HANDBOOK.md). Các mục [OBSERVED] trên dựa vào QA cục bộ 29/11/2026, không chỉ changelog.

## Bổ sung cùng 1.0.4 — buff 2 giờ (29/11/2026)

[OBSERVED] Revision `buff-duration-20261129`: 66 buff hỗ trợ thông thường và 26 Dance/Sing được đặt **7.200 giây / 120 phút** bằng cơ chế native `EnableModifySkillDuration` + `SkillDurationList` trong Player.ini. Không sửa XML skill hoặc JAR.

Bảng cấu hình có trang **Thời lượng buff** trong nhóm Thế giới. Hai ô số phút cho buff và Dance/Sing, từ 0 đến 1440; 120 = 2 giờ, 180 = 3 giờ. Nhập 0 để bỏ override riêng nhóm; tắt công tắc để dùng thời gian gốc toàn bộ. Lưu rồi khởi động lại server; buff đang tồn tại cần buff lại. Thời lượng không làm buff vĩnh viễn, không bảo đảm còn sau chết/cancel, không đổi MP/cooldown.

Ô phút là khóa UI ảo, đọc/ghi các ID đã duyệt trong SkillDurationList; không thêm khóa lạ vào INI. Hai nhóm độc lập, giữ ID tùy chỉnh khác. Nếu từng ID có thời gian khác nhau, ô trống; nhập phút sẽ đồng bộ nhóm. Khi cập nhật, danh sách duration người chơi đã tự chỉnh trước được giữ theo merge ba chiều; mặc định chưa chỉnh nhận 2 giờ.

Không kéo dài debuff, toggle, hiệu ứng kích hoạt, hồi phục theo thời gian, hero, Prophecy/Chant of Victory hoặc Dance of Shadows tàng hình. Một số bài hỗ trợ mạnh như Siren's Dance nằm trong nhóm Dance/Sing tiêu chuẩn đã chọn. Danh sách 92 ID được rà against operateType A2, abnormalTime dương và không có cờ debuff; danh sách chính xác lưu trong báo cáo build cục bộ.

Hướng dẫn `.lenhgame` và catalog bot được bổ sung cách hỏi/chỉnh thời lượng. Main/demo đã cài; mọi thiết lập INI khác được so sánh giữ nguyên, không ghi save/model/nhân vật. Sao lưu riêng `backup/buff-duration-*` và `Sao-luu-cap-nhat/buff-duration-*`; lớp dịch riêng có metadata/asset được cập nhật.

QA: Edge headless đã kiểm tra mặc định 120, đổi 180/60 → native 10800/3600 giây, tách nhóm, 0 khôi phục, giữ ID ngoài danh sách, không ghi khóa UI ảo và từ chối số âm/quá 1440. Server thật startup sạch và kiểm tra 9 mẫu native, gồm Shield/Haste/Song/Dance/Siren 7200; Raid Curse/Dance of Shadows/Prophecy giữ gốc. Chưa chơi thử biểu tượng đếm giờ trên client.

Installer bổ sung **ini_revision_bases**: phân biệt 1.0.4 cũ (`living-worlds-052-vi-20261129`) với 1.0.4 mới. Fixture thật từ trạng thái 1.0.4 cũ đã thử cập nhật cả cấu hình mặc định và duration tự chỉnh, cài lặp INI byte-identical, giữ memory. Các payload ngoài 4 tệp buff/UI/guide/catalog giữ checksum; core v0.5.2 và 23 ca loot trước đó không thay. ZIP cũ giữ trong history; người đã tải 1.0.4 trước bổ sung cần tải lại patch mới nhất.
