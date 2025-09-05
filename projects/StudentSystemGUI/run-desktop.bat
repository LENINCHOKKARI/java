@echo off
title Student Management System - Desktop GUI

REM Check if compiled
if not exist "StudentGUI.class" (
    echo 🔨 Application not compiled. Compiling now...
    call build.bat
    if %errorlevel% neq 0 (
        echo ❌ Build failed. Cannot run application.
        pause
        exit /b 1
    )
)

echo 🖥️ Starting Desktop GUI version...
echo.

REM Run the desktop GUI
java StudentGUI

echo.
echo 👋 Thanks for using Student Management System!
pause