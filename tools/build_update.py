"""Reproducible cumulative L2 Vietnamese patch build. Inputs: repo + pinned public archives.

Never points at an installed game or a user's E: drive. Unknown upstream changes fail closed.
"""
from pathlib import Path,PurePosixPath
import argparse,hashlib,json,zipfile,urllib.request,os,sys,subprocess,struct,importlib.util,shutil,io
ROOT=Path(__file__).resolve().parents[1];DATA=ROOT/'build'
def load(p):return json.loads(Path(p).read_text(encoding='utf-8-sig'))
def sha(b):return hashlib.sha256(b).hexdigest()
def write(p,b):
 p=Path(p);p.parent.mkdir(parents=True,exist_ok=True);p.write_bytes(b.encode('utf-8') if isinstance(b,str) else b)
def js(p,d):write(p,json.dumps(d,ensure_ascii=False,indent=2))

def windows_launcher_bytes(text):
 # cmd.exe seeks through multibyte UTF-8/LF batch files incorrectly on Windows.
 # Keep launchers ASCII, BOM-free and CRLF, regardless of Git or runner defaults.
 return text.replace('\r\n','\n').replace('\r','\n').replace('\n','\r\n').encode('ascii')
def safe(root,name):
 n=PurePosixPath(name);assert not n.is_absolute() and '..' not in n.parts and '\\' not in name,name
 p=(Path(root)/name).resolve();assert p.is_relative_to(Path(root).resolve()),name;return p
def archives(cache,offline=False):
 lock=load(DATA/'sources.lock.json');cache=Path(cache);cache.mkdir(parents=True,exist_ok=True);result={}
 for source in lock['sources']:
  f=cache/source['filename']
  if not f.exists() or sha(f.read_bytes())!=source['sha256']:
   assert not offline,'Missing verified input: '+str(f)
   assert source['url'].startswith('https://updates.l2livingworlds.space/releases/'),source['url']
   temp=f.with_suffix(f.suffix+'.download')
   request=urllib.request.Request(source['url'],headers={'User-Agent':'L2-VietHoa-Build/1.0 (+https://github.com/ronvotri/l2-tgds)','Accept':'application/octet-stream'})
   with urllib.request.urlopen(request,timeout=120) as r,temp.open('wb') as o:shutil.copyfileobj(r,o)
   assert temp.stat().st_size==source['bytes'] and sha(temp.read_bytes())==source['sha256'],'Source hash mismatch: '+source['url']
   os.replace(temp,f)
  z=zipfile.ZipFile(f);assert z.testzip() is None;result[source['id']]=z
 return lock,result
def materialize(recipe,zips):
 kind=recipe['kind']
 if kind=='questindex':
  import quest_index
  prefix='Du-lieu/game/data/lang/vi/'
  overrides={name.removeprefix(prefix):materialize(item,zips).decode('utf-8-sig') for name,item in load(DATA/'recipes.json').items() if name.startswith(prefix+'data/scripts/quests/') and name.endswith(('.htm','.html'))}
  b=quest_index.build(zips,DATA/'baseline',overrides)
 elif kind=='catalog':
  import item_catalog
  extras=[]
  for name,item in load(DATA/'compile-fixtures.json').items():
   if name.endswith('.xml') and ('/items/' in name or '/stats/items/' in name):extras.append((name,materialize(item,zips)))
  b=item_catalog.generate(item_catalog.rows(zips,extras),recipe['format'])
 elif kind=='native':b=zips[recipe['source']].read(recipe['entry'])
 elif kind=='text':b=safe(DATA,recipe['asset']).read_bytes()
 elif kind=='patch':
  b=zips[recipe['source']].read(recipe['entry']);assert sha(b)==recipe['base_sha256'],'Upstream text drift: '+recipe['entry']
  lines=b.decode('utf-8').replace('\r','').splitlines(True)
  for edit in reversed(load(safe(DATA,recipe['edits']))):
   a,j=edit['start'],edit['end'];assert 0<=a<=j<=len(lines)
   assert sha(''.join(lines[a:j]).encode())==edit['old_sha256'],'Patch context changed'
   lines[a:j]=[edit['text']]
  text=''.join(lines);b=(text.replace('\n','\r\n') if recipe['newline']=='crlf' else text).encode()
 else:raise ValueError(kind)
 assert sha(b)==recipe['sha256'],'Reviewed output changed: '+str(recipe)
 return b
def extract_native(zips,dest):
 dest=Path(dest)
 for z in zips.values():
  for name in z.namelist():
   if name.endswith('/') or name.startswith(('config-backup/','mariadb/data/')):continue
   n=name.removeprefix('config-updates/');write(safe(dest,n),z.read(name))
