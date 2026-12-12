"""Shared, grounded handbook answers. No model can alter a command or claim execution."""
import json
import re
import urllib.parse
from pathlib import Path
from viet_support import fold
from social_vi import voice, TONES
import address_vi

DATA = json.loads((Path(__file__).parent / 'knowledge/player_guide_vi.json').read_text(encoding='utf-8'))
_TOPICS = [(row, [re.compile(p) for p in row['patterns']]) for row in DATA['topics']]
_PRIVATE = {'WHISPER', 'PARTY', 'BUDDY', 'FRIEND'}
_PUBLIC = {'SAY', 'SHOUT', 'TRADE'}

def asks_about_visibility(q):
    if q.startswith('/') or re.search(r'\b(?:quai|boss|skill|ky nang|pet|npc)\b', q):
        return False
    if re.search(r'\b(?:(?:tat|bo|het) tang hinh|hien (?:nguyen )?hinh)\b|//vis\b', q):
        return True
    hidden = re.search(r'\b(?:tang hinh|invis(?:ible|ble)?|an than)\b', q)
    return bool(hidden and re.search(r'\?|\b(?:gm|admin|bi|sao|lenh|nhan vat|tren dau|tat|go|mat)\b', q))


def lookup(text):
    q = fold(text).strip()
    if asks_about_visibility(q):
        return {
            'id': 'gmvisibility',
            'reply': 'Nếu còn quyền GM, gõ //vis vào ô chat để hiện hình. Không cần xóa nhân vật. Nếu đăng nhập lại thấy [Invisible], hãy kiểm tra tùy chọn GMStartupInvisible trong game/config/General.ini.'
        }
    # A real command or a short imperative must reach the native parser, never become a help reply.
    cue = bool(re.search(r'\?|\b(?:huong dan|lam sao|the nao|sao|cach|duoc khong|duoc ko|khong duoc|khong danh|dung nhin|la gi|o dau|lenh|help|khong nhan|khong chuyen|khong doi|khong nap|chi kich lan dau|khong hoat dong|tao bot|tao tai khoan|danh sach|danh muc|list item|id item|biet lure|biet gom)\b', q))
    if not cue:
        return None
    if re.fullmatch(r'(?:wiki\s+)?(?:help|huong dan|huong dan lenh|lenh game)[?!. ]*', q):
        return DATA['topics'][-1]
    for row, patterns in _TOPICS:
        if row['id'] == 'aliases':
            for alias in DATA['aliases']:
                if re.search(r'/(?:'+re.escape(alias['alias'])+'|'+re.escape(alias['english'].lower())+r')\b', q):
                    return {**row, 'reply': '/'+alias['alias']+' = /'+alias['english']+'. '+alias['description']+' Xem các lệnh cùng nhóm ở .lenhgame → Lệnh Việt.'}
        if any(p.search(q) for p in patterns):
            return row
    # Unknown command help gets an honest index, never an invented alias; item/drop wiki stays separate.
    if re.search(r'\blenh\b', q):
        return DATA['topics'][-1]
    return None

def answer(text, name, mode, headers):
    if mode not in _PRIVATE | _PUBLIC:
        return None
    if mode in _PUBLIC and str(headers.get('X-Human', '')).lower() != 'true':
        return None
    row = lookup(text)
    if row is None:
        return None
    public = mode in _PUBLIC
    who = 'bạn' if public else address_vi.address(headers.get('X-Player', ''))
    if who == 'ông/bà':
        who = 'bạn'
    living = {}
    try:
        raw = json.loads(urllib.parse.unquote_plus(headers.get('X-Living-Memory', '{}')))
        if isinstance(raw, dict):
            living = raw
    except (ValueError, TypeError):
        pass
    mood = str(living.get('mood', '')).lower()
    feel = str(living.get('feel', '')).lower()
    if mood in ('hostile', 'cold') or feel in ('hates', 'dislikes'):
        lead = 'Tui nói gọn: '
    else:
        persona = voice(name)[0]
        leads = ('Được, '+who+' làm vầy: ', 'Tui chỉ '+who+' nè: ', 'Kèo này có cách: ',
                 'Cách đúng là: ', '', 'Làm vầy nè: ', 'Cho gọn thì: ', 'Tui chỉ cách dùng: ')
        lead = next((leads[i] for i, tone in enumerate(TONES) if tone in persona), '')
        if mode == 'FRIEND' or mood in ('warm', 'friendly') or feel == 'likes':
            lead = 'Để tui chỉ '+who+': '
    body = row['reply'].replace('và ông là đội trưởng', 'và '+who+' là đội trưởng').replace('của ông;', 'của '+who+';')
    # The game contract caps prose at 300 chars; keep every essential instruction intact before that pass.
    # Per-topic replies are reviewed below 300; drop the optional greeting if space is tight.
    result = lead + body
    if len(result) > 300:
        result = body
    return result
