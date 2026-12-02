"""Loopback-only config editor for this portable installation; never touches other installs."""
from pathlib import Path
import hashlib,hmac,json,os,secrets,threading,time
from flask import Flask,request,abort,jsonify,send_file,Response
ROOT=Path(__file__).resolve().parent.parent
GAME=(ROOT/'game').resolve()
PORT=15445
TOKEN=secrets.token_urlsafe(32)
app=Flask(__name__);app.config['MAX_CONTENT_LENGTH']=8*1024**2
lock=threading.Lock()
READ_PREFIXES=('game/config','game/modules','game/data','game/log')
XML_WRITES={'game/data/PhantomPlaystyles.xml','game/data/BotClans.xml','game/data/FakePlayerBehavior.xml','game/data/Routes.xml'}
MODULE_MAP_FILES={f'game/modules/living-population/data/{n}' for n in ('zones.xml','town_walks.xml','quest_places.xml','zone_combat.tsv','zone_renames.tsv','map_edits.json')}
MODULE_LIST_FILES={f'game/modules/living-population/config/{n}' for n in ('names.txt','titles.txt')}

def path_for(name,write=False):
 if not isinstance(name,str) or '\x00' in name or '\\' in name or ':' in name or name.startswith('/'):abort(400)
 p=(ROOT/name).resolve()
 if not p.is_relative_to(GAME):abort(403)
 n=p.relative_to(ROOT).as_posix()
 config=(n.startswith('game/config/') or n.startswith('game/modules/') and '/config/' in n) and p.suffix.lower()=='.ini'
 if write:
  if not (config or n in XML_WRITES or n in MODULE_MAP_FILES or n in MODULE_LIST_FILES or n=='game/log/LivingPopulation-requests.json'):abort(403)
 else:
  if p.is_dir():
   if not any(n==x or n.startswith(x+'/') or x.startswith(n+'/') for x in READ_PREFIXES):abort(403)
  elif not (config or n in MODULE_MAP_FILES or n in MODULE_LIST_FILES or n.startswith('game/data/') and p.suffix.lower() in {'.xml','.xsd','.png','.jpg','.jpeg','.json','.txt'} or n.startswith('game/log/LivingPopulation') and p.suffix.lower() in {'.json','.txt','.csv','.jsonl'}):abort(403)
 return p
@app.before_request
def restrict():
 if request.host not in {f'127.0.0.1:{PORT}',f'localhost:{PORT}'}:abort(403)
 if request.path.startswith('/api/'):
  if not hmac.compare_digest(request.headers.get('X-L2-Token',''),TOKEN):abort(403)
  if request.headers.get('Origin') not in {None,f'http://127.0.0.1:{PORT}',f'http://localhost:{PORT}'}:abort(403)
@app.after_request
def headers(r):
 r.headers['Cache-Control']='no-store';r.headers['X-Content-Type-Options']='nosniff';r.headers['X-Frame-Options']='DENY';return r
@app.get('/health')
def health():return jsonify(service='l2-portable-config',ready=True)
@app.get('/')
def index():
 html=(ROOT/'tools/l2admin/index.html').read_text(encoding='utf-8-sig')
 js=(ROOT/'launcher/config_bridge.js').read_text(encoding='utf-8-sig')
 html=html.replace('<head>','<head><script>'+js+'</script>',1)
 if '<script>'+js not in html:abort(500)
 html=html.replace('</body>','<script>window.addEventListener("load",()=>window.L2PortableConfig.connect());</script></body>')
 return Response(html,content_type='text/html; charset=utf-8')
@app.get('/item-icons.js')
@app.get('/item-icons.webp')
def item_icons():
 name=request.path.lstrip('/')
 return send_file(ROOT/'tools/l2admin'/name,conditional=False)
@app.get('/api/stat')
def stat():
 name=request.args.get('path','');create=request.args.get('create')=='1';p=path_for(name,write=create)
 if not p.exists() and not create:abort(404)
 return jsonify(name=p.name,kind='directory' if p.is_dir() else 'file',path=p.relative_to(ROOT).as_posix())
@app.get('/api/list')
def listing():
 p=path_for(request.args.get('path',''));items=[]
 if not p.is_dir():abort(404)
 for f in sorted(p.iterdir(),key=lambda x:x.name.lower()):
  try:path_for(f.relative_to(ROOT).as_posix())
  except Exception:continue
  items.append(dict(name=f.name,kind='directory' if f.is_dir() else 'file',path=f.relative_to(ROOT).as_posix()))
 return jsonify(items)
@app.get('/api/file')
def read():
 p=path_for(request.args.get('path',''))
 if not p.is_file():abort(404)
 r=send_file(p,conditional=False);r.headers['X-L2-Revision']=hashlib.sha256(p.read_bytes()).hexdigest();return r
@app.post('/api/file')
def write():
 body=request.get_json();p=path_for(body.get('path'),write=True);text=body.get('text')
 if not isinstance(text,str):abort(400)
 with lock:
  old=p.read_bytes() if p.exists() else None;data=text.encode('utf-8')
  expected=body.get('expected_revision')
  if expected is not None and expected!=(hashlib.sha256(old).hexdigest() if old is not None else 'missing'):abort(409)
  if old!=data:
   if old is not None:
    backup=ROOT/'config-backups'/time.strftime('%Y%m%d-%H%M%S')/p.relative_to(ROOT);backup.parent.mkdir(parents=True,exist_ok=True)
    backup=backup.with_name(backup.name+'.'+secrets.token_hex(3)+'.bak');backup.write_bytes(old)
   p.parent.mkdir(parents=True,exist_ok=True);tmp=p.with_name(p.name+'.'+secrets.token_hex(4)+'.tmp');tmp.write_bytes(data);tmp.replace(p)
 return jsonify(saved=True,revision=hashlib.sha256(data).hexdigest())
if __name__=='__main__':
 meta=ROOT/'launcher/.config-endpoint.json';tmp=meta.with_suffix('.tmp')
 tmp.write_text(json.dumps(dict(port=PORT,token=TOKEN,root=str(ROOT),pid=os.getpid())),encoding='utf-8');tmp.replace(meta)
 app.run(host='127.0.0.1',port=PORT,threaded=True,debug=False,use_reloader=False)