def java_home(runtime,explicit=None):
 if explicit:return Path(explicit)
 bundled=Path(runtime)/'jre'
 if (bundled/'bin/javac.exe').is_file():return bundled
 if os.environ.get('JAVA_HOME'):return Path(os.environ['JAVA_HOME'])
 raise RuntimeError('JDK 25 required; use Windows runner/bundled JDK or --java-home')
def java(executable,home,*args,cwd=None):
 binary=Path(home)/'bin'/(executable+('.exe' if os.name=='nt' else ''))
 subprocess.run([str(binary),*map(str,args)],cwd=cwd,check=True)
def constants(b):
 count=int.from_bytes(b[8:10],'big');p=10;i=1;out=[]
 while i<count:
  t=b[p];p+=1
  if t==1:n=int.from_bytes(b[p:p+2],'big');p+=2;out.append(b[p:p+n].decode('utf-8',errors='replace'));p+=n
  elif t in (3,4,9,10,11,12,17,18):p+=4
  elif t in (5,6):p+=8;i+=1
  elif t in (7,8,16,19,20):p+=2
  elif t==15:p+=3
  else:raise ValueError(t)
  i+=1
 return out
def core(runtime,work,home,reference=True):
 runtime=Path(runtime);work=Path(work);classes=work/'classes';classes.mkdir(parents=True,exist_ok=True)
 cp=os.pathsep.join([str(runtime/'libs/GameServer.jar'),str(runtime/'libs/*')])
 source_names=['PatchActions','VietnameseActions','PatchBotChat','BotChatVietnamese','PatchChatMode','PatchNullLocale','PatchLoot','LootToPlayers','PatchHtml','HtmlLanguageFallback','PatchPartyDeath','PatchGmVisibility','GmVisibility']
 java('javac',home,'-encoding','UTF-8','-cp',cp,'-d',classes,*[DATA/'java'/(n+'.java') for n in source_names])
 spec=importlib.util.spec_from_file_location('strings',DATA/'constant_strings.py');mod=importlib.util.module_from_spec(spec);spec.loader.exec_module(mod)
 mod.MAP=load(DATA/'core-strings.json');mod.found=set()
 hooks={
  'org/l2jmobius/gameserver/model/actor/Player.class':[('PatchGmVisibility',[])],
  'org/l2jmobius/gameserver/network/clientpackets/CharacterSelect.class':[('PatchGmVisibility',[])],
  'org/l2jmobius/gameserver/network/clientpackets/EnterWorld.class':[('PatchGmVisibility',[])],
  'org/l2jmobius/gameserver/network/clientpackets/RequestActionUse.class':[('PatchActions',[])],
  'org/l2jmobius/gameserver/network/serverpackets/CreatureSay.class':[('PatchBotChat',[]),('PatchChatMode',[])],
  'org/l2jmobius/gameserver/data/xml/NpcNameLocalisationData.class':[('PatchNullLocale',[])],
  'org/l2jmobius/gameserver/model/groups/Party.class':[('PatchLoot',['party'])],
  'org/l2jmobius/gameserver/config/custom/FakePlayersConfig.class':[('PatchLoot',['config'])],
  'org/l2jmobius/gameserver/cache/HtmCache.class':[('PatchHtml',[])],
  'org/l2jmobius/gameserver/managers/PhantomPartyManager.class':[('PatchPartyDeath',[])]}
 entries={};info={}
 with zipfile.ZipFile(runtime/'libs/GameServer.jar') as z:
  for entry in z.infolist():
   b=z.read(entry);info[entry.filename]=entry
   if entry.filename.endswith('.class'):b,_=mod.rewrite(b)
   for patcher,args in hooks.get(entry.filename,[]):
    before=work/'hook.before';after=work/'hook.after';write(before,b)
    java('java',home,'-cp',str(classes)+os.pathsep+cp,patcher,before,after,*args);b=after.read_bytes()
   entries[entry.filename]=b
 for name in ['VietnameseActions','BotChatVietnamese','LootToPlayers','HtmlLanguageFallback','GmVisibility']:
  n='org/l2jmobius/gameserver/custom/'+name+'.class';entries[n]=(classes/n).read_bytes()
 # Class-scoped Market labels; never rename methods/fields or global trade keywords.
 mapping=load(DATA/'market-mapping.json');market=load(DATA/'market-market.json');phrases=load(DATA/'market-phrases.json')
 for n,b in list(entries.items()):
  if not n.endswith('.class'):continue
  pairs=dict(mapping)
  if n.endswith('/MarketBoard.class'):
   pairs.update(market)
   for text in constants(b):
    if '<' in text:
     translated=text
     for a,t in sorted(phrases.items(),key=lambda t:-len(t[0])):translated=translated.replace(a,t)
     if text!=translated:pairs[text]=translated
  mod.MAP=pairs;entries[n],_=mod.rewrite(b)
 # Portable AI HTTP bridge addresses.
 bridges=[]
 for n,b in list(entries.items()):
  if not n.endswith('.class'):continue
  hits=re_urls(b);mod.MAP={x:x.replace(':5000',':15444') for x in hits};b,d=mod.rewrite(b)
  if d:bridges.append(n)
  entries[n]=b
 assert len(bridges)==4,bridges
 expected=load(DATA/'core-reference.json')['entries']
 actual={n:sha(b) for n,b in entries.items() if not n.endswith('/')}
 js(work/'core-reference.candidate.json',{'upstream':load(DATA/'sources.lock.json')['upstream_version'],'entries':actual})
 mismatch=[n for n in sorted(set(expected)|set(actual)) if expected.get(n)!=actual.get(n)]
 js(work/'core-compare.json',{'passed':not mismatch,'entry_count':len(actual),'mismatches':mismatch,'portable_bridges':bridges})
 assert not reference or not mismatch,'Core reference mismatch; review source/JDK/upstream, do not copy old JAR: '+str(mismatch[:20])
 target=work/'GameServer.jar'
 with zipfile.ZipFile(target,'w',zipfile.ZIP_DEFLATED,compresslevel=6) as out:
  for n,b in sorted(entries.items()):
   zi=zipfile.ZipInfo(n,date_time=(2000,1,1,0,0,0));zi.compress_type=zipfile.ZIP_DEFLATED;out.writestr(zi,b)
 return target
