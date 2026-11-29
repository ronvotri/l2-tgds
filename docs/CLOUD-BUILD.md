# Build và cập nhật Việt hóa hoàn toàn trên GitHub

Quy trình này dựng patch cộng dồn cho **bản chia sẻ 1.0**, từ nguồn trong repo và các gói chính thức đã khóa URL, dung lượng và SHA256. Không cần ổ E:, máy chủ của chủ dự án, save, API key hay model 7,6 GB để build. Nền đã rà: **1.0.4.1 / Living Worlds v0.5.3**. Đây là tự động hóa build, không phải một bản cập nhật gameplay mới.

## Người chơi tải và cài

1. Tải ZIP patch trực tiếp ở [GitHub Releases](https://github.com/ronvotri/l2-tgds/releases).
2. Giải nén ZIP patch vào thư mục có `CHOI-NGAY.bat` và `Du-lieu`. Chạy `CAP-NHAT-<phiên bản>.bat`. Không cần cài từng patch cũ.
3. Trình cài kiểm tra tệp, lưu/dừng server, sao lưu các tệp sẽ thay, gộp cấu hình và áp patch. Nếu tệp mod bị thay ngoài bản phát hành, nó dừng để gộp riêng. Save, tài khoản, giới tính/xưng hô, bộ nhớ bot và model không nằm trong patch.

Bản thử/PR chưa phát hành: vào [Actions → Build Vietnamese update](https://github.com/ronvotri/l2-tgds/actions/workflows/build-update.yml), mở lượt chạy xanh rồi tải **L2-VietHoa-Update** ở Artifacts (cần đăng nhập GitHub). Giải nén artifact, lấy ZIP patch bên trong và cài như bước 2.

Artifact lưu 90 ngày. `build/publish.json` bật `publish_on_success`: mỗi build do push main, sau khi toàn bộ kiểm tra qua, tự tạo một [GitHub Release](https://github.com/ronvotri/l2-tgds/releases) mới với link ZIP trực tiếp; không thay bản đã phát hành. Muốn chỉ thử build thì đặt false trong nhánh/commit đó. PR không được phát hành. Cũng có thể chọn **Run workflow → publish = true** trên main để xuất bản thủ công. Không cần thêm PAT/secret: workflow dùng GitHub token theo quyền của job. Nếu tài khoản chưa được phép chạy Actions, cần chủ repo bật Actions trước.

## Giao việc cho Codex Cloud

Chọn repo `ronvotri/l2-tgds`, nhánh main rồi giao:

> Cập nhật Living Worlds lên bản chính thức mới nhất, tạo patch Việt hóa cộng dồn từ 1.0. Đọc AGENTS.md và docs/CLOUD-BUILD.md. Giữ toàn bộ Việt hóa, AI/wiki/xưng hô, lệnh bot, thú, GM, loot và buff 2 giờ. Rà thay đổi gốc, gộp mod từ nguồn, không chép JAR cũ. Cập nhật bản dịch mới và hướng dẫn trong game. Chạy GitHub Actions Build Vietnamese update, xử lý đến khi build và publish xanh, trả link ZIP trên GitHub Releases và ghi chú Discord ngắn. Không reset save hoặc đóng gói lại bản full 1.0. Dùng số bản tôi yêu cầu; nếu chưa có số bản thì hỏi trước khi phát hành.

Cloud sửa nguồn và commit/PR; **Windows runner** chịu trách nhiệm JDK, MariaDB và runtime QA. Môi trường Cloud Linux có thể đọc nguồn, chuẩn bị diff và kiểm tra Python; không cần chạy nhị phân Windows tại đó. PR qua CI rồi mới gộp; nếu Cloud được giao cập nhật thẳng main, workflow cũng tự chạy khi nguồn build đổi.

## Các nguồn đã lưu

| Nguồn | Vị trí | Cách dùng |
|---|---|---|
| Hai archive chính thức có SHA256 | `build/sources.lock.json` | Tải lại khi cache thiếu, sai checksum thì dừng |
| 233 tệp patch cộng dồn | `build/recipes.json`, `build/overlays/` | Native đã khóa hash, delta có kiểm tra ngữ cảnh, hoặc mã/HTML Việt tùy chỉnh |
| Hook core và chuỗi tiếng Việt | `build/java/`, `build/core-strings.json`, `build/market-*.json` | Dựng trên GameServer.jar gốc mới, kiểm tra cấu trúc bytecode |
| 158 fixture script/module đã Việt hóa | `build/compile-fixtures.json`, `build/fixtures/` | Dựng môi trường QA; `fixture-native-guards.json` ngăn script cũ che mất sửa đổi mới |
| 12.688 trang hội thoại Việt tham chiếu | `build/baseline/server-pages/` | JSONL gzip/base64 để repo gọn; có index đường dẫn/checksum |
| Mã hỗ trợ AI + 17 tệp kiến thức | `build/baseline/brain/`, `build/baseline/knowledge/` | Không chứa model, mật khẩu, lịch sử người chơi hoặc tin đã lưu |
| Installer/gộp INI/rollback | `build/installer/`, `build/release-manifest.json` | Mốc gộp từng bản/revision, danh sách release/JAR tương thích |
| Mốc so sánh hiện tại | `build/core-reference.json`, `build/preservation-contract.json` | 3.499 mục JAR và hash payload của bản đã rà |

Client `.dat`, font, texture và model không đưa lên Git. Chúng thuộc **bản full 1.0 đã đóng băng**, patch không chạm vào khi không thay đổi. Nếu một cập nhật tương lai cần sửa client, phải bổ sung công cụ/delta nguồn và QA tương ứng; không giả định repo chứa toàn bộ client. Bản full 1.0 có SHA256 trong lock; không tạo lại từ demo đã chơi.

Để đọc/sửa một trang tham chiếu:

```sh
python tools/unpack_baseline.py --contains DarkElfChange1 --out review-update/baseline
```

Các trang baseline và fixture chỉ phục vụ tham chiếu/QA. Khi sửa chúng, **phải thêm hoặc đổi recipe payload**; sửa baseline đơn thuần không đưa thay đổi đến người chơi.

## Một lượt cập nhật mới

1. `python tools/build_update.py audit --out review-update` đọc feed chính thức, không cài hoặc đổi pin.
2. `python tools/prepare_update.py --upstream vX.Y.Z --share 1.x.y` tải riêng patch, xuất `upstream-changes.json`, văn bản gốc mới và lock candidate. Rà TẤT CẢ tệp đổi/mới, kể cả launcher/config/AI/modules. Không cho phép mất file chỉ vì recipe chưa có.
3. Gộp tiếng Việt trên nội dung mới. File native mới cần recipe/hash; file tùy chỉnh cần overlay; file dịch cần delta mới với base hash và ngữ cảnh mới. Đồng bộ cả compile fixture và native guard nếu upstream sửa một script đã Việt hóa. Đối chiếu `action`/`bypass`/ID nhiệm vụ với native, không dịch khóa kỹ thuật.
4. Chỉ sau khi rà, áp lock candidate; đặt archive mới đúng filename trong cache. Rà hook bytecode và các chuỗi mới. `python tools/build_update.py review-core --out review-update/core-review` dựng candidate **không xuất patch**. Xem `core-compare.json`, native diff và class đã đổi; sửa hook/chuỗi, rồi mới chấp nhận `core-reference.candidate.json` làm reference mới. Tuyệt đối không dùng thao tác này để bỏ qua lỗi cấu trúc hoặc thay bằng JAR cũ.
5. Giữ mọi recipe cộng dồn, hash baseline/client và danh sách bản cũ. Cập nhật `release-manifest.json`: phiên bản, upstream, includes/supported releases, supported server versions, allowed JAR của các artifact đã phát hành, mốc INI từng bản/revision. **Lưu snapshot INI bản hiện tại trước khi đổi mặc định**, để giá trị người chơi tự sửa được giữ. Ghi rõ mọi removal và hash được phép xóa; không xóa save. Giữ phiên bản share riêng với upstream, không so số 1.0.34/1.0.4 theo semver.
6. Cập nhật wiki/lệnh, release notes, `build/announcement.txt`. Installer template tự điền version/upstream từ lock; compatibility lấy từ manifest. Không sửa checksum/mốc của các ZIP đã phát hành.
7. Commit/PR → Actions dựng từ nguồn sạch → xử lý mọi lỗi đến xanh. Đối chiếu SHA256/báo cáo và kiểm tra job publish. Khi publish_on_success bật, push main đã tự tạo link Releases lâu dài; không cần chủ dự án thao tác máy cục bộ hoặc bấm workflow. Chỉ cập nhật `releases/latest.json` bằng **checksum artifact thực tế**, không dùng hash cũ hoặc đổi số bản khi chưa có artifact.

## Kiểm tra tự động và giới hạn

Mốc build/phát hành thực tế và giới hạn đã kiểm tra: [Cloud build QA 29/11/2026](CLOUD-BUILD-QA-2026-11-29.md). Khi gộp bản kế tiếp, đọc `releases/latest-build.json`: hash core dựng Cloud khác hash vỏ JAR đóng cục bộ, dù class giống nhau. Phải giữ **cả hai hash** trong danh sách tương thích để người chơi nâng tiếp được.

- Hash/CRC gói gốc; guard native script và ngữ cảnh delta. Core lạ không khớp reference sẽ dừng build.
- Dựng core từ native; so hash từng mục bên trong với mốc đã rà. Vỏ ZIP/JAR được chuẩn hóa nên SHA256 cả JAR/ZIP có thể khác gói đóng cục bộ dù nội dung class giống nhau. Không thay checksum bản phát hành cũ bằng checksum bản dựng lại.
- Biên dịch đầy đủ script/module (nền hiện tại 928), kiểm tra lệnh Việt/Anh, tìm đội/mana/chốt giao dịch và HTML fallback Xenos.
- XML và liên kết nhiệm vụ Coins of Magic, cú pháp Python.
- Installer dùng fixture tổng hợp: các mốc nâng cấp, cài lặp, giữ save/config/giới tính/credential, chặn drift/downgrade và rollback. CI **không tải full1.0 13GB**; kiểm tra trên archive1.0 thật đã làm cục bộ được ghi riêng trong release notes.
- Khởi tạo MariaDB mới trong thư mục output, loopback/cổng riêng, server native với 6 module; 23 ca loot và 9 mẫu thời lượng buff; tắt đúng quy trình. Chỉ dừng tiến trình do bài thử tạo.
- Không thay việc chơi thử client/Classic, kiểm tra HUD, toàn bộ quest, inference model AI hay soak kinh tế lâu. Không công bố các mục đó là đã qua chỉ vì CI xanh.

Chạy lại trên Windows sạch (không cần cài Java/MariaDB/AI trước):

```sh
python tools/build_update.py build
python tools/validate_update.py
python tools/smoke_update.py
```

Đầu ra `dist-update`: ZIP patch, SHA256, build/preservation/QA/native-smoke reports. Mã hook, runtime, test world và database không nằm trong ZIP tải cho người chơi.
