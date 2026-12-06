# Việt hóa 1.1 — cập nhật và điều tra bot

Trạng thái: đã phát hành1.1 build15; Windows QA/publish qua, digest khớp local. Bản công khai trước đó là 1.0.9 build12. Số bản mới do chủ dự án sửa thành **1.1**, vẫn một patch cộng dồn từ full 1.0.

## Nền cập nhật

Gộp patch chính thức v0.5.14/v0.5.15, khóa SHA256 archive v0.5.15 `d6014ab740c3d97f544c0a8d134abf677afc0d475c61c82d64511e2d6c60da32`. Gói 0.5.15 thiếu một cấu hình từng có ở 0.5.13, nên nguồn dựng gồm base 0.5.0, lớp 0.5.13 và lớp mới 0.5.15. Không lấy JAR từ game đã cài.

Rà 55 tệp native đổi/mới, 175 mục core đổi/mới và một class bị loại. Giữ các delta Việt hóa, GM, loot, buff 120 phút, AI và lịch sử INI. Không đưa launcher chính thức mới hay Classic client riêng vào Interlude đang chia sẻ.

## Tạo bot tùy chỉnh

- Community Board gửi `class=$cls` thay vì ID nghề. Chuyển sang liên kết chọn nghề với ID số được kiểm tra ở server; giữ native `customAction`, giới hạn và quyền sở hữu.
- Tách các điều khiển ngoại hình thành từng hàng và sửa độ rộng biểu mẫu.
- File `LivingPopulation-requests.json` chưa tồn tại là trạng thái bình thường. Bridge trước đây chuyển HTTP404 thành Error chung, khiến UI không đi vào nhánh tạo file. Trả đúng DOMException NotFoundError; giữ lỗi xác thực, lỗi xung đột revision và whitelist đường dẫn.
- Test Node kiểm tra missing file, 401/403/409/500, tạo file và authenticated compare-and-swap write.
- Native test tạo/xóa thiết kế ở 31 nhánh nghề × cấp 1/70/80; kiểm tra quyền tài khoản khác và giới hạn số thiết kế. Không bật/sinh các bot QA trong thế giới người chơi.

## Bot rời nhóm sau khi chết

`PhantomPartyManager.handleDead` có nhánh release sau 60 giây, kể cả khi chủ vẫn online và bot vẫn trong nhóm. Release bỏ party membership; bot Phantom bị despawn, Living bot được trả về vòng đời riêng. Hiện tượng này có thể nhìn như bot thoát game. Đây không phải bằng chứng client người chơi bị crash.

Hook chỉ vô hiệu hóa thời hạn chờ chết trong đúng phương thức này. Giữ kiểm tra owner/party, nhận hồi sinh và hồi sinh cờ siege. Bot vẫn chết và chờ hồi sinh; không cấp HP, EXP hoặc vật phẩm. Rà core yêu cầu đúng một class khác với mốc đã duyệt và đúng một hằng thời gian được đổi.

`PartyDeathSmoke` kiểm tra chờ 1 giây, 61 giây, một giờ, hồi sinh giữ nhóm và chủ offline vẫn giải phóng bot. Cả5 ca native đã qua; client gameplay chưa chạy.

## Xin PT và AI

Native Living bot cần đồng ý trước khi nhận lời mời trực tiếp, trừ một số nhánh đồng bang. Mời liên tục trước khi đồng ý bị từ chối. Còn các điều kiện cấp độ, world speed, đội đầy, quest chuyển chức và quan hệ; không bỏ các điều kiện này.

Thử Flask với gemma3:12b thật, bộ nhớ tạm riêng: sau khi nạp model, bot hỏi bãi farm, rồi trả lời đồng ý với `[[PARTY]]` ở lượt xác nhận tiếp theo. Phản hồi mất khoảng 12–14 giây trên máy thử. Kênh PARTY trả `[[ASSIST]]`. Đây là kiểm tra brain/contract; chưa chứng minh gói mạng mời PT hiển thị trong client thật.

Lượt đầu cố ý không nạp model trước bị timeout khoảng 28 giây. Lượt thử lại dùng bước nạp model như launcher. Không tăng timeout quá ngân sách Java 45 giây. Chất lượng câu trả lời vẫn phụ thuộc model và ngữ cảnh; không công bố đã sửa toàn bộ hành vi trò chuyện.

35 luật trả lời dự phòng native được giữ trigger gốc và dịch câu trả lời; thêm 10 trigger tiếng Việt. Không dùng câu fallback để tự cấp đồng ý PT hoặc giả vờ đã thực hiện một hành động.

## Buff và các báo cáo cũ

Native skill planner với Prophet/Hierophant cấp 70/80 cho Shield3, Might3, Haste2. Chưa tái hiện “mọi buff đều cấp1”, nên không ghi là đã sửa. Test này kiểm tra học kỹ năng, chưa chứng minh hiệu ứng nhận trên client của người báo.

Giữ điều tra Subclass/Auto Shot từ PR20: hai luồng HTML/packet Subclass thực tế, 62 lớp nghề; 50 lượt cast thật qua MagicUseTask; shot 150 vòng và Saga31/527 ca. Không bỏ điều kiện quest, không phát item7333 hoặc reset tiến trình để lách lỗi.

## Các giới hạn cần giữ rõ

- Main/demo đã cài qua backup, save giữ nguyên; release1.1 build15 đã công bố.
- Chưa kiểm tra client Interlude trực quan, chơi hết quest hay soak dài.
- Bốn chỉnh tọa độ raid cho database cũ trong ghi chú upstream chưa được tự động di trú; không được reset bảng raid/timer thay cho migration.
- Không gọi updater launcher mới hoặc payload Classic là đã tích hợp.
- Các báo cáo cũ không tái hiện vẫn giữ trạng thái chưa xác nhận, dù những bài QA liệt kê ở trên đã qua.
