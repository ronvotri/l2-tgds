@echo off
setlocal DisableDelayedExpansion
chcp 65001 >nul
cd /d "%~dp0"
if errorlevel 1 goto folder_error
if not exist "%~dp0Du-lieu\runtime\python\python.exe" goto missing_runtime
if not exist "%~dp0Patch-1.0.4.1\install.py" goto missing_installer
echo Dang cap nhat L2 Viet hoa 1.0 len 1.0.4.1.
echo Khong dong cua so khi dang luu hoac chep tep.
"%~dp0Du-lieu\runtime\python\python.exe" "%~dp0Patch-1.0.4.1\install.py" --root "%~dp0."
set "L2_PATCH_EXIT=%ERRORLEVEL%"
if not "%L2_PATCH_EXIT%"=="0" goto install_failed
pause
exit /b 0

:missing_runtime
echo Hay giai nen patch vao thu muc co CHOI-NGAY.bat va Du-lieu truoc.
pause
exit /b 1

:missing_installer
echo Khong tim thay Patch-1.0.4.1\install.py. Hay giai nen day du ZIP patch.
pause
exit /b 1

:folder_error
echo Khong mo duoc thu muc patch.
pause
exit /b 1

:install_failed
echo Cap nhat chua hoan tat. Xem thong bao phia tren.
pause
exit /b %L2_PATCH_EXIT%
