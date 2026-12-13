"""Offline regression gates on an isolated, source-built world. Never uses installed L2."""
from pathlib import Path
import argparse,json,zipfile,os,sys,importlib.util,tempfile,contextlib,io,hashlib,re,ast,xml.etree.ElementTree as ET
import build_update as b

def installer_tests(out):
 package=next(out.glob('Patch-*'));spec=importlib.util.spec_from_file_location('installer',package/'install.py');m=importlib.util.module_from_spec(spec);spec.loader.exec_module(m)
 manifest=b.load(package/'manifest.json')
 class Closed:
  def __enter__(self):return self
  def __exit__(self,*args):pass
  def settimeout(self,*args):pass
  def connect_ex(self,*args):return 1
 m.socket.socket=Closed;m.subprocess.run=lambda *a,**k:None
 def fixture(root,version):
  data=root/'Du-lieu'
  for n in manifest['files']:b.write(root/n,(package/'payload'/n).read_bytes())
  b.write(root/'CHOI-NGAY.bat','@echo off\n')
  b.js(data/'portable.json',{'share_version':version})
  b.js(data/'Viethoa/active-patch.json',{'server_version':'v0.5.3','files':{'libs/GameServer.jar':manifest['files']['Du-lieu/libs/GameServer.jar']}})
  if version!='1.0':b.js(data/'share-release.json',{'release':version})
  b.write(data/'mariadb/data/save.keep',b'NEVER RESET')
  b.write(data/'brain/player-address/player.json',b'{"address":"ba"}')
  b.write(data/'brain/.env',b'PRIVATE-KEEP')
  for name,key,value in [('Du-lieu/game/config/Custom/FakePlayers.ini','MyCustomOption','keep'),('Du-lieu/game/modules/living-population/config/module.ini','RealPartyMaxSize','5')]:
   f=root/name;s=f.read_text(encoding='utf-8-sig');s=re.sub(r'(?m)^'+key+r'\s*=.*$','',s);b.write(f,s+'\n'+key+' = '+value+'\n')
  return data
 def verify(data):
  assert (data/'mariadb/data/save.keep').read_bytes()==b'NEVER RESET'
  assert (data/'brain/.env').read_bytes()==b'PRIVATE-KEEP'
  assert json.loads((data/'brain/player-address/player.json').read_text())['address']=='ba'
  assert 'MyCustomOption = keep' in (data/'game/config/Custom/FakePlayers.ini').read_text(encoding='utf-8')
  assert 'RealPartyMaxSize = 5' in (data/'game/modules/living-population/config/module.ini').read_text(encoding='utf-8')
  active=b.load(data/'Viethoa/active-patch.json')
  assert all(b.sha((data/n).read_bytes())==h for n,h in active['files'].items())
 versions=list(manifest['ini_bases'])
 try:
  with tempfile.TemporaryDirectory(prefix='L2 CI installer ') as tmp,contextlib.redirect_stdout(io.StringIO()):
   for version in versions:
    root=Path(tmp)/('thử '+version);data=fixture(root,version);m.apply(root,True);m.apply(root);m.apply(root);verify(data)
   for order,expected in [('1540,1539,1061,1060','1539,1061,1060,1540'),('1060,1539','1060,1539')]:
    root=Path(tmp)/('hp-'+order);data=fixture(root,'1.2');f=data/'game/config/Custom/AutoPotions.ini'
    b.write(f,'AutoHpItemIds = '+order+'\n')
    m.apply(root);m.apply(root)
    assert re.search(r'(?m)^AutoHpItemIds\s*=\s*'+expected+r'\s*$',f.read_text(encoding='utf-8-sig')),order
   # New 0.5.17 default must advance, while a user's explicit custom cap stays intact.
   for cap in ['25','50']:
    root=Path(tmp)/('cap-'+cap);data=fixture(root,'1.1');f=data/'game/config/Player.ini'
    text=f.read_text(encoding='utf-8-sig');text=re.sub(r'(?m)^MaxAbnormalStateSuccessRate\s*=.*$','MaxAbnormalStateSuccessRate = '+cap,text);b.write(f,text)
    m.apply(root);text=f.read_text(encoding='utf-8-sig')
    assert re.search(r'(?m)^MaxAbnormalStateSuccessRate\s*=\s*'+('95' if cap=='25' else cap)+r'\s*$',text),cap
    module=(data/'game/modules/living-population/config/module.ini').read_text(encoding='utf-8-sig')
    assert re.search(r'(?m)^ClassChangeAtMaster\s*=\s*False\s*$',module)
    recorder=(data/'game/modules/combat-recorder/config/module.ini').read_text(encoding='utf-8-sig')
    assert re.search(r'(?m)^Enabled\s*=\s*False\s*$',recorder)
   b.js(data/'share-release.json',{'release':'9.0'})
   try:m.apply(root,True);raise RuntimeError('Downgrade accepted')
   except AssertionError:pass
   root=Path(tmp)/'drift';data=fixture(root,'1.0');b.write(data/'libs/GameServer.jar',b'bad')
   try:m.apply(root,True);raise RuntimeError('Drift accepted')
   except AssertionError:pass
   root=Path(tmp)/'rollback';data=fixture(root,'1.0');before={p:p.read_bytes() for p in root.rglob('*') if p.is_file()};replace=m.os.replace;count=[0]
   def fail(src,dst):
    count[0]+=1
    if count[0]==7:raise OSError('CI injected failure')
    return replace(src,dst)
   m.os.replace=fail
   try:
    try:m.apply(root);raise RuntimeError('Failure not injected')
    except OSError:pass
   finally:m.os.replace=replace
   assert all(p.read_bytes()==v for p,v in before.items())
 finally:
  # Restore shared module globals before running Java or other subprocesses.
  socket.socket=REAL_SOCKET;subprocess.run=REAL_RUN
 return {'passed':True,'synthetic_upgrade_markers':versions,'repeat':True,'config_save_credentials_gender_preserved':True,'drift_downgrade_rejected':True,'rollback':True,'genuine_full_1_0_archive_not_available_in_ci':True}

