"""Windows PowerShell5.1 parse/hidden GM controls/settings from the actual ZIP. No real game writes."""
from pathlib import Path
import os,subprocess,tempfile,zipfile,json
import build_update as b

HARNESS=r'''
param([string]$Root)
$ErrorActionPreference='Stop'
Add-Type -AssemblyName System.Windows.Forms
Add-Type -TypeDefinition 'using System.Collections.Generic; public static class GMTestMessages { public static List<string> Seen=new List<string>(); public static void Show(string text,string title){Seen.Add(text);} }'
$script:Opened=@()
function Start-Process {param([string]$FilePath) $script:Opened+= $FilePath}
. (Join-Path $Root 'launcher\GM-test.ps1')
if($form.Text -notmatch 'Việt hóa'){throw 'GM title encoding failed'}
$buttons=@($form.Controls | Where-Object {$_ -is [Windows.Forms.Button]})
if($buttons.Count -ne 4){throw 'Expected four GM buttons'}
$events=[Windows.Forms.Control].GetProperty('Events',[Reflection.BindingFlags]'NonPublic,Instance')
$click=[Windows.Forms.Control].GetField('EventClick',[Reflection.BindingFlags]'NonPublic,Static')
if(!$click){throw 'Cannot inspect Framework WinForms click handlers'}
function Invoke-Click($button){$list=$events.GetValue($button,$null);$handler=$list[$click.GetValue($null)];if(!$handler){throw 'Missing click handler'};[void]$handler.DynamicInvoke($button,[EventArgs]::Empty)}
$ini=Join-Path $Root 'game\config\General.ini'
$before=[IO.File]::ReadAllBytes($ini)
Invoke-Click ($buttons | Where-Object Text -eq 'Bật GM cho server này')
if(!(Read-GMSetting $Root).Enabled){throw 'Enable button failed'}
$backups=@(Get-ChildItem (Join-Path $Root 'config-backups') -Filter General.ini -Recurse)
if($backups.Count -ne 1 -or [Convert]::ToBase64String([IO.File]::ReadAllBytes($backups[0].FullName)) -ne [Convert]::ToBase64String($before)){throw 'Backup mismatch'}
$unchanged=[IO.File]::ReadAllBytes($ini);Invoke-Click ($buttons | Where-Object Text -eq 'Bật GM cho server này')
if([Convert]::ToBase64String([IO.File]::ReadAllBytes($ini)) -ne [Convert]::ToBase64String($unchanged)){throw 'No-op modified INI'}
Invoke-Click ($buttons | Where-Object Text -eq 'Tắt quyền GM chung')
if((Read-GMSetting $Root).Enabled){throw 'Disable button failed'}
if([IO.File]::ReadAllText($ini) -notmatch 'MyCustomOption = keep'){throw 'Custom setting lost'}
Invoke-Click ($buttons | Where-Object Text -eq 'Hướng dẫn / Tạo tài khoản')
Invoke-Click ($buttons | Where-Object Text -like 'Tra ID*')
if($script:Opened.Count -ne 2 -or $script:Opened[1] -ne (Join-Path $Root 'tools\DANH-MUC-VAT-PHAM.html')){throw 'Catalog/help targets incorrect'}
if([GMTestMessages]::Seen.Count -ne 3 -or [GMTestMessages]::Seen[0] -notmatch 'Đã lưu'){throw 'GM message/handler failure'}
$form.Dispose()
@{passed=$true;runtime=$PSVersionTable.PSVersion.ToString();hidden_form=$true;enable_disable=$true;backup=$true;no_op=$true;custom_setting=$true;help_and_catalog=$true;dialogs_and_external_opens_mocked=$true} | ConvertTo-Json -Compress
'''

def validate(out):
    out=Path(out).resolve();version=b.load(b.DATA/'sources.lock.json')['share_version'];artifact=out/f'L2-VietHoa-Patch-1.0-len-{version}.zip'
    cases=[]
    with tempfile.TemporaryDirectory(prefix='L2 PowerShell51 GM ') as temp:
        root=Path(temp);scripts=root/'scripts';scripts.mkdir()
        with zipfile.ZipFile(artifact) as archive:
            names=[n for n in archive.namelist() if n.endswith('.ps1')]
            for index,name in enumerate(names):
                raw=archive.read(name);raw.decode('utf-8-sig')
                assert not any(c>127 for c in raw) or raw.startswith(b'\xef\xbb\xbf'),'Non-ASCII PS1 missing UTF8 BOM: '+name
                file=scripts/f'{index}.ps1';file.write_bytes(raw)
                # ParseFile intentionally uses Windows PowerShell's real byte-decoding rules.
                env=dict(os.environ,L2_PS_PARSE_PATH=str(file))
                code='$t=$null;$e=$null;[void][System.Management.Automation.Language.Parser]::ParseFile($env:L2_PS_PARSE_PATH,[ref]$t,[ref]$e);if($e.Count){$e | ForEach-Object {$_.Message};exit 1}'
                parsed=subprocess.run(['powershell.exe','-NoProfile','-NonInteractive','-Command',code],env=env,capture_output=True,text=True)
                assert parsed.returncode==0,(name,parsed.stdout,parsed.stderr);cases.append(name)
            fixture=root/'Máy thử & nhóm (1)!';(fixture/'launcher').mkdir(parents=True);(fixture/'game/config').mkdir(parents=True)
            prefix=f'Patch-{version}/payload/Du-lieu/launcher/'
            raw=archive.read(prefix+'GM.ps1').decode('utf-8-sig')
            # Only modal dialogs are substituted; real form, handlers, settings and backups run unchanged.
            (fixture/'launcher/GM-test.ps1').write_text(raw.replace('[Windows.Forms.MessageBox]::Show(','[GMTestMessages]::Show('),encoding='utf-8-sig')
            (fixture/'launcher/GMSettings.ps1').write_bytes(archive.read(prefix+'GMSettings.ps1'))
            (fixture/'launcher/UiWindow.ps1').write_text('function Show-L2UniqueWindow($Window,[string]$Root,[string]$Kind) {}',encoding='ascii')
            (fixture/'game/config/General.ini').write_bytes(b'\xef\xbb\xbf# preserved\r\nEverybodyHasAdminRights = False\r\nMyCustomOption = keep\r\n')
        runner=root/'test.ps1';runner.write_text(HARNESS,encoding='utf-8-sig')
        result=subprocess.run(['powershell.exe','-NoProfile','-NonInteractive','-ExecutionPolicy','Bypass','-STA','-File',str(runner),'-Root',str(fixture)],capture_output=True,text=True,encoding='utf-8',errors='replace')
        assert result.returncode==0,(result.stdout,result.stderr)
        gm=json.loads(result.stdout.strip().lstrip('\ufeff'));assert gm['passed']
    report={'passed':True,'actual_zip_ps1_parsed':len(cases),'scripts':cases,'gm':gm,'production_save_or_settings_touched':False}
    b.js(out/'powershell-ui-report.json',report);print('PASS Windows PowerShell5.1: ZIP PS1 syntax/UTF8, hidden GM form, real button handlers/settings/backup, help/catalog targets')
    return report
