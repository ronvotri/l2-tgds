# Hướng dẫn trong game và bot chỉ lệnh — 24/11/2026

[OBSERVED] Đã cài vào bản chính v0.4.10 và bản demo. Đã phát hành chính thức thành **1.0.34** theo yêu cầu chủ dự án, từ revision `player-handbook-20261124`; đây là bổ sung hướng dẫn, không phải cập nhật upstream.

## Mở và sử dụng

Gõ `.lenhgame` hoặc chọn Hướng dẫn lệnh trong cửa sổ Hành động. Mục lục có tìm đội/buff, điều khiển bot, raid, wiki, mua bán, thú, bang, nhân vật AI tự tạo, nhặt hộ, xưng hô, tiện ích và GM. Nhóm Lệnh Việt chia thành 8 trang, chứa 89 bí danh đã cài, kèm tên lệnh gốc.

Nhắn riêng một bot có kết nối AI, chẳng hạn:

- `tao bot lv1 sao?`
- `bat pet roi goi ra sao?`
- `bot nhat do ve tui sao?`
- `raid party dung sao?`
- `/moi dung sao?`

Không bắt buộc thêm từ wiki. Hướng dẫn lệnh được lấy từ bảng kiến thức đã kiểm chứng, giữ nguyên cú pháp/điều kiện. Cách mở lời theo tính cách ổn định của bot; quan hệ lạnh nhạt/thù địch vẫn chỉ cách dùng ngắn gọn, không giả thân quen. Chat riêng dùng lựa chọn ông/bà của nhân vật; kênh công cộng dùng bạn. Bot không phát thẻ hành động khi trả lời hướng dẫn. Câu lệnh thực sự vẫn do parser của game xử lý.

Chức năng này áp dụng cho các luồng AI whisper, friend, buddy, party và phản hồi người chơi ở say/shout/trade. Không biến NPC nhiệm vụ/cửa hàng cố định thành AI, không tự tạo đám đông trả lời trên kênh chung. Không thay thế dữ liệu wiki item/drop/spoil hiện có.

## Đối chiếu và bổ sung

| Nội dung kiểm tra | Nguồn tại bản cài | Thay đổi hướng dẫn |
|---|---|---|
| Nhân vật tự tạo làm đồng đội | `modules/alt-companion/MODULE.md`, `AltCompanionModule.java` | Bổ sung `.alt`, offline/còn sống/đội trưởng/chỗ trống, EXP và học skill thủ công, tiếp tế/cất nhân vật |
| Tìm đội, buff, mua bán | Hướng dẫn cũ, `brain/knowledge/97_roles_trade_vi.txt` và parser đã kiểm chứng | Giữ các ví dụ; bỏ cách nói luôn được đội 9 người |
| Raid và Raid Curse | `PhantomPartyRaidCoordinator`, `NPC.ini`, guide raid đã kiểm chứng | Làm rõ quá cấp có thể chặn cả đánh lẫn buff; nút cấu hình không chữa curse đã dính |
| Nhặt hộ | Native LootToPlayers đã kiểm chứng, schema bảng cấu hình | Bổ sung nút và phạm vi: đồ mới, luật đội, không lấy đồ cũ trong túi bot |
| Thú | `PetRoster`, `TameProfileCommand` | Gọi/cất qua `.thucuatoi`; bổ sung cho ăn, chữa thương, sổ thú và tự dùng skill |
| Xưng hô | `VietnameseAddress`, `address_vi`, `social_vi` | Bổ sung `.xungho`, phạm vi bot AI, hướng dẫn hỏi tự nhiên |
| Lệnh client Việt | Bảng 89 bí danh đã cài, cùng action ID với lệnh gốc | Thêm 8 trang theo nhóm; không tạo thêm alias mới |
| Auto Play | `AutoPlay.java`, `AutoPlay.ini` | `.play`, `.play start/stop`, chọn skills/items/potion; phân biệt `.autopilot` GM |
| EXP, offline shop | `ExperienceGain.java`, `Offline.java` và config | `.expoff/.expon`, `.offline`; server phải còn chạy |
| Lệnh phụ thuộc cấu hình | `MasterHandler`, `PasswordChange.ini`, `OfflinePlay.ini` | Ghi rõ `.changepassword` và `.offlineplay` đang tắt ở cấu hình đã kiểm tra; không tự bật |
| GM/công cụ | Hướng dẫn GM hiện có, autopilot MODULE.md/config | Trỏ `.lenhadmin` và công cụ GM; không tự cấp GM hoặc tự bật thử nghiệm |

Không coi mọi lệnh chẩn đoán/test module hay toàn bộ lệnh admin là lệnh người chơi. Sổ admin vẫn riêng. Không thay đổi quyền, rates hay cấu hình tính năng trong lượt này.

## Kiến trúc và QA

`brain/knowledge/player_guide_vi.json` chứa 27 chủ đề và bảng alias; `guide_support.py` trả lời từ cùng nguồn được dùng để bổ sung Java guide. Entry AI được gộp riêng trên main/demo, giữ nguyên cổng portable và cách xưng hô hiện có. FAQ hướng dẫn không cần gọi model; không thay model hội thoại. Mở lời có biến thể theo tính cách/quan hệ, nội dung lệnh không để model viết lại.

[OBSERVED] 24 trang Java biên dịch, đường dẫn menu/quay lại và giới hạn HTML dưới 8.000 ký tự qua kiểm tra; 996 ca gồm nhận diện câu hỏi có/không dấu, câu lệnh thực sự không bị FAQ nhận nhầm, 756 tổ hợp câu trả lời theo kênh/tâm trạng, kiểm tra thật Flask `/chat` ở 7 chế độ. Nội dung không rỗng, dưới giới hạn chat 300 ký tự, không thẻ hành động, không cần provider. Installer preflight 180 tệp qua; ZIP kiểm tra CRC và mọi payload SHA256. Không thay các payload khác, trừ thêm bảo vệ checksum cho JSON hướng dẫn trong installer.

[OBSERVED] Main/demo được sao lưu và kiểm tra toàn bộ active-patch manifest sau cài. 97 tệp cấu hình/dữ liệu theo phạm vi snapshot ở mỗi bản giữ nguyên. Không ghi database, tài khoản, player memory/address hoặc model; không khởi động/tắt phiên chơi (không có tiến trình server/AI chạy lúc cài).

[NOT RUN] Chưa chơi thử hiển thị/click trong client; chưa kiểm chứng mọi cách diễn đạt tự do. Server đang tắt; lần mở tiếp sẽ nạp Java/AI mới. FAQ mới không chứng minh toàn bộ wiki L2 chính xác.

## Phát hành và quay lui

ZIP cộng dồn 1.0.33: 10.556.828 byte, SHA256 `535def27620adc9090e27356e6f385c5c5cdd0e901e69d4f80c25a001d92c0fd`. Có 1.0 trở lên chỉ cần patch mới nhất. Bản đầy đủ 1.0 giữ nguyên. ZIP/release 1.0.33 trước sửa được giữ trong history.

Sao lưu main: `backup/player-handbook-20261124-131925`; demo: `Sao-luu-cap-nhat/player-handbook-20261124-131929`. Phục hồi các tệp đã có và active-patch metadata từ backup, bỏ hai tệp mới `guide_support.py`/`player_guide_vi.json` nếu quay lui; khôi phục metadata/lớp Việt hóa riêng từ bản sao kèm main backup. Thực hiện khi server tắt. Không phục hồi database để quay lui hướng dẫn.

Tài liệu này được cập nhật trong checkout cục bộ; đồng bộ GitHub ngày 29/11/2026 vì connector GitHub không có trong phiên.
