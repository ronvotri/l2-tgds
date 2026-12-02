"""Deterministic GM item reference generated from reviewed server item templates."""
import csv,io,json,xml.etree.ElementTree as ET

def rows(zips,extras=()):
    sources={}
    for z in zips.values():
        for name in z.namelist():
            if name.startswith('game/data/stats/items/') and name.endswith('.xml'):
                sources[name]=z.read(name)
    sources.update(dict(extras))
    result={}
    for path,data in sorted(sources.items()):
        root=ET.fromstring(data)
        for node in root.findall('item'):
            if not node.get('id') or not node.get('name'):continue
            values={n.get('name'):n.get('val','') for n in node.findall('set')}
            ident=int(node.get('id'))
            assert ident not in result or '/custom/' in path,('Duplicate item template',ident,path)
            result[ident]={'id':ident,'name':node.get('name'),'type':node.get('type',''),'grade':values.get('crystal_type','NONE'),'stackable':values.get('is_stackable','false'),'source':path,'command':f'//create_item {ident} 1'}
    assert result[57]['name']=='Adena' and len(result)>8000
    return [result[n] for n in sorted(result)]

def generate(data,format):
    if format=='csv':
        text=io.StringIO(newline='');writer=csv.DictWriter(text,fieldnames=list(data[0]),lineterminator='\r\n');writer.writeheader();writer.writerows(data);return ('\ufeff'+text.getvalue()).encode('utf-8')
    assert format=='html'
    payload=json.dumps(data,ensure_ascii=False,separators=(',',':')).replace('<','\\u003c')
    return ('''<!doctype html><html lang="vi"><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1"><title>Tra ID vật phẩm Lineage II</title>
<style>body{font:16px system-ui;background:#141310;color:#e7e1d2;max-width:1150px;margin:24px auto;padding:0 18px}h1{color:#d1ac53}input,select,button{font:inherit;padding:9px;background:#25231c;color:inherit;border:1px solid #77683f;border-radius:5px}input{min-width:260px}table{border-collapse:collapse;width:100%;margin:16px 0}td,th{padding:10px;text-align:left;border-bottom:1px solid #454035}small{color:#bdb49d}code{user-select:all;color:#edd48a}#status{min-height:24px}</style>
<h1>Danh mục ID vật phẩm</h1><p>Tra ID hoặc tên tiếng Anh; bấm Sao chép rồi dán lệnh vào chat game khi đã bật GM. Tài liệu chạy offline, không cần AI hoặc Internet.</p>
<p><code>//admin</code> mở bảng GM · <code>//itemcreate</code> mở tạo đồ · <code>//create_item 57 1000000</code> tạo 1 triệu Adena.</p>
<p><small>Danh sách lấy từ item template của server, gồm cả đồ nhiệm vụ, đồ NPC và module. Có ID không đồng nghĩa nhân vật mặc/dùng được. Vũ khí/giáp nên tạo 1 món; không nhập dấu phân cách hàng nghìn. Tạo đồ không tự bật GM hay thay cấu hình.</small></p>
<label>Tìm <input id="q" placeholder="57, Adena, Blue Wolf..."></label> <label>Loại <select id="type"><option value="">Tất cả</option></select></label> <label>Grade <select id="grade"><option value="">Tất cả</option></select></label>
<p id="status" role="status"></p><table><thead><tr><th>ID</th><th>Tên</th><th>Loại / Grade</th><th>Lệnh tạo 1 món</th></tr></thead><tbody id="rows"></tbody></table><button id="prev">Trang trước</button> <span id="page"></span> <button id="next">Trang sau</button>
<script>const DATA='''+payload+''';const $=id=>document.getElementById(id);const fold=s=>s.normalize('NFD').replace(/[\u0300-\u036f]/g,'').replace(/đ/g,'d').toLowerCase();let page=0;let matched=[];
for(const field of ['type','grade'])for(const value of [...new Set(DATA.map(r=>r[field]))].sort()){const o=document.createElement('option');o.value=value;o.textContent=value;$(field).append(o)}
function render(){matched=DATA.filter(r=>(!$('type').value||r.type===$('type').value)&&(!$('grade').value||r.grade===$('grade').value)&&fold(r.id+' '+r.name).includes(fold($('q').value.trim())));const pages=Math.max(1,Math.ceil(matched.length/100));page=Math.min(page,pages-1);$('rows').replaceChildren();for(const row of matched.slice(page*100,page*100+100)){const tr=document.createElement('tr');for(const text of [row.id,row.name,row.type+' / '+row.grade]){const td=document.createElement('td');td.textContent=text;tr.append(td)}const td=document.createElement('td'),code=document.createElement('code'),button=document.createElement('button');code.textContent=row.command;button.textContent='Sao chép';button.onclick=async()=>{try{await navigator.clipboard.writeText(row.command);$('status').textContent='Đã sao chép: '+row.command}catch{$('status').textContent='Hãy chọn và sao chép lệnh: '+row.command}};td.append(code,' ',button);tr.append(td);$('rows').append(tr)}$('status').textContent=matched.length+' / '+DATA.length+' vật phẩm';$('page').textContent=(page+1)+' / '+pages;$('prev').disabled=page===0;$('next').disabled=page===pages-1}
for(const id of ['q','type','grade'])$(id).addEventListener('input',()=>{page=0;render()});$('prev').onclick=()=>{page--;render()};$('next').onclick=()=>{page++;render()};render();</script></html>''').encode('utf-8')
