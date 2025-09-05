@echo off
title Java Program Runner
color 0A

cls
echo.
echo  ╔══════════════════════════════════════════════════════════════╗
echo  ║                                                              ║
echo  ║                    🚀 JAVA PROGRAM RUNNER                    ║
echo  ║                                                              ║
echo  ║              Quick compile and run any Java program          ║
echo  ║                                                              ║
echo  ╚══════════════════════════════════════════════════════════════╝
echo.

if "%1"=="" (
    echo Usage: run-java.bat [directory] [main-class]
    echo.
    echo Examples:
    echo   run-java.bat basics HelloWorld
    echo   run-java.bat projects/PersonalFinanceManager FinanceWebServer
    echo   run-java.bat oop Inheritance
    echo.
    echo Available directories:
    echo   📖 basics/                 - Basic Java concepts
    echo   🏗️ oop/                   - Object-oriented programming
    echo   🚀 advanced/               - Advanced Java features
    echo   🏆 projects/               - Complete applications
    echo.
    pause
    exit /b 1
)

set DIR=%1
set CLASS=%2

if "%CLASS%"=="" (
    echo Error: Please specify the main class name
    echo Example: run-java.bat basics HelloWorld
    pause
    exit /b 1
)

echo 🔨 Compiling Java files in %DIR%...
cd "%DIR%"
javac *.java

if %ERRORLEVEL% NEQ 0 (
    echo ❌ Compilation failed!
    pause
    exit /b 1
)

echo ✅ Compilation successful!
echo 🚀 Running %CLASS%...
echo.
echo ═══════════════════════════════════════════════════════════════
echo.

java %CLASS%

echo.
echo ═══════════════════════════════════════════════════════════════
echo.
echo ✅ Program finished!
pause