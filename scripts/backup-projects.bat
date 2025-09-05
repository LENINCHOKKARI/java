@echo off
set backup_name=JavaBackup_%date:~-4,4%%date:~-10,2%%date:~-7,2%_%time:~0,2%%time:~3,2%
set backup_name=%backup_name: =0%

echo 💾 Creating backup: %backup_name%

mkdir "backups\%backup_name%" 2>nul
xcopy /s /e /i "basics" "backups\%backup_name%\basics" >nul
xcopy /s /e /i "oop" "backups\%backup_name%\oop" >nul
xcopy /s /e /i "intermediate" "backups\%backup_name%\intermediate" >nul
xcopy /s /e /i "advanced" "backups\%backup_name%\advanced" >nul
xcopy /s /e /i "projects" "backups\%backup_name%\projects" >nul
xcopy /s /e /i "workspace" "backups\%backup_name%\workspace" >nul

copy "README.md" "backups\%backup_name%\" >nul
copy "*.bat" "backups\%backup_name%\" >nul

echo ✅ Backup created successfully!
echo 📁 Location: backups\%backup_name%