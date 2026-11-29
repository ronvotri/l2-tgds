"""Saved personal addressing for direct chat; neutral wording in public channels."""
import json,re,time,unicodedata
from pathlib import Path
ROOT=Path(__file__).resolve().parent/'player-address'
PRIVATE_MODES={'WHISPER','FRIEND','BUDDY','BUDDYCHAT','PARTY','OFFER'}
_names={};_loaded=0.0
def key(name):return unicodedata.normalize('NFC',str(name)).strip().casefold()
def address(player,mode='WHISPER'):
 global _names,_loaded
 if str(mode).upper() not in PRIVATE_MODES:return 'bạn'
 if time.monotonic()-_loaded>2:
  values={}
  for path in ROOT.glob('*.json'):
   try:
    data=json.loads(path.read_text(encoding='utf-8-sig'))
    if data.get('address') in ('ong','ba'):values[key(data['name'])]='ông' if data['address']=='ong' else 'bà'
   except (OSError,ValueError,KeyError):continue
  _names,_loaded=values,time.monotonic()
 return _names.get(key(player),'bạn')
def instruction(player,mode='WHISPER'):
 target=address(player,mode)
 if str(mode).upper() not in PRIVATE_MODES:
  return 'XƯNG HÔ KÊNH CHUNG: xưng tui; gọi chung là bạn hoặc mọi người. Không dùng cách gọi riêng theo giới tính; không ghép hai cách gọi thành một cụm.'
 return 'XƯNG HÔ CUỘC CHAT NÀY: xưng tui, gọi người đang chat là '+target+'. Chỉ dùng đúng một cách gọi này. Không gọi anh/em/mày và không ghép hai cách gọi giới tính.'
def apply(text,player,mode='WHISPER'):
 target=address(player,mode);chunks=re.split(r'(\[\[.*?\]\]|https?://\S+)',text or '')
 for i in range(0,len(chunks),2):
  s=re.sub(r'\b(mình|tôi)\b','tui',chunks[i],flags=re.I)
  s=re.sub(r'\b(?:ông\s*(?:/|hoặc|hay)\s*bà|ong\s*/\s*ba)\b',target,s,flags=re.I)
  s=re.sub(r'\bbạn\b',target,s,flags=re.I)
  chunks[i]=s
 return ''.join(chunks)
