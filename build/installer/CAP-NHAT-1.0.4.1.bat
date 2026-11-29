@echo off
chcp 65001 >nul
cd /d "%~dp0"
echo Đang cập nhật L2 Việt hóa 1.0 lên 1.0.4.1. Không đóng cửa sổ khi đang lưu.
if not exist "%~dp0Du-lieu\runtime\python\python.exe" (
 echo Hãy giải nén patch vào thư mục có CHOI-NGAY.bat và Du-lieu trước.
 pause
 exit /b 1
)
"%~dp0Du-lieu\runtime\python\python.exe" "%~dp0Patch-1.0.4.1\install.py" --root "%~dp0."
if errorlevel 1 (
 echo Cập nhật chưa hoàn tất. Xem thông báo phía trên.
 pause
 exit /b 1
)
pause
