from pathlib import Path

import argparse, hashlib, json, os, re, shutil, socket, subprocess, sys

from datetime import datetime



if hasattr(sys.stdout, 'reconfigure'):

    sys.stdout.reconfigure(encoding='utf-8')

P = Path(__file__).resolve().parent

load = lambda p: json.loads(p.read_text(encoding='utf-8-sig'))

sha = lambda b: hashlib.sha256(b).hexdigest()

enc = lambda x: json.dumps(x, ensure_ascii=False, indent=2).encode('utf-8')



def merge_ini(old, new, base=None):

    rx = re.compile(r'(?m)^([\w.]+)([ \t]*=[ \t]*)([^\r\n]*)')

    values = {m[1]: m[3] for m in rx.finditer(old)}

    previous = {m[1]:m[3] for m in rx.finditer(base)} if base is not None else {}

    keys = {m[1] for m in rx.finditer(new)}

    keep = {k:v for k,v in values.items() if k not in previous or v.strip()!=previous[k].strip()}

    result = rx.sub(lambda m: m[1]+m[2]+keep.get(m[1], m[3]), new)

    extra = {k:v for k,v in values.items() if k not in keys}

    if extra:

        result += '\n# Thiet lap rieng duoc giu lai khi cap nhat\n'

        result += ''.join(k+' = '+v+'\n' for k,v in extra.items())

    assert all({m[1]:m[3] for m in rx.finditer(result)}[k] == v for k,v in keep.items())

    return result.encode('utf-8')