def brain_tests(runtime):
 sys.path.insert(0,str(runtime/'brain'))
 import guide_support as guide,wiki_support as wiki
 questions={'buffduration':'tang thoi gian dance sing the nao?','warlock':'tim Warlock trong GM sao?','alt':'.alt dung the nao?','petcall':'bat pet roi goi ra sao?','loot':'bot nhat do ve tui sao?','curse':'Raid Curse la gi?','raid':'to chuc raid boss the nao?','mana':'Prophet co Empower khong?','team':'lenh !tim pt dung the nao?','admin':'lam sao bat GM?','account':'tao tai khoan the nao?','save':'lam sao luu va tat server?','custombots':'tao bot lv1 class Duelist the nao?','itemids':'list item tao do o dau?','huntsetup':'lenh pull 3 dung sao?','petawaken':'thu cung thuc tinh the nao?','subnoble':'lam nhiem vu Noblesse sao?','classquests':'nhiem vu chuyen nghe the nao?'}
 guide.address_vi.address=lambda _:'bà'
 questions['craftorders']='dat che tao gear voi bot the nao?'
 questions.update(subclasscheck='subclass lam xong quest sao khong doi duoc?',sagacheck='duelist quest khong nhan amulet 7333 sao?',shots='blessed spiritshot chi kich lan dau la sao?')
 for topic,q in questions.items():
  row=guide.lookup(q);assert row and row['id']==topic,(q,topic,row)
  for mode in ['WHISPER','PARTY','SAY','SHOUT']:
   reply=guide.answer(q,'CloudTestBot',mode,{'X-Human':'true','X-Player':'CloudTest'})
   assert reply and len(reply)<=300 and 'ông/bà' not in reply and '[[' not in reply,(q,reply)
 for q in ['buff mana','tan cong','!tim pt lv 40','hom nay tui buon qua']:assert guide.lookup(q) is None,q
 assert wiki.question('spoil Varnish o dau?') and wiki.answer('Prophet co Empower khong?')
 assert not wiki.question('hom nay co tin tuc Viet Nam gi?') and not wiki.question('buff mana')
 for q in ['resing dung sao?','hat lai dung sao?','nhay lai dung sao?']:
  row=guide.lookup(q);assert row and row['id']=='songs',(q,row)
  assert 'resing' in guide.answer(q,'TestBot','WHISPER',{'X-Human':'true'}),q
 for q in ['hat lai','nhay lai','resing','sing again']:assert guide.lookup(q) is None,q
 for q in ['pull 3','camp','gom quai 3','dung gom quai']:assert guide.lookup(q) is None,q
 import quest_support
 assert len(quest_support.DATA)==344
 grounded=b.load(runtime/'brain/knowledge/quest_index_vi.json')['quests']
 tutorial=next(q for q in grounded if q['id']==255)
 corrected=next(page['text'] for page in tutorial['pages'] if page['page']=='tutorial_human009.htm')
 assert 'từ cấp 8 đến 25' in corrected,'AI quest facts must use delivered corrected Vietnamese pages'
 row=quest_support.lookup('quest 235 bat dau o dau?');assert row and row['starters']
 assert 'GAME QUEST FACTS' in quest_support.instruction('quest 235 bat dau o dau?')
 assert quest_support.lookup('quest 99999 bat dau o dau?') is None
 assert 'đừng bịa' in quest_support.instruction('quest 99999 bat dau o dau?')
 assert wiki.question('lam sao lot xac thu cung?') and wiki.question('nhiem vu Subclass bat dau the nao?')

