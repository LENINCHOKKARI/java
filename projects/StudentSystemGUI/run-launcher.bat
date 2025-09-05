@echo off
title Student Management System - Launcher

REM Check if compiled
if not exist "StudentSystemLauncher.class" (
    echo 🔨 Application not compiled. Compiling now...
    call build.bat
    if %errorlevel% neq 0 (
        echo ❌ Build failed. Cannot run application.
        pause
        exit /b 1
    )
)

echo 🎓 Starting Student Management System Launcher...
echo Choose between Desktop GUI or Web Browser version
echo.

REM Run the launcher
java StudentSystemLauncher

echo.
echo 👋 Thanks for using Student Management System!
pause