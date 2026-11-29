"""Download a proposed upstream patch and report changes. Does not alter release/build pins."""
from pathlib import Path
import argparse,json,urllib.request,zipfile,hashlib,shutil
import build_update as b
def prepare(version,share,out,cache):
 assert version.startswith('v') and all(c in 'v0123456789.' for c in version)
 assert all(c in '0123456789.' for c in share)
 out=Path(out).resolve();out.mkdir(parents=True,exist_ok=True)
 lock,old=b.archives(cache)
 url=f'https://updates.l2livingworlds.space/releases/{version}-patch/L2J-Offline-Patch.zip'
 target=out/'official-patch.zip'
 with urllib.request.urlopen(url,timeout=120) as r,target.open('wb') as f:shutil.copyfileobj(r,f)
 previous={n.removeprefix('config-updates/'):b.sha(z.read(n)) for z in old.values() for n in z.namelist() if not n.endswith('/') and not n.startswith('config-backup/')}
 reviewed=[];recipes=b.load(b.DATA/'recipes.json');new=zipfile.ZipFile(target);assert new.testzip() is None
 for entry in new.namelist():
  if entry.endswith('/') or entry.startswith('config-backup/'):continue
  name=entry.removeprefix('config-updates/');content=new.read(entry);digest=b.sha(content)
  if digest==previous.get(name):continue
  reviewed.append({'path':name,'entry':entry,'old_sha256':previous.get(name),'new_sha256':digest,'bytes':len(content),'payload_recipe_exists':'Du-lieu/'+name in recipes,'needs_review':True})
  # Extract only text for the cloud reviewer. Never stage code or old/new binaries as release output.
  if Path(name).suffix in ('.java','.py','.ini','.html','.htm','.xml','.json','.properties','.md','.txt','.ps1','.js'):
   b.write(b.safe(out/'native-text',name),content)
 candidate=json.loads(json.dumps(lock));candidate['upstream_version']=version;candidate['share_version']=share
 candidate['sources'][-1]={'id':'patch','filename':version+'-patch.zip','url':url,'sha256':b.sha(target.read_bytes()),'bytes':target.stat().st_size}
 b.js(out/'sources.lock.candidate.json',candidate);b.js(out/'upstream-changes.json',{'from':lock['upstream_version'],'to':version,'changed':reviewed,'reviewed':False})
 print('Review',len(reviewed),'changed upstream files in',out,'before changing pins, recipes or core reference. No published release modified.')
if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('--upstream',required=True);p.add_argument('--share',required=True);p.add_argument('--out',default='review-update');p.add_argument('--cache',default='.build-cache');a=p.parse_args();prepare(a.upstream,a.share,a.out,a.cache)
