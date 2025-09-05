@echo off
echo 📚 Generating documentation...

mkdir docs 2>nul

echo # Java Learning Documentation > docs\index.md
echo Generated on %date% %time% >> docs\index.md
echo. >> docs\index.md

echo ## Project Statistics >> docs\index.md
for /f %%i in ('dir /s *.java ^| find "File(s)"') do echo - Java files: %%i >> docs\index.md

echo. >> docs\index.md
echo ## File Structure >> docs\index.md
tree /f >> docs\structure.txt

echo ✅ Documentation generated in docs\ folder!