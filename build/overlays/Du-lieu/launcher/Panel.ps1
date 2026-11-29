param([switch]$Config)
. (Join-Path $PSScriptRoot 'Shared.ps1')
function Open-Config {
 Start-L2UiScript $script:Root 'Config'
}
if($Config){Open-Config;exit 0}
Add-Type -AssemblyName System.Windows.Forms
Add-Type -AssemblyName System.Drawing
$form=New-Object Windows.Forms.Form
$form.Text='Lineage II Việt hóa — Trạng thái server'
$form.Size=New-Object Drawing.Size(590,430)
$form.StartPosition='CenterScreen';$form.FormBorderStyle='FixedDialog';$form.MaximizeBox=$false
$form.BackColor=[Drawing.Color]::FromArgb(23,23,26);$form.ForeColor=[Drawing.Color]::FromArgb(238,225,200)
$form.Font=New-Object Drawing.Font('Segoe UI',10)
$title=New-Object Windows.Forms.Label;$title.Text='LIVING WORLDS · SERVER RIÊNG TRÊN MÁY'
$title.Location=New-Object Drawing.Point(20,15);$title.Size=New-Object Drawing.Size(540,28)
$title.ForeColor=[Drawing.Color]::FromArgb(224,185,107);$form.Controls.Add($title)
$status=New-Object Windows.Forms.Label;$status.Location=New-Object Drawing.Point(22,53);$status.Size=New-Object Drawing.Size(535,135);$form.Controls.Add($status)
$note=New-Object Windows.Forms.Label;$note.Text="Các dịch vụ chạy nền. Đóng bảng này không tắt server.`nChơi xong, bấm Lưu và tắt hoặc DUNG-VA-LUU.bat."
$note.Location=New-Object Drawing.Point(22,194);$note.Size=New-Object Drawing.Size(535,50);$form.Controls.Add($note)
function Button([string]$text,[int]$x,[scriptblock]$action,[int]$y=258){
 $b=New-Object Windows.Forms.Button;$b.Text=$text;$b.Location=New-Object Drawing.Point($x,$y);$b.Size=New-Object Drawing.Size(164,38)
 $b.FlatStyle='Flat';$b.ForeColor=[Drawing.Color]::FromArgb(238,225,200);$b.Add_Click($action);$form.Controls.Add($b)
}
Button 'Mở game' 22 {
 if(-not (Port-Open 7777) -or -not (Port-Open 2106)){[void][Windows.Forms.MessageBox]::Show('Server chưa chạy. Mở CHOI-NGAY.bat trước.');return}
 Open-Config
 try{Start-Process -FilePath (Join-Path $script:Root 'interlude\system\L2.exe') -WorkingDirectory (Join-Path $script:Root 'interlude\system') | Out-Null}catch{[void][Windows.Forms.MessageBox]::Show($_.Exception.Message)}
}
Button 'Chỉnh cấu hình' 202 {Open-Config}
Button 'Lưu và tắt' 382 {
 Start-L2UiScript $script:Root 'Stop'
}
Button 'Quyền GM / Tạo đồ' 202 {
 Start-L2UiScript $script:Root 'GM'
} 306
$refresh={
 $lines=@()
 foreach($entry in @(@('Database',41444),@('Login server',2106),@('Game server',7777),@('AI hội thoại',15444),@('Ollama / model',11444),@('Bảng cấu hình',15445))){
  $state=if(Port-Open $entry[1]){'ĐANG CHẠY'}else{'ĐÃ TẮT / ĐANG KHỞI ĐỘNG'}
  $lines+=($entry[0]+': '+$state)
 }
 $status.Text=$lines -join "`n"
}
$timer=New-Object Windows.Forms.Timer;$timer.Interval=3000;$timer.Add_Tick($refresh)
$form.Add_Shown({& $refresh;$timer.Start()})
$form.Add_FormClosed({$timer.Stop();$timer.Dispose()})
Show-L2UniqueWindow $form $script:Root 'Panel'
