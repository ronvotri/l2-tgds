import quest_support
import json,re,unicodedata
from pathlib import Path

def fold(s):
    return ''.join(c for c in unicodedata.normalize('NFD',s.replace('đ','d').replace('Đ','D')) if unicodedata.category(c)!='Mn').lower()

DATA=json.loads((Path(__file__).parent/'knowledge/wiki_index.json').read_text(encoding='utf-8'))
_INDEX={id(DATA[k]):sorted([(fold(r['name']),r) for r in DATA[k] if len(r['name'])>=4],key=lambda x:-len(x[0])) for k in ('items','skills')}
def question(text):
    s=fold(text).strip()
    if s in {'buff mana','buff mp','hoi mana','hoi mp','recharge','buff empower'}:return False
    if re.match(r'^(?:!?(?:tim|tuyen|lf|wtb|wts)|(?:can |muon )?mua|(?:can |muon )?ban do)\b',s):return False
    # Social questions and current news are not game wiki questions.
    if re.search(r"\b(?:tin tuc|tin moi|tin nong|ban tin|thoi su|news|nguon tin)\b",s):return False
    if quest_support.question(text):return True
    if re.search(r"\bwiki\b",s):return True
    cue='?' in s or bool(re.search(r"\b(?:o dau|cho nao|la gi|la sao|lam sao|cach dung|bao nhieu|huong dan|giai thich|ke ve)\b",s))
    game=bool(re.search(r"\b(?:lineage|l2|farm|spoil|drop|loot|rot do|roi do|danh con|di bai|skill|buff|kynang|ky nang|nhiem vu|chuyen nghe|class|adena|empower|recharge|cot truyen|lore|prophet|necromancer|spellhowler|shillien elder)\b",s))
    if cue and game:return True
    if not cue and not game:return False
    return bool(_match(text,DATA['items']) or _match(text,DATA['skills']))


def _match(text,rows):
    q=' '+fold(text)+' '
    for name,row in _INDEX[id(rows)]:
        at=q.find(name)
        if at<0:continue
        left=q[at-1] if at else ' ';end=at+len(name);right=q[end] if end<len(q) else ' '
        if not (left.isalnum() or left=='_' or right.isalnum() or right=='_'):return row
    return None

def answer(text):
    if not question(text):return None
    q=fold(text)
    quest_reply=quest_support.answer(text)
    if quest_reply:return quest_reply
    # Readiness and class facts take precedence over a short incidental item name.
    if any(x in q for x in ['prophet','shillien elder','buff df','buff human','empower','recharge','buff mana']):
        if 'prophet' in q or 'buff human' in q:
            return 'Prophet là buff Human, không có Empower hoặc Recharge trong bản này. Cần Empower và hồi MP thì dùng Shillien Elder (SE): !tim buff DF lv 60.'
        if 'empower' in q:
            return 'Shillien Elder học Empower cấp 2 ở lv 44 và Greater Empower cấp 3 ở lv 52. Prophet không có Empower trong dữ liệu bản này.'
        if 'recharge' in q or 'buff mana' in q:
            return 'SE và EE có Recharge để hồi MP. Mời bot vào tổ đội rồi nói buff mana. Không hồi được cho nghề vốn đã có Recharge; bot vẫn cần đủ MP và ở trong tầm.'
    item=_match(text,DATA['items'])
    skill=_match(text,DATA['skills'])
    if skill and (not item or len(skill['name'])>len(item['name'])) and skill.get('description'):
        return skill['name']+': '+skill['description']
    if item:
        if re.search(r'\b(?:o dau|cho nao|kiem|farm|spoil|drop|loot|rot|roi)\b',q):
            method='spoil' if 'spoil' in q else 'drop'
            sources=DATA['sources'].get(str(item['id'])+':'+method,[])
            if not sources:return 'Mình chưa thấy nguồn '+method+' cho '+item['name']+' trong dữ liệu đang cài. Bạn hỏi thêm NPC bán hoặc công thức chế tạo nhé.'
            level=re.search(r'\b(?:lv|lvl|level|cap)\s*(\d{1,2})\b',q)
            if level:sources=sorted(sources,key=lambda r:abs(r['level']-int(level[1])))
            chosen=sources[:2]
            return item['name']+' ('+method+'): '+'; '.join(r['name']+' lv '+str(r['level'])+', '+format(r['chance'],'.4g')+'%' for r in chosen)+'. Đây là tỷ lệ gốc, chưa nhân hệ số server.'
        if item.get('description'):return item['name']+': '+item['description']
    if skill and skill.get('description'):return skill['name']+': '+skill['description']
    if re.fullmatch(r'(?:wiki\s*)?(?:cho nao|o dau)(?:\s+ban)?[?.! ]*',q):
        return 'Bạn đang hỏi chỗ farm, vị trí quái hay nơi kiếm item nào? Cho mình tên tiếng Anh và cấp nhân vật nhé.'
    return None

def instruction(text):
    if not question(text):return ''
    return (quest_support.instruction(text)+'\nƯU TIÊN CÂU HỎI WIKI: Người chơi hỏi: '+text+
        '\nTrả lời trực tiếp kiến thức Lineage II Interlude dựa vào GAME FACTS ở trên. Không đùa lảng, không tán tỉnh, '
        'không tự mời tổ đội, mua bán hoặc bịa chuyến đi. Nếu câu hỏi mơ hồ/viết tắt không rõ, hỏi lại tên item/quái và cấp. '
        'Nếu dữ liệu thiếu thì nói chưa biết chắc. Không phát thẻ [[PARTY]], [[SHOP]], [[MEET]] hoặc thẻ hành động nào khi chỉ trả lời kiến thức.')
