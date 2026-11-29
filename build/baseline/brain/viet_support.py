"""Vietnamese search hints; never modifies a player's actual chat or action tags."""
import re
import unicodedata

def fold(text):
    return ''.join(c for c in unicodedata.normalize('NFD',text.replace('đ','d').replace('Đ','D'))
                   if unicodedata.category(c)!='Mn').lower()

_HINTS={
    'o dau':'where location','cho nao':'where location','bai farm':'farm hunting location',
    'len cap':'level leveling xp','cap do':'level','san quai':'hunt mob','danh quai':'hunt mob',
    'quai':'mob monster','vat pham':'item','nguyen lieu':'item material mats',
    'rot':'drop loot','roi do':'drop loot','roi gi':'drop loot','roi':'drop loot','kiem':'drop loot',
    'nhat do':'loot drop','ti le':'chance rate','xac suat':'chance rate',
    'che tao':'craft recipe','cong thuc':'recipe','hoi mau':'heal healer',
    'hoi mp':'recharge mp','hoi sinh':'resurrection','hut mau':'drain hp',
    'do don':'tank','ho tro':'buffer buff','cung thu':'archer','phap su':'mage nuker',
    'dich chuyen':'teleport gatekeeper','tu thanh':'from','den thanh':'to',
    'bat thu':'taming capture','thuan hoa':'taming capture',
    'cot truyen':'lore history','lich su':'lore history',
}

def search_query(text):
    plain=fold(text)
    for phrase,hint in sorted(_HINTS.items(),key=lambda pair:-len(pair[0])):
        plain=re.sub(r'\b'+re.escape(phrase)+r'\b',lambda match:hint,plain)
    # Strip common Vietnamese filler for retrieval only, keeping names, quantities and the original user turn intact.
    plain=re.sub(r'\b(?:toi|minh|ban|cho|xin|voi|nhe|nha|lam|sao|duoc|khong)\b',' ',plain)
    return plain

LANGUAGE_RULES=(
    'Người chơi thường viết TIẾNG VIỆT KHÔNG DẤU. Hiểu theo ngữ cảnh, không coi là tiếng Anh '
    'và không bắt họ gõ lại có dấu. Ví dụ: chao ban = chào bạn; hom nay tui buon = hôm nay tôi buồn; '
    'spoil varnish o dau = tìm quái cho Varnish bằng Spoil. Nếu mơ hồ thì hỏi lại một câu ngắn. '
    'Trả lời bằng tiếng Việt có dấu, xưng tui và gọi người chơi là ông/bà theo lựa chọn đã lưu. '
    'Khi tâm sự, lắng nghe và phản hồi đúng chuyện họ kể, không tự chuyển sang săn quái hay mua bán. '
    'Khi hỏi kiến thức Lineage II Interlude, lore hoặc loot, ưu tiên GAME FACTS từ server này; '
    'không bịa quái rơi đồ, tọa độ hay tỷ lệ. Tỷ lệ dữ liệu gốc khác tỷ lệ sau hệ số server. '
    'Nếu không có dữ liệu, nói chưa chắc và hỏi rõ tên item/quái. Giữ nguyên tên item, skill và địa danh tiếng Anh. '
    'Đây là quy tắc ngôn ngữ; vẫn tuân thủ các điều kiện và từ vựng của thẻ điều khiển.'
)
