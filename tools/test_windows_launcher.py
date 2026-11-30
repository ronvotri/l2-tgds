"""Run the BAT extracted from the deliverable ZIP through real Windows cmd.exe.

The executable probe only captures argv/exit status; it never runs the installer,
contacts a server, or opens a game database. Separate installer tests exercise apply().
"""
from pathlib import Path
import os,subprocess,tempfile,zipfile,json,argparse
import build_update as b

PROBE=r'''using System; using System.IO; using System.Text;
class Probe { static int Main(string[] args) {
 File.WriteAllLines(Environment.GetEnvironmentVariable("L2_PATCH_TEST_CAPTURE"),args,new UTF8Encoding(false));
 return int.Parse(Environment.GetEnvironmentVariable("L2_PATCH_TEST_EXIT") ?? "0");
}}'''

def validate(out):
 assert os.name=='nt','Windows cmd.exe is required for the release launcher gate'
 out=Path(out).resolve();version=b.load(b.DATA/'sources.lock.json')['share_version']
 artifact=out/('L2-VietHoa-Patch-1.0-len-'+version+'.zip');name='CAP-NHAT-'+version+'.bat'
 with zipfile.ZipFile(artifact) as z:
  batch=z.read(name)
  for entry in z.namelist():
   if not entry.lower().endswith('.bat'):continue
   raw=z.read(entry)
   assert all(x<128 for x in raw) and b'\n' not in raw.replace(b'\r\n',b''),'Unsafe BAT in deliverable: '+entry
 assert not batch.startswith(b'\xef\xbb\xbf') and all(x<128 for x in batch),'BAT must be ASCII and BOM-free'
 assert b'\n' in batch and b'\n' not in batch.replace(b'\r\n',b''),'BAT must use CRLF, including on GitHub runners'
 cases=[]
 with tempfile.TemporaryDirectory(prefix='L2 BAT cmd regression ') as temp:
  base=Path(temp);source=base/'Probe.cs';source.write_text(PROBE,encoding='ascii');exe=base/'Probe.exe'
  csc=Path(os.environ['WINDIR'])/'Microsoft.NET/Framework64/v4.0.30319/csc.exe'
  subprocess.run([str(csc),'/nologo','/target:exe','/out:'+str(exe),str(source)],check=True,capture_output=True)
  def run(label,root,code=0,runtime=True,installer=True,delayed=False):
   root.mkdir(parents=True,exist_ok=True);(root/name).write_bytes(batch);capture=root/'captured-args.txt'
   if runtime:b.write(root/'Du-lieu/runtime/python/python.exe',exe.read_bytes())
   if installer:b.write(root/('Patch-'+version)/'install.py',b'# Never executed by this argv probe\n')
   env=dict(os.environ,L2_PATCH_TEST_CAPTURE=str(capture),L2_PATCH_TEST_EXIT=str(code))
   # CMD has its own quoting rules; do not feed it argv quoting intended for
   # CommandLineToArgvW (which turns embedded quotes into literal backslashes).
   command='"'+os.environ.get('COMSPEC','cmd.exe')+'" /d /v:'+('on' if delayed else 'off')+' /s /c ""'+str(root/name)+'""'
   r=subprocess.run(command,cwd=base,env=env,input=b'\r\n'*8,capture_output=True,creationflags=subprocess.CREATE_NO_WINDOW,timeout=20)
   text=(r.stdout+r.stderr).decode('utf-8',errors='replace')
   assert r.returncode==(code if runtime and installer else 1),(label,r.returncode,text)
   assert 'not recognized as an internal or external command' not in text,(label,text)
   if runtime and installer:
    argv=capture.read_text(encoding='utf-8-sig').splitlines()
    assert argv==[str(root/('Patch-'+version)/'install.py'),'--root',str(root)+'\\.'],(label,argv)
   else:assert not capture.exists(),label
   cases.append(label)
  for folder in ['ascii','space folder','Máy thử tiếng Việt','Pack & team (1)!']:
   run('success-'+folder,base/folder)
  run('parent-delayed-expansion-on',base/'delayed expansion',delayed=True)
  run('installer-exit-code-23',base/'failed installation',code=23)
  run('missing-runtime',base/'missing runtime',runtime=False)
  run('missing-installer',base/'missing installer',installer=False)
 result={'passed':True,'actual_zip_bat':name,'encoding':'ASCII, no BOM, CRLF','real_cmd_cases':cases,'probe_only_no_services_or_save':True}
 b.js(out/'windows-launcher-report.json',result);print(json.dumps(result,ensure_ascii=False))
 return result

if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('--out',default='dist-update');a=p.parse_args();validate(a.out)
