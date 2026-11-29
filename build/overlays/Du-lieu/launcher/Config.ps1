param([switch]$NoBrowser)
$Headless=$true
. (Join-Path $PSScriptRoot 'Shared.ps1')
$mutex=New-Object Threading.Mutex($false,'Local\L2PortableConfig15445')
$locked=$false
try{
 try{$locked=$mutex.WaitOne(30000)}catch [Threading.AbandonedMutexException]{$locked=$true}
 if(-not $locked){throw 'Bảng cấu hình đang mở. Vui lòng thử lại.'}
 Read-Records
 $python=Join-Path $script:Root 'runtime\python\python.exe'
 $server=Start-ServiceProcess 'config' $python '-u launcher/config_server.py' $script:Root 15445
 Wait-Service 15445 $server 30
 $meta=Get-Content -LiteralPath (Join-Path $PSScriptRoot '.config-endpoint.json') -Raw -Encoding UTF8 | ConvertFrom-Json
 if(-not [string]::Equals($meta.root,$script:Root,[StringComparison]::OrdinalIgnoreCase)){throw 'Bảng cấu hình thuộc thư mục khác; không mở nhầm cấu hình.'}
 $url='http://127.0.0.1:15445/#token='+$meta.token
 if(-not $NoBrowser){
  $edge=Join-Path ${env:ProgramFiles(x86)} 'Microsoft\Edge\Application\msedge.exe'
  if(Test-Path -LiteralPath $edge){Start-Process -FilePath $edge -ArgumentList ('"'+$url+'"') | Out-Null}else{Start-Process $url | Out-Null}
 }
 Write-Host 'Bảng cấu hình đã nhận đúng bản demo, không cần chọn thư mục.'
}catch{
 $_.Exception.Message | Add-Content -LiteralPath (Join-Path $script:LogDir 'config-error.log') -Encoding UTF8
 if(-not $NoBrowser){Add-Type -AssemblyName System.Windows.Forms;[void][Windows.Forms.MessageBox]::Show($_.Exception.Message,'Chưa mở được cấu hình')}
 throw
}finally{if($locked){$mutex.ReleaseMutex()};$mutex.Dispose()}
