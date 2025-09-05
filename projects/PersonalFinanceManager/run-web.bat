@echo off
title Personal Finance Manager - Web Server

echo 💰 Personal Finance Manager - Web Version
echo.

REM Check if compiled
if not exist "FinanceWebServer.class" (
    echo 🔨 Compiling web server...
    javac FinanceWebServer.java
    if %errorlevel% neq 0 (
        echo ❌ Compilation failed. Cannot run web server.
        pause
        exit /b 1
    )
)

echo 🌐 Starting Personal Finance Web Server...
echo.
echo 📱 Open your browser and go to: http://localhost:8080
echo 🛑 Press Ctrl+C to stop the server
echo.

REM Run the web server
java FinanceWebServer

echo.
echo 👋 Web server stopped. Thanks for using Personal Finance Manager!
pause