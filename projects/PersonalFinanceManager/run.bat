@echo off
title Personal Finance Manager

REM Check if compiled
if not exist "PersonalFinanceApp.class" (
    echo 🔨 Application not compiled. Compiling now...
    call build.bat
    if %errorlevel% neq 0 (
        echo ❌ Build failed. Cannot run application.
        pause
        exit /b 1
    )
)

echo 🏦 Starting Personal Finance Manager...
echo.

REM Run the application
java PersonalFinanceApp

echo.
echo 👋 Thanks for using Personal Finance Manager!
pause