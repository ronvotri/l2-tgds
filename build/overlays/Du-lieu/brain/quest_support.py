"""Local quest grounding; never infers a player's progress or an event sequence."""
import json,re,unicodedata
from pathlib import Path
def fold(s):return ''.join(c for c in unicodedata.normalize('NFD',s.replace('đ','d').replace('Đ','D')) if unicodedata.category(c)!='Mn').lower()
_path=Path(__file__).parent/'knowledge/quest_index_vi.json'
DATA=json.loads(_path.read_text(encoding='utf-8'))['quests'] if _path.is_file() else []
def lookup(text):
    q=fold(text);compact=re.sub('[^a-z0-9]','',q)
    explicit=re.search(r'\b(?:quest|nhiem vu|nv|q)\s*0*(\d{1,5})\b',q)
    if explicit:
        return next((r for r in DATA if r['id']==int(explicit[1])),None)
    choices=[r for r in DATA if len(r['name'])>5 and re.sub('[^a-z0-9]','',fold(r['name'])) in compact]
    return max(choices,key=lambda r:len(r['name']),default=None)
def question(text):
    q=fold(text)
    return bool(lookup(text) or re.search(r'\b(?:quest|nhiem vu|chuyen nghe|lot xac|subclass|noblesse|thuc tinh thu|nang cap thu)\b',q))
def answer(text):
    row=lookup(text);q=fold(text)
    if not row or not re.search(r'\b(?:nhan|bat dau|mo dau|npc nao)\b',q):return None
    start=', '.join(n['name']+' (ID '+str(n['id'])+')' for n in row['starters'][:2])
    if not start:return None
    level=' Script khai báo cấp tối thiểu '+str(row['min_level'])+'.' if row['min_level'] is not None else ''
    return (row['name']+': bắt đầu với '+start+'.'+level+' Điều kiện khác còn tùy quest. Cho tui biết cấp, nghề và bước đang làm để chỉ tiếp.')[:300]
def instruction(text):
    if not question(text):return ''
    row=lookup(text)
    rules='\nQUEST: Chỉ dùng dữ liệu dưới đây. Không suy thứ tự các bước từ tên file hội thoại. Không đọc được tiến độ quest hiện tại của người chơi. Hỏi tên quest tiếng Anh hoặc số quest, cấp, nghề và NPC/bước đang vướng nếu thiếu. Không tự giả định đã đủ điều kiện, mất item hoặc hoàn thành. Phân biệt chuyển nghề 1/2/3, Subclass, Noblesse và thức tỉnh thú taming.'
    if not row:return rules+' Chưa khớp quest cụ thể; đừng bịa lộ trình.'
    tokens=set(re.findall(r'[a-z0-9]{3,}',fold(text)))-{'quest','nhiem','huong','cach','lam','sao'}
    scored=sorted(row['pages'],key=lambda p:len(tokens & set(re.findall(r'[a-z0-9]{3,}',fold(p['text'])))),reverse=True)
    facts={k:row[k] for k in ['id','name','starters','min_level','source']};facts['dialogue_reference']=scored[:3]
    return rules+'\nGAME QUEST FACTS: '+json.dumps(facts,ensure_ascii=False)
