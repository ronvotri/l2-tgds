param([switch]$Headless,[switch]$NoClient,[switch]$VerifyOnly)
. (Join-Path $PSScriptRoot 'Shared.ps1')
$mutex=New-Object Threading.Mutex($false,'Local\L2VietHoaPortable045')
$locked=$false
try {
 try{$locked=$mutex.WaitOne(0)}catch [Threading.AbandonedMutexException]{$locked=$true}
 if(-not $locked){exit 0}
 Show-ProgressWindow 'Đang mở Lineage II Việt hóa'
 Progress 'Đang kiểm tra bộ game và Việt hóa…' 5
 $manifest=Get-Content -LiteralPath (Join-Path $script:Root 'Viethoa\active-patch.json') -Raw -Encoding UTF8 | ConvertFrom-Json
 foreach($entry in $manifest.files.PSObject.Properties){
  $target=Join-Path $script:Root $entry.Name
  if(-not (Test-Path -LiteralPath $target) -or (Get-FileHash -LiteralPath $target -Algorithm SHA256).Hash -ne $entry.Value){throw "Tệp bị thiếu hoặc đã bị cập nhật ghi đè: $($entry.Name). Giải nén lại vào thư mục mới; giữ thư mục cũ nếu đã có tiến trình."}
 }
 $python=Join-Path $script:Root 'runtime\python\python.exe'
 [void](Run-Tool $python '-c "import flask,openai,dotenv; print(''AI libraries ready'')"' $script:Root)
 if($VerifyOnly){Progress 'Kiểm tra thành công: Python, AI và Việt hóa đã có sẵn.' 100;exit 0}
 Read-Records
 foreach($port in @(2106,7777,29444,41444,15444,11444)){
  if(Port-Open $port){$ours=$false;foreach($r in $script:Records){if($r.Port -eq $port -and (Owned-Process $r)){$ours=$true}};if($port -eq 29444 -and (Running-Role 'game')){$ours=$true};if($port -eq 29444 -and (Running-Role 'login')){$ours=$true};if(-not $ours){throw "Cổng $port đang được bản game hoặc chương trình khác sử dụng. Đóng bản kia trước rồi mở bản này."}}
 }
 $mysqlBin=Join-Path $script:Root 'mariadb\bin';$dataDir=Join-Path $script:Root 'mariadb\data'
 Progress 'Đang chuẩn bị thế giới riêng trên máy này…' 18
 if(-not (Test-Path -LiteralPath (Join-Path $dataDir 'mysql'))){
  if((Get-ChildItem -LiteralPath $dataDir -Force -ErrorAction SilentlyContinue | Measure-Object).Count -gt 0){throw 'Thư mục database đang có dữ liệu khởi tạo dở. Xem logs\setup.log; không xóa dữ liệu nếu đã chơi.'}
  $init=Join-Path $mysqlBin 'mysql_install_db.exe';if(-not (Test-Path -LiteralPath $init)){$init=Join-Path $mysqlBin 'mariadb-install-db.exe'}
  [void](Run-Tool $init "--datadir=`"$dataDir`"" $mysqlBin)
 }
 $db=Start-ServiceProcess 'database' (Join-Path $mysqlBin 'mysqld.exe') "--no-defaults --basedir=`"$(Join-Path $script:Root 'mariadb')`" --datadir=`"$dataDir`" --port=41444 --bind-address=127.0.0.1 --skip-name-resolve --console" $mysqlBin 41444
 Wait-Service 41444 $db 90
 $ready=Join-Path $dataDir '.world-ready.json'
 if(-not (Test-Path -LiteralPath $ready)){
  $pending=Join-Path $dataDir '.world-init.pending'
  $mysql=Join-Path $mysqlBin 'mysql.exe'
  $args='--protocol=tcp --host=127.0.0.1 --port=41444 --user=root --default-character-set=utf8mb4 --batch --skip-column-names'
  $count=Run-Tool $mysql ($args+' --execute="SELECT COUNT(*) FROM information_schema.tables WHERE table_schema=''l2jmobiusinterlude'';"') $mysqlBin
  if([int]$count.Trim() -gt 0 -and -not (Test-Path -LiteralPath $pending)){throw 'Database đã có bảng nhưng thiếu dấu hoàn tất. Đã dừng để giữ tiến trình; không tự reset hoặc ghi đè.'}
  if([int]$count.Trim() -gt 0 -and (Test-Path -LiteralPath $pending)){
   # Only recover this bundle's unfinished first import, before any account or character exists.
   foreach($table in @('accounts','characters')){
    $exists=Run-Tool $mysql ($args+" --execute=`"SELECT COUNT(*) FROM information_schema.tables WHERE table_schema='l2jmobiusinterlude' AND table_name='$table';`"") $mysqlBin
    if([int]$exists.Trim() -gt 0){$rows=Run-Tool $mysql ($args+" --execute=`"SELECT COUNT(*) FROM l2jmobiusinterlude.$table;`"") $mysqlBin;if([int]$rows.Trim() -gt 0){throw 'Đã có tài khoản hoặc nhân vật. Dừng khôi phục cài dở để bảo vệ dữ liệu; cần kiểm tra thủ công.'}}
   }
   [void](Run-Tool $mysql ($args+' --execute="DROP DATABASE l2jmobiusinterlude;"') $mysqlBin)
  }
  Set-Content -LiteralPath $pending -Value 'first-run schema initialization' -Encoding ASCII
  Progress 'Lần đầu: đang tạo tài khoản trống, nhiệm vụ và dữ liệu thế giới mới…' 28
  [void](Run-Tool $mysql $args $mysqlBin (Join-Path $script:Root 'db_installer\bootstrap.sql'))
  '{"version":"v0.5.3","created":"'+(Get-Date -Format s)+'"}' | Set-Content -LiteralPath $ready -Encoding UTF8
  Remove-Item -LiteralPath $pending
 }
 Progress 'Đang mở AI cục bộ đã cài sẵn…' 40
 $env:OLLAMA_MODELS=Join-Path $script:Root 'runtime\ollama\models'
 $env:OLLAMA_HOST='127.0.0.1:11444';$env:OLLAMA_NUM_PARALLEL='1';$env:OLLAMA_MAX_LOADED_MODELS='1';$env:OLLAMA_CONTEXT_LENGTH='4096';$env:OLLAMA_NO_CLOUD='1'
 $ollama=Start-ServiceProcess 'ollama' (Join-Path $script:Root 'runtime\ollama\ollama.exe') 'serve' (Join-Path $script:Root 'runtime\ollama') 11444
 Wait-Service 11444 $ollama 90
 $tags=Get-LocalJson 'http://127.0.0.1:11444/api/tags' 120
 if(@($tags.models | ForEach-Object {$_.name}) -notcontains 'gemma3:12b'){throw 'Thiếu model AI gemma3:12b trong bộ đã giải nén. Không cần cài Ollama bên ngoài; hãy giải nén đủ bộ.'}
 $env:PROVIDER='ollama';$env:MODEL='gemma3:12b';$env:OLLAMA_MODEL='gemma3:12b'
 $brain=Start-ServiceProcess 'brain' $python '-u fpc_brain.py' (Join-Path $script:Root 'brain') 15444
 Progress 'Đang nạp AI và khởi động máy chủ. Lần đầu có thể mất vài phút…' 55
 $java=Join-Path $script:Root 'jre\bin\java.exe'
 $loginArgs=[IO.File]::ReadAllText((Join-Path $script:Root 'login\java.cfg')).Trim()+' -jar ..\libs\LoginServer.jar'
 $gameArgs=[IO.File]::ReadAllText((Join-Path $script:Root 'game\java.cfg')).Trim()+' -jar ..\libs\GameServer.jar'
 $login=Start-ServiceProcess 'login' $java $loginArgs (Join-Path $script:Root 'login') 2106
 $game=Start-ServiceProcess 'game' $java $gameArgs (Join-Path $script:Root 'game') 7777
 Wait-Service 2106 $login 240
 Wait-Service 7777 $game 300
 Progress 'Server đã sẵn sàng. Đang chờ AI nạp xong…' 85
 Wait-Service 15444 $brain 360
 $status=Get-LocalJson 'http://127.0.0.1:15444/news/status' 30
 Progress 'Đã sẵn sàng! Tài khoản mới được tạo ngay khi đăng nhập.' 100
 if($NoClient){exit 0}
 Start-Process powershell.exe -WindowStyle Hidden -ArgumentList ('-NoProfile -ExecutionPolicy Bypass -STA -File "'+(Join-Path $PSScriptRoot 'Config.ps1')+'"') | Out-Null
 $client=Join-Path $script:Root 'interlude\system\L2.exe'
 $clientProcess=Start-Process -FilePath $client -WorkingDirectory (Split-Path -Parent $client) -PassThru
 # L2.exe may hand off to another process. Never infer game exit from this launcher PID.
 if($script:Form){$script:Form.Close();$script:Form=$null}
 Start-Process powershell.exe -WindowStyle Hidden -ArgumentList ('-NoProfile -ExecutionPolicy Bypass -STA -File "'+(Join-Path $PSScriptRoot 'Panel.ps1')+'"') | Out-Null
 Progress 'Game đã mở. Server tiếp tục chạy; dùng Lưu và tắt khi chơi xong.' 100
} catch {
 Show-Failure $_.Exception.Message
 if($Headless){throw}
 exit 1
} finally {
 if($script:Form){$script:Form.Close()}
 if($locked){$mutex.ReleaseMutex()};$mutex.Dispose()
}