def apply(root, dry=False):

    root = root.resolve()

    assert (root/'CHOI-NGAY.bat').is_file(), 'Chọn thư mục có CHOI-NGAY.bat và Du-lieu.'

    data = root/'Du-lieu'

    assert (data/'portable.json').is_file(), 'Đây không phải bản chia sẻ độc lập.'

    release = load(P/'manifest.json')

    activepath = data/'Viethoa/active-patch.json'

    active = load(activepath)

    assert active['server_version'] in release.get('supported_server_versions', ['v0.4.5','v0.4.6','v0.4.7','v0.4.9','v0.4.10','v0.5.2','v0.5.3',release['upstream_version']]), 'Bản máy chủ không tương thích patch 1.0.4.1.'

    currentjar = sha((data/'libs/GameServer.jar').read_bytes())

    assert currentjar in release['allowed_base_jars'] + [release['files']['Du-lieu/libs/GameServer.jar']], 'Mã máy chủ không khớp bản chia sẻ 1.0; đã giữ nguyên, không ghi đè.'

    marker = data/'share-release.json'

    current_release = load(marker)['release'] if marker.exists() else '1.0'
    current_revision = load(marker).get('revision', '') if marker.exists() else ''
    ini_base = release.get('ini_revision_bases', {}).get(current_revision, release.get('ini_bases', {}).get(current_release, {}))

    if marker.exists():

        assert load(marker)['release'] in release['supported_upgrade_from'], 'Không cài patch cũ lên bản mới hơn.'

    for name, digest in active['files'].items():

        f = (data/name).resolve()

        assert f.is_relative_to(data.resolve()), name

        assert f.is_file() and sha(f.read_bytes()) == digest, 'Tệp đã bị sửa ngoài bản Việt hóa: '+name

    files = {}

    removals=[]

    for name,digest in release.get('remove_files',{}).items():

        assert name=='Du-lieu/game/data/teleporters/others/30162.xml', 'Invalid removal'

        f=(root/name).resolve();assert f.is_relative_to(root)

        if f.exists():assert sha(f.read_bytes())==digest,'Teleport cũ đã tùy chỉnh, cần gộp riêng: '+name

        removals.append(f)

    assert not any((data/'config-updates').rglob('*.ini')), 'Có cấu hình native đang chờ áp dụng; cần kiểm tra trước.'

    for name, digest in release['files'].items():

        src = P/'payload'/name

        b = src.read_bytes()

        assert sha(b) == digest, 'Patch hỏng hoặc giải nén thiếu: '+name

        target = (root/name).resolve()

        assert target.is_relative_to(root), name

        assert not any(x in name for x in ('/mariadb/data/','/brain/memory/','/player-address/')), name

        if name.endswith('.ini') and target.is_file():

            b = merge_ini(target.read_text(encoding='utf-8-sig'), b.decode('utf-8-sig'),ini_base.get(name))

        files[target] = b

    portable = load(data/'portable.json')

    portable.update(edition='L2 Việt hóa 1.0.4.1 · Living Worlds v0.5.3', server_version='v0.5.3', share_version='1.0.4.1')

    files[data/'portable.json'] = enc(portable)

    for target,b in files.items():

        if target.is_relative_to(data):

            n = target.relative_to(data).as_posix()

            if not n.endswith('.ini') and (n in active['files'] or n.endswith(('.java','.py','.ps1','.js')) or n in ('libs/GameServer.jar','brain/knowledge/player_guide_vi.json')):

                active['files'][n] = sha(b)

    active.update(version='1.0.4.1-vi-portable', server_version='v0.5.3', share_version='1.0.4.1', last_fix='v0.5.3 bot trades, war battles and GM visibility, cumulative Vietnamese and portable services')

    files[activepath] = enc(active)

    files[marker] = enc({k:v for k,v in release.items() if k!='files'})

    if dry:

        print('PASS: kiểm tra patch, thư mục, tệp và gộp cấu hình; '+str(len(files))+' tệp.')

        return files

    print('Đang lưu và dừng server đúng cách…', flush=True)

    subprocess.run(['powershell.exe','-NoProfile','-ExecutionPolicy','Bypass','-File',str(data/'launcher/Stop.ps1'),'-Headless'], check=True)

    for port in (7777,2106,41444,15444,15445,12306):

        with socket.socket() as s:

            s.settimeout(.3)

            assert s.connect_ex(('127.0.0.1',port)) != 0, 'Dịch vụ vẫn đang chạy ở cổng '+str(port)

    backup = root/'Sao-luu-cap-nhat'/('1.0.4.1-'+datetime.now().strftime('%Y%m%d-%H%M%S-%f'))

    before = {}

    for f in list(files)+removals:

        before[f] = f.read_bytes() if f.is_file() else None

        if before[f] is not None:

            b = backup/f.relative_to(root);b.parent.mkdir(parents=True,exist_ok=True);b.write_bytes(before[f])

    # Re-read settings after graceful shutdown; this also preserves any last-minute UI save.

    for f in files:

        if f.suffix == '.ini' and before[f] is not None:

            name=f.relative_to(root).as_posix()

            files[f] = merge_ini(before[f].decode('utf-8-sig'), (P/'payload'/name).read_text(encoding='utf-8-sig'), ini_base.get(name))

    written=[]

    try:

        for f,b in files.items():

            f.parent.mkdir(parents=True,exist_ok=True)

            t=f.with_name(f.name+'.patch103.tmp');t.write_bytes(b);os.replace(t,f);written.append(f)

        for f in removals:f.unlink(missing_ok=True);written.append(f)

        for f,b in files.items(): assert f.read_bytes()==b, str(f)

        for n,h in active['files'].items(): assert sha((data/n).read_bytes())==h,n

    except BaseException:

        for f in reversed(written):

            if before[f] is None:f.unlink(missing_ok=True)

            else:

                t=f.with_name(f.name+'.rollback103.tmp');t.write_bytes(before[f]);os.replace(t,f)

        raise

    report={'release':'1.0.4.1','upstream':'v0.5.3','backup':str(backup),'files':len(files),'save_preserved':True}

    (backup/'result.json').write_bytes(enc(report))

    print('ĐÃ CẬP NHẬT 1.0 → 1.0.4.1 (Living Worlds v0.5.3).', flush=True)

    print('Giữ nguyên tài khoản, nhân vật, bot, thú và cấu hình riêng.')

    print('Sao lưu các tệp cũ: '+str(backup))

    print('Mở CHOI-NGAY.bat để chơi.')

    return report



if __name__=='__main__':

    ap=argparse.ArgumentParser();ap.add_argument('--root',required=True);ap.add_argument('--dry-run',action='store_true');a=ap.parse_args()

    try:apply(Path(a.root),a.dry_run)

    except Exception as e:

        print('CHƯA CẬP NHẬT: '+str(e));sys.exit(1)