def catalog_tests(out):
 import csv
 package=next(out.glob('Patch-*'));payload=package/'payload'
 rows=list(csv.DictReader((payload/'DANH-MUC-VAT-PHAM.csv').read_text(encoding='utf-8-sig').splitlines()))
 assert len(rows)==9215 and len({r['id'] for r in rows})==9215
 indexed={int(r['id']):r for r in rows}
 assert indexed[57]['name']=='Adena' and indexed[9300]['name']=='Broken Beast Flute'
 assert all(r['command']=='//create_item '+r['id']+' 1' for r in rows)
 html=(payload/'DANH-MUC-VAT-PHAM.html').read_text(encoding='utf-8')
 data,_=json.JSONDecoder().raw_decode(html.split('const DATA=',1)[1]);assert len(data)==len(rows)
 assert html==(payload/'Du-lieu/tools/DANH-MUC-VAT-PHAM.html').read_text(encoding='utf-8')
 return {'passed':True,'items':len(rows),'unique_ids':True,'taming_included':True,'html_csv_same':True}

import socket,subprocess
REAL_SOCKET=socket.socket;REAL_RUN=subprocess.run
def validate(out):
 out=Path(out).resolve();work=out/'work';runtime=work/'runtime';home=b.java_home(runtime);cp=str(runtime/'libs/GameServer.jar')+os.pathsep+str(runtime/'libs/*')
 import test_windows_launcher
 test_windows_launcher.validate(out)
 import test_powershell_ui
 test_powershell_ui.validate(out)
 classes=work/'qa-classes';classes.mkdir(exist_ok=True)
 # Reflect only modified classes. The full script compiler checks the native core API.
 refs=b.load(b.DATA/'core-reference.json')['entries']
 b.write(work/'core-classes.txt','\n'.join(n[:-6].replace('/','.') for n in refs if n.endswith('.class') and '/custom/' in n))
 b.java('javac',home,'-encoding','UTF-8','-cp',cp,'-d',classes,b.DATA/'java/CheckMerge.java',runtime/'game/data/scripts/handlers/chat/channels/VietnameseCommands.java',b.DATA/'java/TestHtml.java')
 b.java('java',home,'-Xmx3g','-cp',str(classes)+os.pathsep+cp,'CheckMerge',work,cwd=runtime/'game')
 b.java('java',home,'-cp',str(classes)+os.pathsep+cp,'TestHtml',runtime/'game','after',cwd=runtime/'game')
 # XML and quest navigation: translating labels must not translate bypass/actions.
 xml=0
 for f in runtime.rglob('*.xml'):
  if any(x in f.parts for x in ('jre','mariadb')):continue
  ET.parse(f);xml+=1
 actions=0
 for f in (runtime/'game/data/lang/vi').rglob('*'):
  if not f.is_file() or f.suffix not in ('.htm','.html'):continue
  relative=f.relative_to(runtime/'game/data/lang/vi');original=runtime/'game'/relative
  if 'Q00336_CoinsOfMagic' not in f.parts or not original.exists():continue
  get=lambda p:re.findall(r'action\s*=\s*[\"\']([^\"\']*)',p.read_text(encoding='utf-8-sig'),re.I)
  assert get(f)==get(original),str(relative);actions+=1
 assert actions>=15,actions
 for f in (runtime/'brain').glob('*.py'):ast.parse(f.read_text(encoding='utf-8-sig'),filename=f.name)
 brain_tests(runtime)
 import test_living_trade_brain
 trade_brain=test_living_trade_brain.check(runtime/'brain/fpc_brain.py')
 import test_ollama_endpoint
 endpoint_tests=test_ollama_endpoint.check(runtime/'brain/ollama_endpoint.py')
 qa_python=os.getenv('L2_TEST_PYTHON',sys.executable)
 subprocess.run([qa_python,'-X','utf8',str(b.ROOT/'tools/test_brain_routes.py'),'--brain',str(runtime/'brain'),'--report',str(out/'brain-route-report.json')],check=True)
 brain_routes=b.load(out/'brain-route-report.json');assert brain_routes['passed']
 result={'passed':True,'full_script_compile':True,'html_cold_fallback':True,'xml_files':xml,'quest_action_pages':actions,'python_syntax':True,'model_free_handbook_wiki_personality':True,'living_trade_brain':trade_brain,'ollama_endpoint':endpoint_tests,'brain_routes':brain_routes,'catalog':catalog_tests(out),'installer':installer_tests(out),'not_run':['client gameplay','Classic client','AI model inference','long economy soak','native loot/buff runtime (separate smoke job)']}
 b.js(out/'qa-report.json',result);print(json.dumps(result,indent=2))
if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('--out',default='dist-update');a=p.parse_args();validate(a.out)
