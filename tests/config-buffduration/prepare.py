"""Reproduce 1.0.4.1 and materialize reviewed UI fix into throwaway fixtures."""
from pathlib import Path
import argparse,hashlib,json,re,sys,zipfile
REPO=Path(__file__).resolve().parents[2];sys.path.insert(0,str(REPO/'tools'));import build_update as b
p=argparse.ArgumentParser();p.add_argument('--release',required=True);p.add_argument('--upstream',required=True);p.add_argument('--out',required=True);a=p.parse_args();out=Path(a.out).resolve();out.mkdir(parents=True,exist_ok=True)
assert b.sha(Path(a.release).read_bytes())=='6301480af4a924a08ca8d5b3e177c830c77083b7ab39c379520a3274b256d901','Use the actual published 1.0.4.1 cloud ZIP'
source=next(s for s in b.load(b.DATA/'sources.lock.json')['sources'] if s['id']=='patch')
assert b.sha(Path(a.upstream).read_bytes())==source['sha256']
release=zipfile.ZipFile(a.release);native=zipfile.ZipFile(a.upstream);prefix='Patch-1.0.4.1/payload/Du-lieu/'
recipe=b.load(b.DATA/'recipes.json')['Du-lieu/tools/l2admin/index.html'];fixed=b.materialize(recipe,{'patch':native})
for variant in ['before','fixed']:
 root=out/variant
 for name in ['tools/l2admin/index.html','launcher/config_server.py','launcher/config_bridge.js','game/config/Player.ini','game/config/NPC.ini']:
  f=root/name;f.parent.mkdir(parents=True,exist_ok=True);f.write_bytes(release.read(prefix+name))
 if variant=='fixed':(root/'tools/l2admin/index.html').write_bytes(fixed)
 ini=root/'game/config/Player.ini';text=ini.read_text(encoding='utf-8-sig')
 text=re.sub(r'(?m)^SkillDurationList\s*=([^\r\n]*)',lambda m:'SkillDurationList = '+m[1]+';99999,333;366,321;4215,555',text)
 text+='\n# Custom setting to preserve\nMyBuffMenuTestSetting = keep-me\n'
 ini.write_text(text,encoding='utf-8');(root/'initial-player.ini').write_text(text,encoding='utf-8')
 f=root/'mariadb/data/save.keep';f.parent.mkdir(parents=True,exist_ok=True);f.write_bytes(b'UNCHANGED-SAVE-SENTINEL')
print('Prepared real-release reproduction and fixed UI; no installed server used')
