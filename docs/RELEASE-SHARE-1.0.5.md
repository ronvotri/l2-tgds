# L2 Việt hóa 1.0.5 / Living Worlds v0.5.6

Patch cộng dồn từ bản full **1.0**, gồm sửa menu buff của nhánh 1.0.4.1. Giữ full1.0, ZIP cũ, save và model; không reset population. Người đã cài 1.0–1.0.4.1 chỉ cần patch này.

## Nội dung

[UPSTREAM] Gộp v0.5.4–v0.5.6 từ [nguồn cập nhật chính thức](https://updates.l2livingworlds.space/releases.json):

- Sửa bot kẹt nhiệm vụ chuyển chức có quái hộ tống, tính sức chiến đấu như còn 1 HP, chờ quest làm mất lựa chọn bãi săn và thiếu tiền teleport; đưa điểm săn Cruma Marshlands về đúng đầm lầy.
- Dance/Sing trong trận được ưu tiên, lệnh lặp không bắt đầu lại cả vòng, thiếu MP sẽ báo và tiếp tục khi hồi; SWS hiểu thêm `resing`/`sing again`; có trace cho GM khi bật `//debug_on`.
- Sửa gói tin Classic về damage nổi, vị trí/tải trọng túi đồ, cửa hàng mua của bot, đổi vũ khí Miss Queen, multisell/craft/recipe, reuse và potion. Phần bản đồ client được phân phối riêng.
- [OBSERVED source diff] Gói thực tế còn có ba script Noblesse Q242/Q246/Q247: cho nhận lại phần quest khi đã hoàn tất phần trước mà thư đã bị tiêu thụ, đồng thời kiểm tra điều kiện nhận quest. Giữ event/bypass và hội thoại Việt hiện có.

Phần Việt hóa/tùy chỉnh:

- Đưa **Thời lượng buff** vào menu **Thế giới**; giữ cả hai ô Buff/Dance/Sing, mặc định **120 phút** và cấu hình riêng của người chơi.
- Dịch các câu mới về số bài còn lại/thiếu MP. Thêm `hat lai`/`sing lai` → `resing`, `nhay lai`/`mua lai`/`dance lai` → `dance`; giữ lệnh tiếng Anh.
- Cập nhật `.lenhgame` và kiến thức hướng dẫn của bot về cách gọi lại Dance/Sing. Giữ wiki, tính cách, xưng hô, tin tức, GM/Warlock, pet/taming, nhặt hộ và các hook HTML/chat/loot.
- Tệp [map Classic P110](CLASSIC-P110-MAP-FIX.md) đính kèm riêng cùng Release, không tự chép vào client Interlude.

## Kỹ thuật và bảo toàn

- Nguồn v0.5.6 patch: 8.820.118 byte, SHA256 `1fb34dbeda2369c18d1b0e1e1b605788886559e54335f36815c026410705b04e`.
- 236 payload recipe; core dựng lại từ native v0.5.6 với 3.509 mục. Rà diff: 54 mục native mới/đổi, 3.455 mục đã rà trước đó giữ nguyên. Không chép JAR v0.5.3 đè lên core mới.
- Upstream không đổi các cấu hình hiện có. Hash Player.ini/default buff giữ nguyên `66d254bab1e64ce4bc8b5d418340e6d8acaa47664b9addd470c40d8e9bcd4159`. Giữ lịch sử INI theo bản/revision để gộp overrides, cùng cả hash core gói cũ và core dựng Cloud.
- Tài khoản, database, model, player-address, memory và client Interlude không nằm trong payload; không yêu cầu reset thế giới.
- Build/installer/native QA theo workflow trước khi phát hành. Metadata ZIP/checksum ghi từ artifact thật sau khi build xong.

## Phạm vi kiểm chứng

Chạy biên dịch toàn bộ script, xác minh hook/class, alias Việt/Anh và wiki không dùng model, XML/quest action, installer cài/nâng/cài lặp/giữ cấu hình/rollback, cùng server/MariaDB trống riêng với native loot và buff probes. Test trình duyệt menu/lưu buff được ghi ở [QA menu](QA-BUFFDURATION-MENU.md).

Không coi compile/native smoke là đã chơi thử Classic, hoàn thành mọi quest, kiểm tra bot lên cấp 50 lâu dài hoặc inference model AI. Classic map đã kiểm tra CRC/checksum/phạm vi tệp; chưa xác minh bằng mắt trong client. Bản game đang chơi được nâng bằng installer sau khi người dùng cài patch; build/phát hành không tự mở hoặc ghi database đang chơi.

## Kết quả phát hành đã xác nhận — 30/11/2026

[OBSERVED] [Workflow 46288186606](https://github.com/ronvotri/l2-tgds/actions/runs/46288186606): build và publish đều success. Đã tải lại ZIP, CRC và toàn bộ hash 236 payload khớp; core/Player.ini/UI menu đúng mốc đã rà. Build, 928 scripts, 47 trang quest action, wiki/alias, installer/rollback, server 6 module, 23 native loot cases và 9 buff probes qua.

[Tải bản 1.0.5](https://github.com/ronvotri/l2-tgds/releases/tag/vi-1.0.5-build-4). ZIP 11.550.842 byte, SHA256 `98f04593681750ed17bd8965fb0ff39bfe59bb0f9af2089624460cb232e3ac48`. Tệp Classic và hướng dẫn Việt đã upload riêng và đối chiếu digest. Bản cục bộ xuất đúng E:\L2-Phat-Hanh.
