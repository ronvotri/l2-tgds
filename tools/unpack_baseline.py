"""Expose compressed reference translations for cloud edits; output is not automatically shipped."""
from pathlib import Path
import argparse,base64,gzip,json
import build_update as b
def unpack(out,pattern):
 count=0
 for f in sorted((b.DATA/'baseline/server-pages').glob('*.jsonl.gz.b64')):
  for line in gzip.decompress(base64.b64decode(f.read_bytes())).decode('utf-8').splitlines():
   row=json.loads(line)
   if pattern.lower() in row['path'].lower():b.write(b.safe(out,row['path']),row['text']);count+=1
 print('Unpacked',count,'reference pages. New/changed pages must be explicitly added to cumulative recipes.')
if __name__=='__main__':
 p=argparse.ArgumentParser();p.add_argument('--out',default='review-update/baseline');p.add_argument('--contains',default='');a=p.parse_args();unpack(a.out,a.contains)
