$ErrorActionPreference='Stop'
$script:Root=Split-Path -Parent $PSScriptRoot
. (Join-Path $PSScriptRoot 'UiWindow.ps1')
$script:Registry=Join-Path $PSScriptRoot '.portable-processes.json'
$script:Records=@()
$script:Form=$null
$script:Label=$null
$script:Bar=$null
$script:LogDir=Join-Path $script:Root 'logs'
New-Item -ItemType Directory -Path $script:LogDir -Force | Out-Null
function Show-ProgressWindow([string]$title) {
 if($Headless){return}
 Add-Type -AssemblyName System.Windows.Forms
 Add-Type -AssemblyName System.Drawing
 $script:Form=New-Object Windows.Forms.Form
 $script:Form.Text=$title
 $script:Form.Size=New-Object Drawing.Size(540,205)
 $script:Form.StartPosition='CenterScreen'
 $script:Form.FormBorderStyle='FixedDialog'
 $script:Form.MaximizeBox=$false
 $script:Form.ControlBox=$false
 $script:Form.BackColor=[Drawing.Color]::FromArgb(23,23,26)
 $script:Form.ForeColor=[Drawing.Color]::FromArgb(238,225,200)
 $script:Form.Font=New-Object Drawing.Font('Segoe UI',10)
 $heading=New-Object Windows.Forms.Label
 $heading.Text='LINEAGE II · LIVING WORLDS VIỆT HÓA'
 $heading.Location=New-Object Drawing.Point(20,18)
 $heading.Size=New-Object Drawing.Size(490,27)
 $heading.ForeColor=[Drawing.Color]::FromArgb(224,185,107)
 $script:Form.Controls.Add($heading)
 $script:Label=New-Object Windows.Forms.Label
 $script:Label.Location=New-Object Drawing.Point(20,56)
 $script:Label.Size=New-Object Drawing.Size(490,55)
 $script:Form.Controls.Add($script:Label)
 $script:Bar=New-Object Windows.Forms.ProgressBar
 $script:Bar.Location=New-Object Drawing.Point(22,123)
 $script:Bar.Size=New-Object Drawing.Size(480,15)
 $script:Form.Controls.Add($script:Bar)
 Enable-L2VisibleWindow $script:Form
 $script:Form.Show()
 [Windows.Forms.Application]::DoEvents()
}
function Progress([string]$message,[int]$value=0) {
 Write-Host $message
 $message | Add-Content -LiteralPath (Join-Path $script:LogDir 'launcher.log') -Encoding UTF8
 if($script:Form){$script:Label.Text=$message;$script:Bar.Value=[Math]::Max(0,[Math]::Min(100,$value));[Windows.Forms.Application]::DoEvents()}
}
function Pulse {if($script:Form){[Windows.Forms.Application]::DoEvents()};Start-Sleep -Milliseconds 350}
function Get-LocalJson([string]$url,[int]$seconds=120) {
 $until=(Get-Date).AddSeconds($seconds)
 do {
  $web=New-Object Net.WebClient;$web.Proxy=$null
  try {
   $task=$web.DownloadStringTaskAsync([Uri]$url)
   while(-not $task.IsCompleted){if((Get-Date)-gt $until){$web.CancelAsync();throw 'Dịch vụ chưa trả lời trong thời gian chờ.'};Pulse}
   return ($task.GetAwaiter().GetResult() | ConvertFrom-Json)
  }catch{if((Get-Date)-gt $until){throw};Pulse}finally{$web.Dispose()}
 }while((Get-Date)-lt $until)
 throw 'Dịch vụ chưa sẵn sàng.'
}
function Port-Open([int]$port) {
 $s=New-Object Net.Sockets.TcpClient
 try{$r=$s.BeginConnect('127.0.0.1',$port,$null,$null);if(-not $r.AsyncWaitHandle.WaitOne(150)){return $false};$s.EndConnect($r);return $true}catch{return $false}finally{$s.Dispose()}
}
function Read-Records {
 $script:Records=@()
 function Add-CleanRecord($node){
  if($null -eq $node){return}
  if($node -is [Array]){foreach($child in $node){Add-CleanRecord $child};return}
  if($node.PSObject.Properties['Role'] -and $node.PSObject.Properties['Id']){
   $script:Records += [pscustomobject]@{Role=[string]$node.Role;Id=[int]$node.Id;StartTicks=[string]$node.StartTicks;Port=[int]$node.Port};return
  }
  if($node.PSObject.Properties['value']){Add-CleanRecord $node.value;return}
  if($node -is [pscustomobject]){foreach($field in $node.PSObject.Properties){if($field.Name -ne 'Count'){Add-CleanRecord $field.Value}}}
 }
 if(Test-Path -LiteralPath $script:Registry){Add-CleanRecord (Get-Content -LiteralPath $script:Registry -Raw -Encoding UTF8 | ConvertFrom-Json)}
}
function Save-Records {
 $map=@{}
 foreach($r in $script:Records){$map[$r.Role]=[pscustomobject]@{Role=[string]$r.Role;Id=[int]$r.Id;StartTicks=[string]$r.StartTicks;Port=[int]$r.Port}}
 ConvertTo-Json -InputObject $map -Depth 5 | Set-Content -LiteralPath $script:Registry -Encoding UTF8
}
function Owned-Process($record) {
 $p=Get-Process -Id $record.Id -ErrorAction SilentlyContinue
 if(-not $p){return $null}
 try{if("$($p.StartTime.ToUniversalTime().Ticks)" -ne "$($record.StartTicks)"){return $null}}catch{return $null}
 try{if(-not $p.Path -or -not $p.Path.StartsWith($script:Root.TrimEnd('\')+'\',[StringComparison]::OrdinalIgnoreCase)){return $null}}catch{return $null}
 return $p
}
function Running-Role([string]$role) {
 foreach($r in $script:Records){if($r.Role -eq $role){$p=Owned-Process $r;if($p){return $p}}}
 return $null
}
function Register-Process([string]$role,$process,[int]$port) {
 $process.Refresh()
 $script:Records=@($script:Records | Where-Object {$_.Role -ne $role})
 $script:Records += [pscustomobject]@{Role=$role;Id=$process.Id;StartTicks="$($process.StartTime.ToUniversalTime().Ticks)";Port=$port}
 Save-Records
}
function Start-ServiceProcess([string]$role,[string]$exe,[string]$arguments,[string]$cwd,[int]$port) {
 $existing=Running-Role $role
 if($existing){return $existing}
 if(Port-Open $port){throw "Cổng $port đang được chương trình khác dùng. Đóng bản L2/server khác rồi bấm chơi lại; bản này không dùng nhầm dữ liệu của chương trình khác."}
 $p=Start-Process -FilePath $exe -ArgumentList $arguments -WorkingDirectory $cwd -WindowStyle Hidden -PassThru -RedirectStandardOutput (Join-Path $script:LogDir ($role+'.log')) -RedirectStandardError (Join-Path $script:LogDir ($role+'-error.log'))
 Register-Process $role $p $port
 return $p
}
function Wait-Service([int]$port,$process,[int]$seconds=180) {
 $until=(Get-Date).AddSeconds($seconds)
 while(-not (Port-Open $port)){
  $process.Refresh();if($process.HasExited){throw "Dịch vụ đã dừng (mã $($process.ExitCode)). Xem thư mục Du-lieu\logs."}
  if((Get-Date)-gt $until){throw "Khởi động quá thời gian chờ ở cổng $port. Xem Du-lieu\logs rồi bấm chơi lại."}
  Pulse
 }
}
function Run-Tool([string]$exe,[string]$arguments,[string]$cwd,[string]$inputFile='',[int]$timeout=180) {
 $info=New-Object Diagnostics.ProcessStartInfo
 $info.FileName=$exe;$info.Arguments=$arguments;$info.WorkingDirectory=$cwd
 $info.UseShellExecute=$false;$info.CreateNoWindow=$true
 $info.RedirectStandardOutput=$true;$info.RedirectStandardError=$true
 $info.RedirectStandardInput=($inputFile -ne '')
 $p=New-Object Diagnostics.Process;$p.StartInfo=$info
 [void]$p.Start();$stdout=$p.StandardOutput.ReadToEndAsync();$stderr=$p.StandardError.ReadToEndAsync()
 $inputError=$null
 if($inputFile){$f=[IO.File]::OpenRead($inputFile);try{$f.CopyTo($p.StandardInput.BaseStream)}catch{$inputError=$_}finally{$f.Dispose();$p.StandardInput.Close()}}
 $until=(Get-Date).AddSeconds($timeout)
 while(-not $p.HasExited){if((Get-Date)-gt $until){throw 'Tiện ích chưa hoàn tất. Không chạy thêm một bản khác; xem log.'};Pulse}
 $p.WaitForExit();$out=$stdout.Result;$err=$stderr.Result
 ($out+$err) | Add-Content -LiteralPath (Join-Path $script:LogDir 'setup.log') -Encoding UTF8
 if($p.ExitCode -ne 0){throw "Tiện ích thất bại, mã $($p.ExitCode): $($err.Substring(0,[Math]::Min(500,$err.Length)))"}
 if($inputError){throw $inputError}
 return $out
}
function Show-Failure($problem) {
 $problem.ToString() | Add-Content -LiteralPath (Join-Path $script:LogDir 'launcher-error.log') -Encoding UTF8
 if($script:Form){$script:Form.Close()}
 if(-not $Headless){Add-Type -AssemblyName System.Windows.Forms;[void][Windows.Forms.MessageBox]::Show("$problem`n`nNhật ký: $script:LogDir",'Chưa mở được game',[Windows.Forms.MessageBoxButtons]::OK,[Windows.Forms.MessageBoxIcon]::Error)}
}