def re_urls(b):
 import re
 hits=re.findall(rb'https?://(?:localhost|127\.0\.0\.1):5000[^\x00-\x20]*',b)
 return [x.decode('ascii').split(chr(1))[0] for x in hits if all(c<128 for c in x)]
def run_build(args):
 out=Path(args.out).resolve();assert not out.exists() or not any(out.iterdir()),'Use an empty output directory'
 out.mkdir(parents=True,exist_ok=True);work=out/'work';runtime=work/'runtime'
 lock,zips=archives(args.cache,args.offline);extract_native(zips,runtime)
 guards=load(DATA/'fixture-native-guards.json')
 for n,r in load(DATA/'compile-fixtures.json').items():
  f=safe(runtime,n);actual=sha(f.read_bytes()) if f.is_file() else None
  assert actual==guards[n],'Upstream changed a localized/modded script; rebase fixture before build: '+n
  write(f,materialize(r,zips))
 # Baseline localization remains outside cumulative payload; included only in the fresh smoke world.
 baseline=DATA/'baseline'
 if baseline.exists():
  import gzip,base64
  for f in sorted((baseline/'server-pages').glob('*.jsonl.gz.b64')):
   for line in gzip.decompress(base64.b64decode(f.read_bytes())).decode('utf-8').splitlines():
    row=json.loads(line);write(safe(runtime,row['path']),row['text'])
  for f in (baseline/'brain').rglob('*'):
   if f.is_file():write(runtime/'brain'/f.relative_to(baseline/'brain'),f.read_bytes())
  index=baseline/'wiki_index.json.gz.b64'
  if index.is_file():write(runtime/'brain/knowledge/wiki_index.json',gzip.decompress(base64.b64decode(index.read_bytes())))
  knowledge=baseline/'knowledge/index.json'
  if knowledge.is_file():
   for name,item in load(knowledge).items():
    b=gzip.decompress(base64.b64decode((knowledge.parent/item['asset']).read_bytes()))
    assert sha(b)==item['sha256'];write(safe(runtime/'brain/knowledge',name),b)
 recipes=load(DATA/'recipes.json');home=java_home(runtime,args.java_home)
 jar=core(runtime,work/'core',home)
 version=lock['share_version'];package=out/('Patch-'+version);payload=package/'payload';manifest=load(DATA/'release-manifest.json')
 manifest['allowed_base_jars']=list(dict.fromkeys(manifest['allowed_base_jars']+[manifest['files']['Du-lieu/libs/GameServer.jar']]))
 for n,r in recipes.items():
  b=jar.read_bytes() if r['kind']=='core' else materialize(r,zips)
  if n.lower().endswith('.ps1') and any(c>127 for c in b):assert b.startswith(b'\xef\xbb\xbf'),'Windows PowerShell5.1 needs UTF8 BOM: '+n
  write(safe(payload,n),b);manifest['files'][n]=sha(b)
  if n.startswith('Du-lieu/'):write(safe(runtime,n.removeprefix('Du-lieu/')),b)
 assert set(manifest['files'])==set(recipes)
 js(package/'manifest.json',manifest)
 # Templates are pinned to their source release. Future releases explicitly extend
 # compatibility in install.py and update manifest/recipes before changing the lock.
 template_version='1.0.4.1';template_upstream='v0.5.3'
 for src,dst in [(DATA/'installer/install.py',package/'install.py'),(next((DATA/'installer').glob('CAP-NHAT-*.bat')),out/('CAP-NHAT-'+version+'.bat')),(DATA/'installer/HUONG-DAN-PATCH.txt',out/'HUONG-DAN-PATCH.txt')]:
  text=src.read_text(encoding='utf-8').replace(template_version,version).replace(template_upstream,lock['upstream_version'])
  write(dst,windows_launcher_bytes(text) if dst.suffix.lower()=='.bat' else text)
 assert manifest['release']==version and manifest['upstream_version']==lock['upstream_version'],'Update release manifest explicitly'
 contract=load(DATA/'preservation-contract.json');js(out/'preservation-report.json',{'passed':True,'payload_count':len(recipes),'reference_release':contract['reference_release'],'core_entry_equivalence':True,'baseline_client_stays_installed':True,'no_db_model_or_player_data':True})
 # Smoke artifacts/build intermediates are never included in the distributable ZIP.
 result=out/('L2-VietHoa-Patch-1.0-len-'+version+'.zip')
 with zipfile.ZipFile(result,'w',zipfile.ZIP_DEFLATED,compresslevel=6) as z:
  members=[f for f in sorted(package.rglob('*')) if f.is_file()]+[out/('CAP-NHAT-'+version+'.bat'),out/'HUONG-DAN-PATCH.txt']
  for f in members:
   zi=zipfile.ZipInfo(f.relative_to(out).as_posix(),date_time=(2000,1,1,0,0,0));zi.compress_type=zipfile.ZIP_DEFLATED;z.writestr(zi,f.read_bytes())
 with zipfile.ZipFile(result) as z:
  assert z.testzip() is None
  assert all(sha(z.read('Patch-'+version+'/payload/'+n))==h for n,h in manifest['files'].items())
  assert not any(x in n for n in z.namelist() for x in ['/mariadb/data/','/brain/memory/','/player-address/','/.env','Smoke.java'])
 source_files={f.relative_to(ROOT).as_posix():sha(f.read_bytes()) for folder in ['build','tools','.github/workflows'] for f in (ROOT/folder).rglob('*') if f.is_file() and '__pycache__' not in f.parts}
 js(out/'source-report.json',{'files':source_files,'sha256':sha(json.dumps(source_files,sort_keys=True).encode()),'github_commit':os.environ.get('GITHUB_SHA'),'no_installed_game_input':True})
 js(out/'build-report.json',{'passed':True,'share_version':version,'upstream_version':lock['upstream_version'],'artifact':result.name,'sha256':sha(result.read_bytes()),'bytes':result.stat().st_size,'reference_payload_files':len(recipes),'raw_jar_differs_only_by_deterministic_zip_container':True,'requires_windows_smoke':True})
 write(out/'SHA256.txt',sha(result.read_bytes())+'  '+result.name+'\n')
 print('Built',result,'from pinned public inputs + reviewed source; no installed game used')
