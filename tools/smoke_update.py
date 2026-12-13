"""Fresh throwaway DB + native server startup/loot/buff regression. Windows only."""
from pathlib import Path
import argparse,subprocess,socket,time,re,os,json,shutil
import build_update as b
def port():
 with socket.socket() as s:s.bind(('127.0.0.1',0));return s.getsockname()[1]
def ini(path,values):
 s=path.read_text(encoding='utf-8-sig')
 for key,value in values.items():
  pattern=r'(?m)^'+re.escape(key)+r'\s*=.*$'
  s=re.sub(pattern,key+' = '+str(value),s) if re.search(pattern,s) else s+'\n'+key+' = '+str(value)+'\n'
 b.write(path,s)
def smoke(out):
 out=Path(out).resolve();runtime=out/'work/runtime';assert runtime.is_relative_to(out) and (out/'build-report.json').is_file()
 import uuid
 dbdir=runtime/'mariadb'/('ci-data-'+uuid.uuid4().hex[:10]);assert not dbdir.exists(),'Fresh isolated DB required'
 dbdir.parent.mkdir(exist_ok=True);dbport,gameport,loginport,linkport=port(),port(),port(),port()
 for name in ['LootPolicySmoke','BuffDurationSmoke','SagaSpawnSmoke','ShotCycleSmoke','SubclassSmoke','SubclassFlowSmoke','ShotFlowSmoke','CustomBotsFlowSmoke','PartyDeathSmoke','Update12Smoke','GmVisibilitySmoke','RecorderFilterSmoke','BuildSmoke']:
  b.write(runtime/'game/data/scripts/custom'/name/(name+'.java'),(b.DATA/'java'/(name+'.java')).read_bytes())
  (runtime/'game/log'/(name+'.json')).unlink(missing_ok=True)
 # Test the delivered recorder source with synthetic actors while its real module remains off.
 src=runtime/'game/modules/combat-recorder/scripts/CombatRecorderModule.java'
 b.write(runtime/'game/data/scripts/custom/RecorderFilterSmoke/CombatRecorderModule.java',src.read_bytes())
 # Exercise the delivered Vietnamese handbook/menu, not only native English callbacks.
 payload=out/('Patch-'+b.load(out/'build-report.json')['share_version'])/'payload/Du-lieu'
 for src in (payload/'game/data/lang/vi').rglob('*'):
  if src.is_file():
   dst=runtime/src.relative_to(payload);dst.parent.mkdir(parents=True,exist_ok=True);shutil.copyfile(src,dst)
 src=payload/'game/data/scripts/custom/PlayerGuide/PlayerGuide.java'
 dst=runtime/'game/data/scripts/custom/PlayerGuide/PlayerGuide.java';dst.parent.mkdir(parents=True,exist_ok=True);shutil.copyfile(src,dst)
 ini(runtime/'game/config/Custom/MultilingualSupport.ini',{'MultiLangEnable':'True','MultiLangDefault':'vi','MultiLangAllowed':'en;vi'})
 ini(runtime/'game/modules/living-population/config/module.ini',{'PopulationSize':0,'CustomBotsBoard':'True'})
 ini(runtime/'game/config/Custom/FakePlayers.ini',{'FakePlayerDeployCount':0,'FakePlayerTownCrowd':'False'})
 ini(runtime/'game/config/Server.ini',{'GameserverHostname':'127.0.0.1','GameserverPort':gameport,'LoginHost':'127.0.0.1','LoginPort':linkport})
 for f in (runtime/'game/config').rglob('*.ini'):
  if 'ClassicPort' in f.read_text(encoding='utf-8-sig'):ini(f,{'ClassicPort':0})
 ini(runtime/'login/config/Server.ini',{'LoginserverHostname':'127.0.0.1','LoginserverPort':loginport,'LoginHostname':'127.0.0.1','LoginPort':linkport,'ClassicLoginPort':0,'AcceptNewGameServer':'True'})
 for folder in ['game','login']:
  ini(runtime/folder/'config/Interface.ini',{'EnableGUI':'False'})
  ini(runtime/folder/'config/Database.ini',{'URL':f'jdbc:mysql://127.0.0.1:{dbport}/l2_cloud_ci?useUnicode=true&characterEncoding=utf-8&allowPublicKeyRetrieval=true&useSSL=false','Login':'root','Password':'','BackupDatabase':'False'})
 bin=runtime/'mariadb/bin';install=next((p for p in [bin/'mariadb-install-db.exe',bin/'mysql_install_db.exe'] if p.exists()))
 # The CI database is always created under the build output. No external DB accepted.
 subprocess.run([str(install),'--datadir='+str(dbdir)],check=True,stdout=subprocess.DEVNULL)
 logs=out/'smoke-logs';logs.mkdir(exist_ok=True);handles=[];processes=[];success=False
 try:
  log=(logs/'database.txt').open('w');handles.append(log)
  db=subprocess.Popen([str(bin/'mysqld.exe'),'--datadir='+str(dbdir),'--port='+str(dbport),'--bind-address=127.0.0.1','--skip-name-resolve','--console'],stdout=log,stderr=subprocess.STDOUT);processes.append(db)
  deadline=time.monotonic()+60
  while True:
   with socket.socket() as s:
    if s.connect_ex(('127.0.0.1',dbport))==0:break
   assert time.monotonic()<deadline and db.poll() is None,'DB did not start';time.sleep(.5)
  mysql=[str(bin/'mysql.exe'),'--skip-ssl','-h127.0.0.1','-P'+str(dbport),'-uroot']
  subprocess.run(mysql+['-e','CREATE DATABASE l2_cloud_ci CHARACTER SET utf8mb4;'],check=True)
  for group in ['login','game']:
   for f in sorted((runtime/'db_installer/sql'/group).glob('*.sql')):
    subprocess.run(mysql+['l2_cloud_ci'],input=f.read_bytes(),check=True,stdout=subprocess.DEVNULL)
  home=b.java_home(runtime);java=str(home/'bin/java.exe');cp=str(runtime/'libs/*')
  for folder,entry in [('login','org.l2jmobius.loginserver.LoginServer'),('game','org.l2jmobius.gameserver.GameServer')]:
   log=(logs/(folder+'.txt')).open('w',encoding='utf-8');handles.append(log)
   process=subprocess.Popen([java,'-Xmx3g','-Dfile.encoding=UTF-8','-Djava.util.logging.manager=org.l2jmobius.log.ServerLogManager','-cp',cp,entry],cwd=runtime/folder,stdout=log,stderr=subprocess.STDOUT);processes.append(process)
  game=processes[-1];deadline=time.monotonic()+420
  while game.poll() is None and time.monotonic()<deadline:time.sleep(2)
  assert game.poll()==0,'Game startup/QA/shutdown failed or timed out; inspect smoke logs'
  tests={n:b.load(runtime/'game/log'/(n+'.json')) for n in ['BuildSmoke','LootPolicySmoke','BuffDurationSmoke','SagaSpawnSmoke','ShotCycleSmoke','SubclassSmoke','SubclassFlowSmoke','ShotFlowSmoke','CustomBotsFlowSmoke','PartyDeathSmoke','Update12Smoke','GmVisibilitySmoke','RecorderFilterSmoke']}
  assert all(v['passed'] for v in tests.values()),tests
  text=(logs/'game.txt').read_text(encoding='utf-8',errors='replace')
  assert '[Modules] 6 module(s) enabled, 0 refused.' in text,'Expected six modules including taming'
  assert 'Compilation failed' not in text and 'SEVERE' not in text,'Server error in smoke logs'
  b.js(out/'native-smoke-report.json',{'passed':True,'fresh_db':True,'loopback_only':True,'six_modules':True,'tests':tests,'not_run':['client gameplay','long soak','live AI inference']});success=True
 finally:
  # Stop only child processes started by this test. Never enumerate/stop installed servers.
  for p in reversed(processes[1:]):
   if p.poll() is None:p.terminate()
  if processes:
   subprocess.run([str(bin/'mysqladmin.exe'),'--skip-ssl','-h127.0.0.1','-P'+str(dbport),'-uroot','shutdown'],stdout=subprocess.DEVNULL,stderr=subprocess.DEVNULL)
  for p in processes:
   try:p.wait(timeout=30)
   except subprocess.TimeoutExpired:p.kill();p.wait()
  for h in handles:h.close()
  # The native module source was copied only to exercise it in the test script loader.
  # Remove that duplicate before any later full compile of scripts + module sources.
  (runtime/'game/data/scripts/custom/RecorderFilterSmoke/CombatRecorderModule.java').unlink(missing_ok=True)
 print('PASS: fresh native server, loot, buffs and graceful shutdown' if success else 'Native smoke failed')
if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('--out',default='dist-update');a=p.parse_args();smoke(a.out)
