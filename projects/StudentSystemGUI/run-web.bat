@echo off
title Student Management System - Web Server

REM Check if compiled
if not exist "StudentWebServer.class" (
    echo 🔨 Application not compiled. Compiling now...
    call build.bat
    if %errorlevel% neq 0 (
        echo ❌ Build failed. Cannot run application.
        pause
        exit /b 1
    )
)

echo 🌐 Starting Web Server version...
echo.
echo 📱 Open your browser and go to: http://localhost:8080
echo 🛑 Press Ctrl+C to stop the server
echo.

REM Run the web server
java StudentWebServer

echo.
echo 👋 Web server stopped. Thanks for using Student Management System!
pause