def audit(args):
 lock,zips=archives(args.cache,args.offline)
 with urllib.request.urlopen('https://updates.l2livingworlds.space/releases.json',timeout=60) as r:feed=json.load(r)
 latest=next(x for x in feed if x['tag_name'].endswith('-patch') and not x.get('draft') and not x.get('prerelease'))
 report={'reviewed':lock['upstream_version'],'latest_patch':latest['tag_name'],'update_available':latest['tag_name']!=lock['upstream_version']+'-patch','notes':latest['body'],'action':'Cloud must review changes, rebase recipes/hooks, update pinned inputs and tests; audit never installs or publishes automatically.'}
 js(Path(args.out)/'upstream-audit.json',report);print(json.dumps(report,ensure_ascii=False,indent=2))
def review_core(args):
 out=Path(args.out).resolve();assert not out.exists() or not any(out.iterdir()),'Use empty review output'
 lock,zips=archives(args.cache,args.offline);runtime=out/'runtime';extract_native(zips,runtime)
 core(runtime,out/'core',java_home(runtime,args.java_home),reference=False)
 print('REVIEW ONLY: candidate reference in',out/'core/core-reference.candidate.json','; no installable artifact. Inspect changed classes/translations/hooks before accepting.')
if __name__=='__main__':
 if hasattr(sys.stdout,'reconfigure'):sys.stdout.reconfigure(encoding='utf-8')
 p=argparse.ArgumentParser();p.add_argument('command',choices=['build','audit','review-core']);p.add_argument('--cache',default='.build-cache');p.add_argument('--out',default='dist-update');p.add_argument('--java-home');p.add_argument('--offline',action='store_true');args=p.parse_args()
 {'build':run_build,'audit':audit,'review-core':review_core}[args.command](args)
