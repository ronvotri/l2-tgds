// Use this bundle's scoped, authenticated loopback bridge instead of browser folder pickers.
(()=>{
 const token=new URLSearchParams(location.hash.slice(1)).get('token')||'';
 async function api(url,options={}){
  const r=await fetch(url,{...options,headers:{'X-L2-Token':token,...options.headers}});
  if(r.status===404)throw new DOMException('Chưa có tệp hoặc thư mục này.','NotFoundError');
  if(!r.ok)throw new Error('Không đọc/lưu được cấu hình ('+r.status+'). Mở lại CAU-HINH.bat.');
  return r;
 }
 class Handle{
  constructor(path,kind){this.path=path;this.kind=kind;this.name=path.split('/').pop();}
  async queryPermission(){return 'granted';} async requestPermission(){return 'granted';}
  async isSameEntry(other){return !!other&&other.path===this.path;}
  async getDirectoryHandle(name){return this.child(name,'directory');}
  async getFileHandle(name,options={}){return this.child(name,'file',options.create);}
  async child(name,kind,create=false){
   const path=this.path+'/'+name;
   const item=await (await api('/api/stat?path='+encodeURIComponent(path)+(create?'&create=1':''))).json();
   if(item.kind!==kind)throw new Error('Sai loại tệp/thư mục');return new Handle(item.path,item.kind);
  }
  async *values(){for(const x of await (await api('/api/list?path='+encodeURIComponent(this.path))).json())yield new Handle(x.path,x.kind);}
  async *entries(){for await(const x of this.values())yield [x.name,x];}
  [Symbol.asyncIterator](){return this.entries();}
  async getFile(){const r=await api('/api/file?path='+encodeURIComponent(this.path));this.revision=r.headers.get('X-L2-Revision');const blob=await r.blob();return new File([blob],this.name,{type:blob.type});}
  async createWritable(){
   const path=this.path,handle=this,expected_revision=this.revision;let text='';
   return {async write(value){if(value&&value.type==='write')value=value.data;text=typeof value==='string'?value:value instanceof Blob?await value.text():new TextDecoder().decode(value);},async close(){const saved=await (await api('/api/file',{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify({path,text,expected_revision})})).json();handle.revision=saved.revision;},async abort(){}};
  }
 }
 window.showDirectoryPicker=async options=>new Handle(options&&options.id==='l2admin-data'?'game/data':'game','directory');
 window.L2PortableConfig={Handle,async connect(){
  try{
   await loadFromHandle(new Handle('game','directory'));
   const button=document.getElementById('reopenBtn');if(button)button.textContent='Tải lại cấu hình';
   const pill=document.getElementById('folderPill');if(pill)pill.innerHTML='Đang chỉnh: <b>Bản demo này</b>';
  }catch(e){console.error(e);toast('Chưa kết nối được cấu hình. Hãy mở lại CAU-HINH.bat.',true);}
 }};
})();
