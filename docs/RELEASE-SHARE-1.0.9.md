# Việt hóa 1.0.9 / Living Worlds v0.5.13

Chủ dự án chọn1.0.9 và yêu cầu kiểm tra Blessed Spiritshot/Soulshot, Duelist không nhận7333, Subclass không đổi được, đồng thời báo AI cũ cứ chờ Ollama. Gói tích lũy từ full1.0; giữ toàn bộ save, Việt hóa, AI gemma3:12b, cấu hình riêng và buff120 phút.

## Cập nhật chính thức

[UPSTREAM] v0.5.13 công bố69 sửa lỗi trên68 quest, trao đồ nhiệm vụ đúng người giữ quest trong party, nhiều sửa client Classic và API module. [Feed chính thức](https://updates.l2livingworlds.space/releases.json).

[OBSERVED] Patch server9557452 byte,87 tệp khácv0.5.12. Rà128 mục core mới/đổi,3633 mục sau gộp. Không đổi INI. Gộp UI và3 fixture bản địa hóa bằng ba chiều: AbstractSagaQuest, SongOfTheHunter, SeductiveWhispers. Giữ159 guard; không chép lại script cũ che sửa native. Đưa toàn bộ script native đổi vào payload. Ba trang HTML đổi action đã có bản Việt tương ứng, gồm trang mới Ghost Chamberlain/teleport. Chỉ sửa nhãn và hướng dẫn giao diện; giữ menu World, buffduration, schema/key và hành vi lưu. Thêm bản dịch Enchant/cảnh báo/yêu cầu tặng đồ chờ server.

Classic client cumulative là gói riêng, không có asset trong feed server lần này. Không chép P110 cũ vào Interlude và không khẳng định đã cập nhật/chơi thử Classic client mới.

## Các báo lỗi

- AI cũ: đã tái hiện trên máy chủ chính. FPC brain gọi11444, Ollama thật chạy11434 nên ConnectionRefused và chờ mãi. Thêm ollama_endpoint.py: giữ OLLAMA_URL/OLLAMA_HOST hoặc địa chỉ tùy chỉnh; nếu không chỉ định, tìm hai cổng loopback của bộ cài. Khi dịch vụ đến trễ, đồng bộ cả URL preload và OpenAI client khi thử lại.18 ca resolver/autostart không cần model/network (kết quả cuối bên dưới). Bản gốc đã backup, sửa nguồn AI/hashes, khởi động lại riêng AI; gemma3:12b nạp51 giây và Flask5000 hoạt động. Không sửa.env/model/save. Bản tách Việt hóa được đồng bộ trong lượt cài1.0.9 sau cùng.
- Duelist: giữ sửa spawn của1.0.8.1. Kiểm thử native hiện đi qua hạ quái, trao đúngamulet, cond8→9, bia nhận/thu item và cond10. Native yêu cầu ngoài party và đúng chủ tự kết liễu; GM thêm7333 không đổi cond. Thêm cảnh báo sớm và không gọi một trận chắc chắn không nhận thưởng khi đang có tổ đội; thêm giải thích khi vào đội sau lúc gọi. Không xóa yêu cầu solo hoặc cấp vật phẩm/bỏ qua quest.31 Saga/527 ca native qua. Sửa Saga của upstream lần này chỉ là trạng thái ally ở trận cuối, không phải nhánh trao7333. Test of the Duelist (nghề2) khác Saga of the Duelist (nghề3).
- Subclass: chưa tái hiện lỗi với hai quest đã ghi nhận COMPLETED.8 ca native đi qua phần nhận thưởng cuối của Reorin, uống thuốc/chốt quest tại Ladd, NPC học/chuyển subclass hợp lệ và trở lại lớp chính. Có Elixir trong túi chưa phải completed; học mới khác đổi lớp đã học. Sửa lời dịch menu/fail, bổ sung điều kiện75, quest, túi dưới90%, tải trọng, pet, casting và giới hạn số lớp. Không mở Subclass miễn quest hoặc giả trạng thái hoàn thành. Chưa có save/tên NPC/thông báo cụ thể của người báo để kết luận nguyên nhân riêng của họ.
- Đạn: native Auto packet bật/tắt, kết thúc kỹ năng và nạp lại qua15 tổ hợp (Soulshot/Spiritshot/Blessed Spiritshot, D–S),150 vòng liên tiếp. Chưa tái hiện lỗi chỉ nạp lần đầu. BSS còn điện khi chỉ dùng kỹ năng vật lý nên không nạp thêm là đúng; Soulshot mới dùng cho vật lý. Không có item Blessed Soulshot riêng trong XML Interlude này. Chưa có ảnh/ID/skill/client của người báo để xác định trường hợp khác. Không tuyên bố đã sửa một lỗi nạp đạn chưa được tái hiện.

## Hướng dẫn và kiểm thử

.lenhgame → Nhiệm vụ có trang Subclass, Saga/Iron và SS/BSS; bot có câu trả lời cùng nguồn với tính cách/ngôi xưng cũ. Không giả biết tiến độ quest của người chơi. Bộ cài vẫn full1.0 + một ZIP1.0.9, hỗ trợ1.0.8.1; không phát hành micro-patch bắt cài theo chuỗi.340 payload; mọi INI giữ hash so với1.0.8.1. Kết quả QA/cài/publish cuối ghi bên dưới sau khi hoàn tất.

Giới hạn: kiểm thử cô lập/synthetic actors và callback native không thay thế toàn bộ lượt chơi từng quest, client Classic, inference AI trong game hoặc soak dài.69 sửa quest là công bố upstream, không phải69 tuyến đã tự chơi hết.

## Kiểm tra AI thực tế bổ sung — 05/12/2026

Nguồn canonical address_vi đã hỗ trợ mode nhưng bản chính E:\L2 vẫn giữ helper cũ, do các lượt cập nhật trước chỉ áp delta giữa hai portable ZIP. Đã backup và đồng bộ helper mode-aware vào bản chính và nguồn tách: hết lệch chữ ký instruction(name,mode)/apply(text,name,mode). Không sửa giới tính đã lưu. Bổ sung kiểm thử Flask thật qua6 kênh chat với model giả, bao cả call_llm wrapper, lớp hậu xử lý, ngôi xưng và block startup. Các kiểm thử này không chạm memory người chơi hoặc gọi model/network.

Khi Ollama bị tắt, startup có thể bật sẵn binary cục bộ đã cài nếu đang dùng địa chỉ mặc định, mở nền không có cửa sổ, giữ thư mục model hiện có và không pull/tải model. Cấu hình OLLAMA_URL/OLLAMA_HOST hoặc endpoint tùy chỉnh vẫn được tôn trọng; portable Play vẫn tự quản lý cổng riêng11444.18 ca resolver/autostart dùng process giả qua. Không khẳng định mọi lời AI đã được kiểm thử bằng model thật.

## Kết quả chốt gói — 05/12/2026

## 1.0.9 / v0.5.13 — 05/12/2026

[Patch tích lũy](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.9-build-12) · [QA và giới hạn](RELEASE-SHARE-1.0.9.md). GitHub Actions build12 đã build/publish thành công từ `b145e68d64b6bcb11dd9a13a086e9e4458631c4f`; digest/size asset khớp ZIP local, không tải lại ZIP để kiểm tra. 340 payload, SHA256 `34c28d232a6c472f1d5f58c8c3b7c07ffc0805b62f38244ef66fa16c7fed212b`. Một full1.0 + một patch mới nhất; giữ save, Việt hóa, AI gemma3:12b, cấu hình riêng và buff120 phút. Upstream công bố69 sửa trên68 quest; không khẳng định đã tự chơi hết. Native31 Saga/527 ca, shot15 tổ hợp/150 vòng, Subclass8 ca; chưa tái hiện lỗi auto BSS hoặc lỗi Subclass của người báo. Không bỏ điều kiện solo/quest, không phát item. AI sửa lệch cổng Ollama, tự bật binary đã cài khi phù hợp và đồng bộ address helper cũ của main.18 ca endpoint/startup và6 kênh Flask với model giả. Main556 protected hashes và demo505 khớp;437 save files mỗi bản giữ nguyên trong lượt cập nhật offline, demo giữ437 qua delta AI cuối. Main hiện chạy lại nên không so hash DB đang hoạt động với mốc offline. Classic client mới chưa cung cấp; gameplay đầy đủ/AI chat bằng model trong game/soak chưa kiểm thử.


Local ZIP: E:\L2-Phat-Hanh\L2-VietHoa-Patch-1.0-len-1.0.9.zip, 14.551.973 byte. Bản nháp nội bộ e69bb52c chưa phát hành được cất trong draft-history; chỉ SHA34c28d... là bản public1.0.9. Các bản cũ đã phát hành không đổi.

Kiểm thử bổ sung:928 script compile; native6 modules, loot23, buff9;8 ca cmd.exe từ ZIP và PowerShell5.1/BOM; installer nâng cấp/lặp lại/rollback; UI92 id, World buffduration/search/theme, lưu180/90 và reset120 đều qua. Native/UI không đổi payload sau delta2 tệp Python cuối; báo cáo native được giữ kèm bằng chứng hash, rồi Actions build12 chạy lại độc lập trên ZIP cuối. Source/CI sử dụng Flask3.1.3 cho kiểm thử API thật với model giả.

Backup main: E:\L2\backup\truoc-v0513-20261204-234640; AI helper bổ sung: E:\L2\backup\ai-contract-20261205-001133. Demo backup nằm trong Sao-luu-cap-nhat. Nguồn tách E:\L2-VietHoa\versions\v0.5.13-vi đã đồng bộ. AI thật nạp gemma3:12b19 giây, Flask5000 sẵn sàng; nguồn news bên ngoài có URLError do mạng máy, không khẳng định tin mới đã cập nhật.

Mã nguồn phát hành được tạo trên head remote77c8618... để giữ4 commit nghiên cứu mới; không force push. Local20dc4bc/e644644 có cùng phần nguồn nhưng ancestry khác; khi mạng Git hồi phục, fetch remote main rồi hợp nhất thay vì force đè. Các tài liệu nghiên cứu trước tích hợp tiếp tục là lịch sử, không phải trạng thái phát hành hiện tại.
