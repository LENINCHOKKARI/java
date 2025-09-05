@echo off
title Java Quick Start
color 0B

cls
echo.
echo  ╔══════════════════════════════════════════════════════════════╗
echo  ║                        JAVA QUICK START                      ║
echo  ║                     Everything in One Place                  ║
echo  ╚══════════════════════════════════════════════════════════════╝
echo.
echo  🚀 INSTANT ACTIONS (No menus, just results!)
echo.
echo  1. ⚡ Compile Everything Now
echo  2. 🎯 Run Student Management System  
echo  3. 🧪 Test All Examples
echo  4. 📚 Learn Basics (Interactive)
echo  5. 🏗️  Learn OOP (Interactive)
echo  6. 🚀 Learn Advanced (Interactive)
echo  7. 💾 Backup Everything
echo  8. 🧹 Clean Everything
echo  9. 📊 Full System Check
echo  10. 🎛️  Master Control Panel
echo.
set /p choice="What do you want to do? (1-10): "

if "%choice%"=="1" (
    echo 🔨 Compiling everything...
    call compile-all.bat
    echo ✅ Done! Press any key to continue...
    pause >nul
)

if "%choice%"=="2" (
    echo 🎯 Starting Student Management System...
    javac projects/StudentManagementSystem.java
    java -cp projects StudentManagementSystem
)

if "%choice%"=="3" (
    echo 🧪 Testing all examples...
    call test-all.bat
    echo ✅ Done! Press any key to continue...
    pause >nul
)

if "%choice%"=="4" (
    echo 📚 Starting Basics Learning...
    call run-examples.bat
)

if "%choice%"=="5" (
    echo 🏗️ Starting OOP Learning...
    call run-examples.bat
)

if "%choice%"=="6" (
    echo 🚀 Starting Advanced Learning...
    call run-examples.bat
)

if "%choice%"=="7" (
    echo 💾 Creating backup...
    call backup-projects.bat
    echo ✅ Done! Press any key to continue...
    pause >nul
)

if "%choice%"=="8" (
    echo 🧹 Cleaning everything...
    call clean-all.bat
    echo ✅ Done! Press any key to continue...
    pause >nul
)

if "%choice%"=="9" (
    echo 📊 Running full system check...
    call health-check.bat
    echo ✅ Done! Press any key to continue...
    pause >nul
)

if "%choice%"=="10" (
    call JavaMaster.bat
)

echo.
echo Want to do something else? 
set /p again="Run QuickStart again? (y/n): "
if /i "%again%"=="y" goto :eof && call QuickStart.bat