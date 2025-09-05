@echo off
echo 🔨 Building Student Management System (GUI + Web)...
echo.

REM Clean previous builds
if exist "*.class" del *.class

REM Compile all Java files
echo Compiling Java files...
javac *.java

if %errorlevel% equ 0 (
    echo ✅ Compilation successful!
    echo.
    echo 🚀 Ready to run! Choose one:
    echo    java StudentSystemLauncher  (Choose GUI or Web)
    echo    java StudentGUI             (Desktop version only)
    echo    java StudentWebServer       (Web version only)
    echo.
    echo Or use the run scripts:
    echo    run-launcher.bat
    echo    run-desktop.bat  
    echo    run-web.bat
) else (
    echo ❌ Compilation failed!
    echo Check the error messages above.
)

echo.
pause