const {chromium}=require('playwright');
const fs=require('node:fs'),path=require('node:path'),assert=require('node:assert/strict');
(async()=>{
 const variant=process.argv[2],port=process.argv[3],work=process.env.L2_UI_WORK||__dirname,root=path.join(work,variant);
 const browser=await chromium.launch({channel:'msedge',headless:true});
 try {
 const page=await browser.newPage({viewport:{width:1440,height:1000}});const errors=[];page.on('pageerror',e=>errors.push(e.message));
 await page.goto(`http://127.0.0.1:${port}/#token=isolated-buff-test`);
 await page.waitForSelector('#editor:not(.hidden)');
 await page.waitForTimeout(500);
 const nav=page.locator('#tabs');console.log('nav ids',await page.locator('[data-tab]').evaluateAll(es=>es.map(e=>[e.dataset.tab,e.textContent])));
 await page.screenshot({path:path.join(work,variant+'-overview.png'),fullPage:true});
 const info=await page.evaluate(()=>({groups:navItems().map(g=>({group:g.group,ids:g.items.map(i=>i.id)})),buff:PANELS.find(p=>p.id==='buffduration'),search:palIndex().filter(i=>i.go==='buffduration')}));
 fs.writeFileSync(path.join(work,variant+'-state.json'),JSON.stringify(info,null,2));
 if(variant==='before'){
  assert(!info.groups.flatMap(g=>g.ids).includes('buffduration'));
  assert(info.search.some(i=>i.key==='ViBuffDurationMinutes'));
  await page.keyboard.press('Control+k');await page.locator('#palInput').fill('buff');
  await page.locator('.pal-res').filter({hasText:'Buff hỗ trợ thông thường'}).first().click();
  await page.locator('.panel[data-panel="buffduration"].active').waitFor();
  await page.screenshot({path:path.join(work,'before-search-finds-buff.png'),fullPage:true});
  console.log('REPRODUCED: World menu missing duration, search opens duration.');
 }else{
  assert.equal(await page.evaluate(()=>window.L2VietnameseUI.translate('Enchant')),'Cấp cường hóa');
  assert.equal(await page.evaluate(()=>window.L2VietnameseUI.translate('The enchant must be a whole number from 0 to 30.')),'Cấp cường hóa phải là số nguyên từ 0 đến 30.');
  const theme=()=>page.evaluate(()=>({scheme:getComputedStyle(document.documentElement).colorScheme,field:getComputedStyle(document.documentElement).getPropertyValue('--field').trim(),bg:getComputedStyle(document.querySelector('select')||document.querySelector('input')).backgroundColor}));
  const dark=await theme();assert.equal(dark.scheme,'dark');assert(dark.field);
  await page.locator('#themeBtn').click();const light=await theme();assert.equal(light.scheme,'light');assert.notEqual(light.field,dark.field);assert.notEqual(light.bg,dark.bg);
  await page.reload();await page.waitForSelector('#editor:not(.hidden)');assert.equal((await theme()).scheme,'light');await page.locator('#themeBtn').click();assert.equal((await theme()).scheme,'dark');
  assert.equal(info.groups.find(g=>g.group==='World').ids.filter(x=>x==='buffduration').length,1);
  const menu=page.locator('[data-tab="buffduration"]');await menu.click();
  assert.equal(await menu.locator('..').locator('h4').textContent(),'Thế giới');
  assert.equal(info.buff.group,'World');assert.equal(info.buff.file,'Player.ini');
  for(const key of ['ViBuffDurationMinutes','ViDanceSongDurationMinutes'])assert.equal(info.buff.fields.find(f=>f.key===key).default,'120');
  const panel=page.locator('.panel[data-panel="buffduration"]');await panel.waitFor({state:'visible'});
  const buff=panel.locator('[data-key="ViBuffDurationMinutes"] input[type=number]');
  const song=panel.locator('[data-key="ViDanceSongDurationMinutes"] input[type=number]');
  assert.equal(await buff.inputValue(),'120');assert.equal(await song.inputValue(),'120');
  await buff.fill('180');await buff.blur();await song.fill('90');await song.blur();
  await page.locator('#saveBtn').click();await page.waitForFunction(()=>dirtyFiles().length===0);
  await page.reload();await page.waitForSelector('[data-tab="buffduration"]');await page.locator('[data-tab="buffduration"]').click();
  assert.equal(await buff.inputValue(),'180');assert.equal(await song.inputValue(),'90');
  await page.screenshot({path:path.join(work,'fixed-saved-180-90.png'),fullPage:true});
  await page.keyboard.press('Control+k');await page.locator('#palInput').fill('buff');
  await page.locator('.pal-res').filter({hasText:'Thời lượng buff'}).first().click();
  assert(await panel.isVisible());
  const persisted=fs.readFileSync(path.join(root,'game/config/Player.ini'),'utf8');
  const groups=await page.evaluate(()=>VI_DURATION_GROUPS);
  const list=s=>new Map((s.match(/^SkillDurationList\s*=\s*(.*)$/m)||[])[1].split(';').filter(Boolean).map(x=>x.trim().split(',').map(x=>x.trim())));
  const initial=fs.readFileSync(path.join(root,'initial-player.ini'),'utf8');
  const values=list(persisted),oldValues=list(initial),targets=new Set(Object.values(groups).flat().map(String));
  for(const id of groups.ViBuffDurationMinutes)assert.equal(values.get(String(id)),'10800');
  for(const id of groups.ViDanceSongDurationMinutes)assert.equal(values.get(String(id)),'5400');
  for(const [id,value]of oldValues)if(!targets.has(id))assert.equal(values.get(id),value);
  assert.equal(persisted.replace(/\r/g,'').replace(/^SkillDurationList\s*=.*$/m,''),initial.replace(/\r/g,'').replace(/^SkillDurationList\s*=.*$/m,''));
  assert(persisted.includes('99999,333')&&persisted.includes('366,321')&&persisted.includes('4215,555'));
  assert(persisted.includes('MyBuffMenuTestSetting = keep-me'));
  assert(!/^(ViBuffDurationMinutes|ViDanceSongDurationMinutes)\s*=/m.test(persisted));
  assert.equal(fs.readFileSync(path.join(root,'mariadb/data/save.keep'),'utf8'),'UNCHANGED-SAVE-SENTINEL');
  await buff.fill('0');await buff.blur();await page.locator('#saveBtn').click();await page.waitForFunction(()=>dirtyFiles().length===0);
  const zero=list(fs.readFileSync(path.join(root,'game/config/Player.ini'),'utf8'));
  for(const id of groups.ViBuffDurationMinutes)assert(!zero.has(String(id)));
  for(const id of groups.ViDanceSongDurationMinutes)assert.equal(zero.get(String(id)),'5400');
  await page.reload();await page.waitForSelector('[data-tab="buffduration"]');await page.locator('[data-tab="buffduration"]').click();
  assert.equal(await buff.inputValue(),'0');assert.equal(await song.inputValue(),'90');
  await buff.fill('120');await buff.blur();await song.fill('120');await song.blur();await page.locator('#saveBtn').click();await page.waitForFunction(()=>dirtyFiles().length===0);
  const iniPath=path.join(root,'game/config/Player.ini');fs.renameSync(iniPath,iniPath+'.test-hidden');
  try{
   await page.reload();await page.waitForSelector('#editor:not(.hidden)');
   assert.equal(await page.locator('[data-tab="buffduration"]').count(),0);
   assert.equal(await page.evaluate(()=>palIndex().filter(i=>i.go==='buffduration').length),0);
  }finally{fs.renameSync(iniPath+'.test-hidden',iniPath);}
  console.log('PASS: World menu, translated labels, search, real bridge save/reload 180/90, custom settings/save preserved.');
 }
 assert.deepEqual(errors,[]);
 }finally{await browser.close();}
})().catch(e=>{console.error(e);process.exitCode=1});
