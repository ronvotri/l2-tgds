# Living Worlds — Classic maps, module combat/support API và Give Item enchant (04/12/2026)

**[UPSTREAM / VERSION UNKNOWN / NOT RUN]** Chủ dự án cung cấp đoạn changelog ngày 04/12/2026 gồm Classic client, For module makers và link client patch. Đoạn gửi không có tiêu đề phiên bản. Không tự gán v0.5.13, không coi nội dung là changelog đầy đủ hoặc đã được tích hợp. Feed upstream và trang MediaFire không truy xuất được trong lượt nghiên cứu này; chưa tải/kiểm tra archive hoặc module guide.

**Mốc phát hành đã đối chiếu:** [releases/latest.json](../releases/latest.json): **1.0.8.1 / Living Worlds v0.5.12**, build-11, revision saga-spawn-recovery-20261204, phát hành 04/12. [Báo cáo](RELEASE-SHARE-1.0.8.1.md) ghi 31 Sagas/403 native cases, 254 payload, giữ 253 payload cũ. Source lock vẫn v0.5.12. Không đổi pin, số release, artifact hoặc metadata trong lượt ghi nhận này.

## 1. Classic client

- Party Matching không còn làm disconnect; request server không hỗ trợ bị từ chối. Không đồng nghĩa mọi chức năng Party Matching đã được triển khai.
- Artwork và location data mới cho world/town/dungeon maps.
- World Info map panel trở lại với Recommended và Region Info, duyệt địa điểm và filter hunting zone/raid.
- Radar và shop windows có đủ interface files.
- Font cải thiện, Alt+G captions trở lại.
- Party role icons và siege report emblem hiển thị đúng.
- Bốn item có model/texture đúng: Tunic of Grace, The Robe, Golden Festival Mask, Tateossian Hairband.
- Bỏ nút language không dùng; floating Emerge/VIP panel tắt trong bundled settings.

**Client patch do người dùng cung cấp:** https://www.mediafire.com/file/5i7zkfo5xqd0wtl/patch.rar/file . Chưa xác minh nội dung, checksum, kích thước hoặc version của RAR. Không coi patch này là server update. Chưa xác nhận có thay thế/tích lũy map fix P110 v0.5.6 hay toàn bộ client files v0.5.12. Chỉ thử trên bản sao Classic P110 đúng nguồn, sao lưu mọi file bị thay, kiểm tra archive path, malware, interface xung đột, cấu hình, font/locale và file hash. Không áp vào Interlude hoặc đưa binary/client assets vào Git; không tự gộp vào patch server Việt hóa.

## 2. Module API

- Module quan sát kết quả từng hit: miss, critical, shield block, resisted; và từng skill heal.
- Module đánh dấu test character để bot bỏ qua, và có thể huy động Living bot tham gia sự kiện PvP do module tổ chức.
- Module chọn buff Phantom supporter duy trì trên từng party member, bỏ qua party buff/song/dance cụ thể, và cho supporter cast không tiêu hao MP hoặc item.
- Config editor Give Item hỗ trợ gear với enchant level.

**Giới hạn:** Chưa đọc API/module guide, không suy diễn tên hook/method, thứ tự callback, scope loại bot/skill, cách lưu state hay cơ chế release bot khỏi event. Không khẳng định có UI/lệnh Party chiến thuật sẵn. Give Item là tiện ích config/GM, không phải đổi cơ chế enchant thông thường hoặc mặc định cho người chơi. Kiểm tra quyền và validation.

## 3. Hướng mở rộng [PLAN]

Kết hợp SupportBand HP/MP của v0.5.12 với API buff mới để thiết kế module chiến thuật Party tùy chọn: HP/MP theo thành viên, buff theo nghề, loại skill không cần, profile farm/raid. Mọi profile/default phải được đo và chủ dự án chốt; giữ native emergency triage và không tự bật cast miễn MP/item. Không tự áp chính sách lên Living bot/.alt nếu API chỉ hỗ trợ Phantom.

Module event PvP có thể tạo giải đấu/arena với Living bot; cần xác minh đăng ký, ràng buộc eligibility, đội hình, ownership, state/equipment/loot/reward, khôi phục mục tiêu cá nhân sau sự kiện, cancel/restart và tránh tranh chấp raid/party/clan. Combat telemetry có thể dùng để phân tích sát thương/hồi máu, nhưng chỉ hiển thị metric thật sự do API hỗ trợ; không ghi log người chơi riêng tư hoặc bật logging dày mặc định.

## 4. QA tích hợp [NOT RUN]

- [ ] Xác minh tiêu đề/version/date và full changelog, gói server thật + client RAR, checksum, diff/cumulative compatibility và module guide.
- [ ] Port core/hooks/strings/recipes/native guards trên native mới, giữ bản Việt hóa, AI/wiki/craft, pet/taming, loot/Raid Curse, buff 120 phút và dark/light fix, Saga recovery mới 31 quests/403 cases; không ghi đè bằng core cũ. Preserve PS5.1 BOM và real CMD/CRLF gates.
- [ ] Classic test riêng: Party Matching request supported/refused không DC; world/town/dungeon map, World Info tabs/location/filters; radar/shop interface; font/Alt+G, party role icon/siege emblem, bốn item model/texture, Emerge/VIP/language controls. Test client reload/relog và xung đột patch trước. Interlude regression.
- [ ] Module test hit/heal outcome và không duplicate callback; test character ignore không ảnh hưởng player thường; PvP draft/cancel/end/restart trả state đúng. Phantom per-member buffs, skip buffs/songs/dances, opt-in cost override và behavior mặc định; tương thích SupportBand và v0.5.5 dance order.
- [ ] Give Item enchant: GM authorization, hợp lệ gear/level/range, item không hỗ trợ enchant, inventory, persistence, không thay khóa quyền; UI Việt hóa và bridge scoped.
- [ ] Cumulative installer từ full 1.0 và tất cả mốc supported, giữ hash/revision cũ, bao gồm 1.0.8 và 1.0.8.1; bảo toàn save/config/AI, rollback, không reset/micro-patch. Build/validate/native smoke trước publish, ghi rõ gameplay chưa test. Không chọn số share khi chủ dự án chưa yêu cầu.

Nguồn: đoạn changelog và link MediaFire do người dùng cung cấp; [metadata hiện hành](../releases/latest.json), [bản 1.0.8.1](RELEASE-SHARE-1.0.8.1.md), [nghiên cứu 0.5.12](RESEARCH-LW-0.5.12.md).

