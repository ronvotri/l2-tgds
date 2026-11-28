# Việt hóa 1.0.34 — Hướng dẫn trong game và bot chỉ lệnh

[OBSERVED 2026-11-24] Chủ dự án đổi số phát hành phần bổ sung từ 1.0.33 thành **1.0.34**. Nền upstream vẫn **Living Worlds v0.4.10**. Đây là patch cộng dồn từ bản đầy đủ 1.0; không phải upstream v0.4.34. Có 1.0–1.0.33 chỉ cài patch mới nhất. Bản đầy đủ 1.0 và ZIP 1.0.33 trước đổi số giữ nguyên.

- Hướng dẫn `.lenhgame`: 24 trang, 89 bí danh lệnh Việt, bổ sung đồng đội tự tạo `.alt`, nhặt hộ, quản lý pet, xưng hô, Auto Play và tiện ích.
- Bot có kết nối AI hướng dẫn 27 chủ đề theo tính cách và dữ liệu quan hệ; không tự cấp quyền GM hay thực hiện lệnh chỉ vì người chơi hỏi cách dùng.
- Giữ các sửa lỗi launcher/GM/Xenos/raid và lớp Việt hóa trước đó. Không đổi game/AI payload so với revision `player-handbook-20261124` đã cài main/demo.

## Hỏi game tự nhiên

Không phải kích hoạt hay tắt chế độ wiki. Entry AI tính `wiki_mode` từ **nội dung tin nhắn hiện tại**, mỗi lượt riêng biệt. Có thể nhắn `spoil Varnish o dau`, `Karmian Gloves kiem o dau`, `Prophet co Empower khong?`; các câu về tính năng như `tao bot lv1 sao?` hoặc `goi pet the nao?` do phần hướng dẫn chung nhận diện. Không bắt buộc dấu hỏi hay tiếng Việt có dấu.

`wiki` chỉ là gợi ý trong từng câu khi muốn nhấn mạnh tra cứu. Sau `wiki spoil Varnish o dau`, có thể nhắn `nay tui met qua`; câu sau không tự ở chế độ wiki. Không có lệnh tắt wiki cần nhớ. Câu quá ngắn/mơ hồ như `ở đâu?` hoặc tên viết tắt vẫn có thể nhận sai; nêu lại tên item/skill/class hoặc thêm wiki. Việc phân loại câu hỏi không đảm bảo mọi kiến thức/câu trả lời đều đúng; dữ liệu chưa có phải nói chưa biết chắc. Hỏi game không tự trở thành lệnh hành động như `buff mana` hay `assist`.

## QA và giới hạn

[OBSERVED] Giữ nguyên checksum mọi payload game/AI của bản 1.0.33 trước đổi số. Đổi wrapper/thư mục installer/metadata/hướng dẫn sang 1.0.34; installer vẫn cho nâng từ 1.0–1.0.33 và chạy lại 1.0.34. Preflight trên demo cả trước/sau đổi số qua, 180 tệp. Cơ sở merge INI 1.0.34 dùng cùng mặc định 1.0.33 vì không có thay đổi config.

[OBSERVED] CRC ZIP và SHA256 mọi payload qua. Metadata demo có sao lưu trước khi đổi số; không ghi database/save/model hoặc các file cấu hình. Main giữ phiên bản native v0.4.10-vi vì không phải bộ portable; hướng dẫn/AI đã cài ở lượt trước.

[OBSERVED] Phân loại 7 câu game/xã giao/lệnh, 2 câu hỏi hướng dẫn và chuỗi wiki → xã giao → game cho kết quả `true, false, true`, không gọi provider. Kế thừa QA hướng dẫn: 996 ca API/nhận diện và Java menu/HTML. [Chi tiết](PLAYER-HANDBOOK.md).

[NOT RUN] Không chơi thử client/soak trong lượt đổi số. Không coi mọi NPC nhiệm vụ là bot AI hay mọi câu hỏi tự do đều được hiểu đúng.

ZIP: `L2-VietHoa-Patch-1.0-len-1.0.34.zip`, 10.631.254 byte. SHA256: `a6e976cc489980b826bde4a0ab4685beb83b9e0e6fc55701c38bdb863cc3a0bc`.

Tài liệu/metadata đã lưu trong checkout cục bộ; đồng bộ GitHub ngày 29/11/2026.
