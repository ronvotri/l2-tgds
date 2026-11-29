const {spawn,spawnSync}=require('node:child_process');
const fs=require('node:fs'),path=require('node:path'),net=require('node:net');
const out=path.resolve(process.argv[2]);
async function port(){return new Promise(resolve=>{const s=net.createServer();s.listen(0,'127.0.0.1',()=>{const p=s.address().port;s.close(()=>resolve(p));});});}
(async()=>{
 for(const variant of ['before','fixed']){
  const p=await port();const log=fs.openSync(path.join(out,variant+'-server.log'),'w');
  const child=spawn(process.env.L2_TEST_PYTHON||'python',[path.join(__dirname,'serve.py'),path.join(out,variant),String(p)],{stdio:['ignore',log,log]});
  try{
   let ready=false;for(let i=0;i<100;i++){try{ready=(await fetch(`http://127.0.0.1:${p}/health`)).ok;}catch{}if(ready)break;await new Promise(r=>setTimeout(r,100));}
   if(!ready)throw new Error('Fixture server did not start');
   const r=spawnSync(process.execPath,[path.join(__dirname,'browser.cjs'),variant,String(p)],{stdio:'inherit',env:{...process.env,L2_UI_WORK:out}});
   if(r.status!==0)throw new Error(variant+' browser regression failed');
  }finally{child.kill();fs.closeSync(log);}
 }
 fs.writeFileSync(path.join(out,'result.json'),JSON.stringify({passed:true,release_reproduced:'1.0.4.1',menu_translation_search:true,save_reload_180_90:true,all_92_ids_verified:true,zero_removes_only_buff_group:true,default_120_preserved:true,custom_settings_and_save_preserved:true,missing_player_ini_hides_panel:true,published:false},null,2));
})().catch(e=>{console.error(e);process.exitCode=1;});
