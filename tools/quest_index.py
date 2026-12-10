"""Quest facts, not inferred event order: starters, declared levels and reference dialogue."""
from pathlib import Path
import re,json,gzip,base64,html
def build(zips,baseline,overrides=None):
    sources={n:z.read(n) for z in zips.values() for n in z.namelist() if n.startswith('game/data/') and n.endswith(('.java','.htm','.html','.xml'))}
    names={}
    import xml.etree.ElementTree as ET
    for name,data in sources.items():
        if name.startswith('game/data/stats/npcs/') and name.endswith('.xml'):
            for node in ET.fromstring(data).findall('npc'):
                if node.get('id') and node.get('name'):names[int(node.get('id'))]=node.get('name')
    translated={}
    for file in sorted((Path(baseline)/'server-pages').glob('*.jsonl.gz.b64')):
        for line in gzip.decompress(base64.b64decode(file.read_bytes())).decode().splitlines():
            row=json.loads(line);path=row['path']
            if '/quests/Q' in path and path.endswith(('.htm','.html')):translated[path[path.index('data/scripts/quests/'):]]=row['text']
    # Delivered page corrections take precedence over the frozen reference translation.
    translated.update(overrides or {})
    result=[]
    for name,raw in sorted(sources.items()):
        found=re.fullmatch(r'game/data/scripts/quests/(Q(\d+)_([^/]+))/\1\.java',name)
        if not found:continue
        folder,number,short=found.groups();script=raw.decode('utf-8-sig');consts={k:int(v.replace('_','')) for k,v in re.findall(r'\bint\s+(\w+)\s*=\s*(\d[\d_]*)\s*;',script)}
        def resolve(token):
            token=token.strip();return int(token) if token.isdigit() else consts.get(token)
        starts=[]
        for args in re.findall(r'\baddStartNpc\(([^)]+)\)',script):
            for token in args.split(','):
                ident=resolve(token)
                if ident and ident not in starts:starts.append(ident)
        levels=[resolve(x) for x in re.findall(r'\baddCondMinLevel\((\w+)',script)];levels=[x for x in levels if x is not None]
        pages=[];prefix='game/data/scripts/quests/'+folder+'/'
        for path,data in sorted(sources.items()):
            if not path.startswith(prefix) or not path.endswith(('.htm','.html')):continue
            source=translated.get(path.removeprefix('game/'),data.decode('utf-8-sig'));text=html.unescape(re.sub('<[^>]*>',' ',source));text=re.sub(r'\s+',' ',text).strip()
            if text:pages.append({'page':Path(path).name,'text':text[:1800]})
        title=re.sub(r'(?<=[a-z])(?=[A-Z])',' ',short)
        result.append(dict(id=int(number),key=folder,name=title,starters=[dict(id=n,name=names.get(n,'NPC '+str(n))) for n in starts],min_level=min(levels) if levels else None,pages=pages,source=name))
    assert len(result)>200
    return json.dumps({'schema':1,'quests':result,'note':'Dialogue pages are reference facts, not ordered steps or player progress.'},ensure_ascii=False,separators=(',',':')).encode('utf-8')
