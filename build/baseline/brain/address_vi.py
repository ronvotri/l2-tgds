"""Per-character choice, mirrored by the server from persistent PlayerVariables."""
import json
import re
import time
from pathlib import Path

ROOT = Path(__file__).resolve().parent / 'player-address'
_names = {}
_loaded = 0.0

def address(player):
    global _names, _loaded
    if time.monotonic() - _loaded > 2:
        values = {}
        for path in ROOT.glob('*.json'):
            try:
                data = json.loads(path.read_text(encoding='utf-8'))
                if data.get('address') in ('ong', 'ba'):
                    values[data['name'].casefold()] = 'ông' if data['address'] == 'ong' else 'bà'
            except (OSError, ValueError, KeyError):
                continue
        _names, _loaded = values, time.monotonic()
    return _names.get(str(player).casefold(), 'ông/bà')

def instruction(player):
    return ('CÁCH XƯNG HÔ ĐÃ CHỌN: luôn xưng tui, gọi người đang chat là ' + address(player)
            + '. Không gọi người chơi là anh, em, bạn, mày. Giữ đúng giọng riêng và tâm trạng bot. ')

def apply(text, player):
    # This is prose only; names, links and game control tags stay outside the replacement.
    chunks = re.split(r'(\[\[.*?\]\]|https?://\S+)', text or '')
    for index in range(0, len(chunks), 2):
        value = re.sub(r'\b(mình|tôi)\b', 'tui', chunks[index], flags=re.I)
        value = re.sub(r'\bbạn\b', address(player), value, flags=re.I)
        value = re.sub(r'ông/bà', address(player), value, flags=re.I)
        chunks[index] = value
    return ''.join(chunks)
