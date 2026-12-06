const fs=require('node:fs'),vm=require('node:vm'),assert=require('node:assert/strict');
const code=fs.readFileSync(require('node:path').join(__dirname,'../build/overlays/Du-lieu/launcher/config_bridge.js'),'utf8');
let status=404,calls=[];
const ctx={window:{},location:{hash:'#token=test-token'},URLSearchParams,DOMException,Blob,TextDecoder,
 fetch:async(url,opts)=>{calls.push({url,opts});return {status,ok:status===200,json:async()=>({path:'game/log/LivingPopulation-requests.json',kind:'file',revision:'new-rev'})};}};
vm.runInNewContext(code,ctx);
(async()=>{
 const root=await ctx.window.showDirectoryPicker();
 await assert.rejects(()=>root.getFileHandle('missing'),e=>e.name==='NotFoundError');
 for(status of [401,403,409,500])await assert.rejects(()=>root.getFileHandle('missing'),e=>e.name!=='NotFoundError');
 status=200;
 const handle=await root.getFileHandle('LivingPopulation-requests.json',{create:true});
 assert(calls.at(-1).url.endsWith('&create=1'));
 handle.revision='pending-rev';const writable=await handle.createWritable();await writable.write('{"pending":true}');await writable.close();
 const request=calls.at(-1);assert.equal(request.opts.headers['X-L2-Token'],'test-token');
 assert.equal(JSON.parse(request.opts.body).expected_revision,'pending-rev');assert.equal(handle.revision,'new-rev');
 console.log('PASS: missing-file semantics; auth/conflict errors preserved; create; authenticated CAS write');
})().catch(e=>{console.error(e);process.exitCode=1;});
