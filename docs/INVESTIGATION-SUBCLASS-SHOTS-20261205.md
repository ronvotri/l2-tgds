# Subclass và Blessed Spiritshot — điều tra tiếp 05/12/2026

Trạng thái: bản kiểm tra, không thay bản phát hành build12. Chưa xác nhận nguyên nhân riêng trên nhân vật người báo; không ghi là đã sửa xong lỗi core hoặc tự bỏ điều kiện quest.

## Đã quan sát

- Dùng Interlude của bộ chia sẻ; giải mã tên item xác nhận Soulshot1463–1467 và BSS3948–3952. Không có vật phẩm Blessed Soulshot riêng trong dữ liệu Interlude này. Soulshot.int có đủ hiệu ứng D–S; chưa có kiểm thử render/animation trong client thật.
- Native server cô lập với Việt hóa và cấu hình vi:62 lớp cấp nghề2/3 có lựa chọn Subclass. Hai chuỗi bấm HTML→cache kiểm tra lệnh→RequestBypassToServer→NPC học Hawkeye chạy được cho Gladiator2 và Duelist88. Không chỉ gọi thẳng Subclass4 như test cũ.
- Hai quest234/235 nhận thưởng cuối, có startQuest/persist trước, được nạp lại bằng Quest.playerEnter từ database thử và vẫn COMPLETED. Test cũ tạo QuestState STARTED trong RAM không tạo hàng database; không dùng thất bại của fixture đó làm bằng chứng bug save.
-50 lượt MagicUseTask hit/finalizer thật, có mục tiêu, cho BSS D–S với phép sát thương1177 và hồi máu1011 đều tiêu hao/nạp lại đúng. Trước đó15 tổ hợp/150 chu kỳ,8 ca Subclass,31 Saga/527 ca qua. Chưa thay thế việc tái hiện trên nhân vật/vũ khí/kỹ năng và client của người báo.
- Khi bật MultilingualSupport, actor thử Saga chưa được setLang gây NPE trong SendMessageLocalisationData. Đã khởi tạo vi cho fixture thay vì dùng lỗi actor chưa đăng nhập để kết luận lỗi người chơi. Không thay core production ở lượt này.

## Lỗi hướng dẫn đã tái hiện và sửa

PlayerGuide có các nút items/hunting/custombots/quests/craft/subcheck/sagacheck/shots nhưng whitelist của bypass handler không cho các mục này; người chơi bấm không mở. Đã cho phép đúng8 mục và vẫn từ chối mục lạ. Kiểm tra route qua handler/HTML thật, không chỉ kiểm tra chuỗi nội dung.

`.lenhgame → Nhiệm vụ → Subclass` nay có trạng thái nhân vật thật: cấp,hai quest/cond, số lớp/cấp75,cấu hình miễn quest/Noblesse,pet,túi90%,tải trọng,casting và NPC vừa nói. Hướng dẫn phân biệt Reorin/Ladd trả quest và NPC học nghề phụ. `.lenhgame → Nhiệm vụ → SS/BSS` có vũ khí/bậc/số đạn cần, cờ charged và ID/tồn kho của Auto Shot. Làm mới chỉ đọc; không dùng đạn, cấp vật phẩm, đổi quest, sửa giới tính hoặc save.

## Phạm vi và sử dụng

Chỉ PlayerGuide.java trong payload thay đổi; core/config/INI/buff120/AI/model/client/save giữ nguyên. Vẫn cumulative full1.0 + một ZIP1.0.9, không tạo micro-patch. Giữ build12 và checksum cũ; ứng viên có checksum riêng, không đánh tráo file cũ đã phát hành.

Bản kiểm tra giúp người bị lỗi đọc đúng trạng thái trên chính nhân vật, không cần biết tên NPC hay gửi cả database. Nếu quest hiện hoàn thành, mọi điều kiện chung đạt mà NPC vẫn chặn, cần đối chiếu danh sách nghề NPC và phản hồi lựa chọn lớp cụ thể; không tự mở toàn bộ nghề hoặc bỏ điều kiện native.

Kiểm thử mới được lưu trong build/java/SubclassFlowSmoke.java, ShotFlowSmoke.java và tích hợp tools/smoke_update.py. Native smoke nạp menu Việt hóa từ payload và bật vi; test QuestState phải startQuest trước khi kiểm tra DB reload.
