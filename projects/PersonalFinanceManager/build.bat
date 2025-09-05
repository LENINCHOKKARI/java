@echo off
echo 🔨 Building Personal Finance Manager...
echo.

REM Clean previous builds
if exist "*.class" del *.class

REM Compile all Java files
echo Compiling Java files...
javac *.java

if %errorlevel% equ 0 (
    echo ✅ Compilation successful!
    echo.
    echo 🚀 Ready to run! Use: java PersonalFinanceApp
    echo    Or use: run.bat
) else (
    echo ❌ Compilation failed!
    echo Check the error messages above.
)

echo.
pause