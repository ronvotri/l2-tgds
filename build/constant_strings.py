import struct
def rewrite(b):
 n=struct.unpack_from('>H',b,8)[0];pos=10;i=1;entries=[];refs=set()
 while i<n:
  start=pos;t=b[pos];pos+=1;v=None
  if t==1:
   size=struct.unpack_from('>H',b,pos)[0];pos+=2;v=b[pos:pos+size].decode('utf-8',errors='replace');pos+=size
  elif t in (3,4):pos+=4
  elif t in (5,6):pos+=8
  elif t in (7,8,16,19,20):
   if t==8:refs.add(struct.unpack_from('>H',b,pos)[0])
   pos+=2
  elif t in (9,10,11,12,17,18):pos+=4
  elif t==15:pos+=3
  else:raise ValueError(t)
  entries.append((i,t,v,b[start:pos]));i+=2 if t in (5,6) else 1
 body=b[pos:];rebuilt=bytearray();diff=[];added=[]
 values={i:v for i,t,v,raw in entries if t==1}
 for i,t,v,raw in entries:
  # A UTF8 entry can also be a field name. Give CONSTANT_String a separate UTF8
  # entry so translating "rebuffing" cannot rename the program's rebuffing field.
  if t==8:
   v=values[struct.unpack_from('>H',raw,1)[0]]
  if t==8 and v.replace('\x01','XXX') in MAP:
   key=v.replace('\x01','XXX');new=MAP[key].replace('XXX','\x01')
   assert new.count('\x01')==v.count('\x01'),key
   assert '\x00' not in new and all(ord(c)<=65535 for c in new)
   encoded=new.encode('utf-8');raw=b'\x08'+struct.pack('>H',n+len(added))
   added.append(b'\x01'+struct.pack('>H',len(encoded))+encoded)
   diff.append({'source':key,'translation':MAP[key]});found.add(key)
  rebuilt+=raw
 out=bytearray(b[:8]+struct.pack('>H',n+len(added)))+rebuilt+b''.join(added)+body
 assert out[-len(body):]==body
 return bytes(out),diff
