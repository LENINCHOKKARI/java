@echo off
echo 🔗 Creating desktop shortcuts for easy access...

set desktop=%USERPROFILE%\Desktop
set current_dir=%CD%

echo Creating Java Quick Start shortcut...
echo Set oWS = WScript.CreateObject("WScript.Shell") > "%temp%\shortcut.vbs"
echo sLinkFile = "%desktop%\Java Quick Start.lnk" >> "%temp%\shortcut.vbs"
echo Set oLink = oWS.CreateShortcut(sLinkFile) >> "%temp%\shortcut.vbs"
echo oLink.TargetPath = "%current_dir%\QuickStart.bat" >> "%temp%\shortcut.vbs"
echo oLink.WorkingDirectory = "%current_dir%" >> "%temp%\shortcut.vbs"
echo oLink.Description = "Java Learning Quick Start" >> "%temp%\shortcut.vbs"
echo oLink.Save >> "%temp%\shortcut.vbs"
cscript "%temp%\shortcut.vbs" >nul

echo Creating Java Master Control shortcut...
echo Set oWS = WScript.CreateObject("WScript.Shell") > "%temp%\shortcut2.vbs"
echo sLinkFile = "%desktop%\Java Master Control.lnk" >> "%temp%\shortcut2.vbs"
echo Set oLink = oWS.CreateShortcut(sLinkFile) >> "%temp%\shortcut2.vbs"
echo oLink.TargetPath = "%current_dir%\JavaMaster.bat" >> "%temp%\shortcut2.vbs"
echo oLink.WorkingDirectory = "%current_dir%" >> "%temp%\shortcut2.vbs"
echo oLink.Description = "Java Master Control Panel" >> "%temp%\shortcut2.vbs"
echo oLink.Save >> "%temp%\shortcut2.vbs"
cscript "%temp%\shortcut2.vbs" >nul

del "%temp%\shortcut.vbs" "%temp%\shortcut2.vbs" 2>nul

echo ✅ Desktop shortcuts created!
echo    - Java Quick Start
echo    - Java Master Control