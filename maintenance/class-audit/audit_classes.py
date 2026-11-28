from pathlib import Path
import re,json,xml.etree.ElementTree as ET,collections
P=Path(__file__).resolve().parent;R=Path('E:/L2');S=P/'staged'
classes={int(c.attrib['classId']):c.attrib for c in ET.parse(R/'game/data/stats/players/classList.xml').getroot().findall('class')}
seen=collections.Counter();pages=[];bad=[]
for f in (R/'game/data/html/admin/setclass').glob('*.htm'):
 native=f.read_text(encoding='utf-8-sig');local=(S/'game/data/lang/vi/data/html/admin/setclass'/f.name).read_text(encoding='utf-8-sig')
 buttons=lambda t:re.findall(r'<button value="([^"]*)" action="bypass -h admin_setclass (\d+)"',t)
 a,b=buttons(native),buttons(local);assert a==b,('Localized mismatch',f.name)
 for label,raw in b:
  cid=int(raw);seen[cid]+=1;assert cid in classes,('Invalid ID',f.name,cid)
  canonical=classes[cid]['name']
  if label.lower().replace(' ','')!=canonical.lower().replace(' ',''):
   bad.append({'page':f.name,'id':cid,'button':label,'canonical':canonical})
 for target in re.findall(r'admin_html setclass/([^" ]+)',local):assert (R/'game/data/html/admin/setclass'/target).is_file(),target
 pages.append(f.name)
missing=sorted(set(classes)-set(seen));duplicate={k:v for k,v in seen.items() if v>1}
report={'passed':not missing and not duplicate,'gm_pages':len(pages),'classes':len(classes),'buttons':sum(seen.values()),'missing_ids':missing,'duplicate_ids':duplicate,'native_short_name_differences':bad,'warlock':classes[14],'arcana_lord':classes[96],'scope':'GM class menu only; no live job changes performed'}
(P/'class-audit.json').write_text(json.dumps(report,ensure_ascii=False,indent=2),encoding='utf-8');print(json.dumps(report,ensure_ascii=False))
