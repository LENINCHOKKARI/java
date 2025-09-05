@echo off
echo 🔨 Compiling all Java files...
echo.

echo ✅ Compiling basics...
javac basics/*.java 2>nul
if %errorlevel% equ 0 (echo    ✓ Basics compiled successfully) else (echo    ✗ Basics compilation failed)

echo ✅ Compiling OOP...
javac oop/*.java 2>nul
if %errorlevel% equ 0 (echo    ✓ OOP compiled successfully) else (echo    ✗ OOP compilation failed)

echo ✅ Compiling intermediate...
javac intermediate/*.java 2>nul
if %errorlevel% equ 0 (echo    ✓ Intermediate compiled successfully) else (echo    ✗ Intermediate compilation failed)

echo ✅ Compiling advanced...
javac advanced/*.java 2>nul
if %errorlevel% equ 0 (echo    ✓ Advanced compiled successfully) else (echo    ✗ Advanced compilation failed)

echo ✅ Compiling projects...
javac projects/*.java 2>nul
if %errorlevel% equ 0 (echo    ✓ Projects compiled successfully) else (echo    ✗ Projects compilation failed)

echo.
echo 🎉 Compilation complete!