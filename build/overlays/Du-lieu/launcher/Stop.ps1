param([switch]$Headless)
. (Join-Path $PSScriptRoot 'Shared.ps1')
try {
 Show-ProgressWindow 'Đang lưu và đóng thế giới'
 Read-Records
 $game=Running-Role 'game'
 if($game){
  Progress 'Đang lưu nhân vật, bot và thế giới. Vui lòng chờ…' 20
  [IO.File]::WriteAllText((Join-Path $script:Root 'game\shutdown.request'),'shutdown')
  $until=(Get-Date).AddSeconds(180)
  while(-not $game.HasExited){$game.Refresh();if((Get-Date)-gt $until){throw 'Máy chủ vẫn đang lưu. Đã giữ nguyên các dịch vụ; không ép tắt. Hãy chờ thêm rồi bấm DỪNG VÀ LƯU.'};Pulse}
 }
 Progress 'Tiến trình đã lưu. Đang đóng AI và dịch vụ phụ…' 70
 foreach($role in @('login','brain','config')){$p=Running-Role $role;if($p){Stop-Process -Id $p.Id -ErrorAction SilentlyContinue}}
 $db=Running-Role 'database'
 if($db){[void](Run-Tool (Join-Path $script:Root 'mariadb\bin\mysqladmin.exe') '--protocol=tcp --host=127.0.0.1 --port=41444 --user=root shutdown' (Join-Path $script:Root 'mariadb\bin'));$db.WaitForExit(30000) | Out-Null}
 $ollama=Running-Role 'ollama'
 if($ollama){
  $children=@(Get-CimInstance Win32_Process -Filter "ParentProcessId=$($ollama.Id)" -ErrorAction SilentlyContinue)
  foreach($child in $children){if($child.ExecutablePath -and $child.ExecutablePath.StartsWith($script:Root,[StringComparison]::OrdinalIgnoreCase)){Stop-Process -Id $child.ProcessId -ErrorAction SilentlyContinue}}
  Stop-Process -Id $ollama.Id -ErrorAction SilentlyContinue
 }
 $script:Records=@();Save-Records
 Progress 'Đã lưu xong. Có thể đóng máy hoặc chép cả thư mục game.' 100
}catch{Show-Failure $_.Exception.Message;if($Headless){throw};exit 1}finally{if($script:Form){$script:Form.Close()}}
