# Nguồn, độ tin cậy và cách bổ sung nghiên cứu

## Nguồn nghiên cứu 2026-11-28 — Living Worlds v0.5.0–v0.5.2
Ba thông báo được chủ dự án chép vào chat, gồm 0.5.0 (Classic/Market/Raids/Quests/Gear/Party/AI/Updating), 0.5.1 (Classic Clan), 0.5.2 (Classic auto shots). [Tổng hợp](RELEASE-LIVING-WORLDS-0.5.0-0.5.2.md) · [Issue #14](https://github.com/ronvotri/l2-tgds/issues/14). Nguồn ghi backup before-v0.4.11 cho 0.5.0; giữ nguyên ghi nhận để đối chiếu. Chưa tải/kiểm tra feed, gói patch, client 110, ngày phát hành từng bản trong lượt này. Nhãn **[UPSTREAM]**, không phải [OBSERVED]. Mốc phát hành Việt hóa theo [metadata](../releases/latest.json) là 1.0.33 / v0.4.10.


## Nguồn chủ chốt

1. **Changelog/thông báo từ cộng đồng Living Worlds** được người dùng gửi trực tiếp trong cuộc trò chuyện, qua các bài đăng của Teras và cộng tác viên; kênh: [Discord đã chia sẻ](https://discord.com/channels/1528476427979067524/1528476428587237499). Một số bài không có ngày/version chính xác trong phần trích.
2. **Trang dự án:** [Living Worlds](https://livingworlds.pages.dev/), [Modules](https://livingworlds.pages.dev/modules).
3. **Client mới:** [Fermata](https://fermata.gg/), [tài liệu admin compatibility](https://fermata.gg/docs/admins/compatibility/).
4. **Tool client mod:** [L2 Mod Manager releases](https://github.com/BeardBear33/L2-Mod-Manager/releases) — thông báo v1.0.2 có Server Connection, Character Name Display, Buy Catalog, Volume Slider, sửa nút Configure.
5. **Interlude+ alpha v0.4.6:** Thông báo của Sateriok gửi trong cuộc trò chuyện, có `message.txt` nhắc đến nhưng **chưa nhận đầy đủ tệp đó**. Nội dung ghi ở đây chỉ dựa trên đoạn patch notes được gửi.

**Lưu ý:** Link hình ảnh Discord kèm tham số `ex`/token có thể hết hạn. Không phụ thuộc chúng làm nguồn lưu trữ dài hạn. Link Discord có thể yêu cầu đăng nhập/quyền truy cập; các trích đoạn hội thoại đã chép vào dự án này đóng vai trò tư liệu tóm tắt, không phải chứng thực độc lập.

6. **Living Worlds hotfix v0.4.3**: thông báo Teras được người dùng cung cấp trong cuộc trò chuyện ngày 2026-11-07; nội dung tổng hợp tại [RELEASE-LIVING-WORLDS-0.4.3.md](RELEASE-LIVING-WORLDS-0.4.3.md), kiểm thử tại [Issue #6](https://github.com/ronvotri/l2-tgds/issues/6). Chưa có đường dẫn permalink thông báo hoặc bản vá trực tiếp, vì vậy trạng thái vẫn là [UPSTREAM], **không phải [OBSERVED]**.

7. **Living Worlds v0.4.4**: changelog Teras do người dùng chia sẻ ngày **2026-11-12**; [nghiên cứu có cấu hình, rủi ro và QA](RELEASE-LIVING-WORLDS-0.4.4.md). Chưa có release permalink/tệp cài hoặc log xác thực. Trạng thái **[UPSTREAM]**, không phải [OBSERVED].

8. **Living Worlds v0.4.5**: changelog Teras do người dùng chia sẻ ngày **2026-11-12**; [tóm tắt/cấu hình/QA](RELEASE-LIVING-WORLDS-0.4.5.md). Chưa có permalink release và chưa có test thực nghiệm. Nhãn **[UPSTREAM]**, không phải **[OBSERVED]**.

9. **Living Worlds v0.4.7-patch**: thông báo hotfix do người dùng gửi trong cuộc trò chuyện ngày **2026-11-15**; [nội dung và QA](RELEASE-LIVING-WORLDS-0.4.7-PATCH.md). Lượt nghiên cứu đầu chỉ có changelog [UPSTREAM]. Sau đó đã tải [ZIP chính thức](https://updates.l2livingworlds.space/releases/v0.4.7-patch/L2J-Offline-Patch.zip), đối chiếu và build Việt hóa **1.0.2**; [báo cáo smoke/installer](RELEASE-SHARE-1.0.2.md). Gameplay dungeon chưa test.

10. **Living Worlds v0.4.9 — Combat and rules / Base game fixes**: hai mục changelog do người dùng cung cấp ngày **2026-11-17**, người dùng xác nhận những trích đoạn này thuộc **v0.4.9**; đoạn trích không có URL release hoặc file patch. [Tài liệu nghiên cứu](RELEASE-LIVING-WORLDS-0.4.9-COMBAT-RULES.md) và [Issue #12](https://github.com/ronvotri/l2-tgds/issues/12). [UPSTREAM v0.4.9 — user confirmed] **chưa xác minh package hay cài lên bản Việt hóa 1.0.2**.

11. **Living Worlds v0.4.10 (trích 4 mục)**: đoạn **Community Board / Clans / Launcher / Updating** được người dùng gửi ngày **2026-11-18**. Chỉ có văn bản trích, chưa có URL bản phát hành/ZIP/EXE/changelog đầy đủ. [Tài liệu](RELEASE-LIVING-WORLDS-0.4.10-PARTIAL.md) · [QA #13](https://github.com/ronvotri/l2-tgds/issues/13). [UPSTREAM · NOT RUN], không tự coi đã lên bản Việt hóa 1.0.2.

## Nhãn độ tin cậy

- **[UPSTREAM]** Nhà phát triển đã công bố trong đoạn changelog. Chưa có QA độc lập.
- **[OBSERVED]** Đã chạy test trên build/version ghi rõ; có log/ảnh/video.
- **[PLAN]** Ý tưởng hoặc khuyến nghị phát triển; chưa cam kết có tính năng.
- **[UNKNOWN]** Thiếu chứng cứ xác thực, cần thử hoặc hỏi tác giả.
- **[ALPHA]** Tác giả ghi rõ chưa ổn định, có thể thay đổi.

## Mẫu thêm một cập nhật

```markdown
## Living Worlds vx.y.z
- Nguồn: URL thông báo/release, tác giả, ngày đăng (nếu có)
- Trạng thái: [UPSTREAM]
- Thay đổi: ...
- Default mới: ...
- File ghi đè/khả năng mất Việt hóa: ...
- Liên quan bot/AI/client/Ollama:
- Việc cần test: ...
- Kết quả [OBSERVED] (nếu có): version, thiết bị, log, ngày:
```

## Quy tắc làm việc với repo này

- Không giả định bản upstream đã được **cài trên máy của người dùng**.
- Không gộp nhầm số phiên bản của **Living Worlds**, **Interlude+**, **Fermata** hay **L2 Mod Manager**.
- Không coi một câu khẳng định từ AI trước đây là tài liệu chính thức nếu chưa có nguồn; ưu tiên văn bản changelog và test của người dùng.
- Chỉ lưu **tóm tắt/kịch bản cấu hình**, không đẩy dữ liệu tài khoản, log lộ địa chỉ cá nhân, key/token, bản game hay dữ liệu của người chơi.
- Khi chưa biết layout server hiện tại, hướng dẫn phải là **quy trình kiểm kê/diff/rollback**, không tự ghi file config cụ thể vào production.
- Mọi thay đổi docs nên cập nhật [HANDOFF](../HANDOFF.md) và [QA](QA-AND-BACKLOG.md) để Codex tiếp tục được.

## Nguồn và kiểm chứng bổ sung 2026-11-14
- [Feed chính thức](https://updates.l2livingworlds.space/releases.json) công bố Living Worlds v0.4.6 ngày 2026-11-14; [ZIP patch](https://updates.l2livingworlds.space/releases/v0.4.6-patch/L2J-Offline-Patch.zip) đã tải và đối chiếu với v0.4.5.
- [OBSERVED] Việt hóa 1.0.1 đã build/cài và smoke test cục bộ. Repo công khai chỉ có [tóm tắt QA](RELEASE-SHARE-1.0.1.md), metadata/hash; không chứa game binaries, SQL, player memory hay log cá nhân.
- Raid AI và memory fix trong changelog vẫn mang nhãn [UPSTREAM] cho đến khi test gameplay/soak tương ứng.

## Kiểm chứng v0.4.9 và loot bot
[Feed chính thức](https://updates.l2livingworlds.space/releases.json), [ZIP v0.4.9](https://updates.l2livingworlds.space/releases/v0.4.9-patch/L2J-Offline-Patch.zip) đã tải/diff. [Báo cáo 1.0.3](RELEASE-SHARE-1.0.3.md). Phân tích Party.isLootEligible và PhantomPartyCommands từ JAR v0.4.7/v0.4.9 xác nhận khác biệt Phantom/Living loot; chưa có test client nhận đồ trực tiếp.
