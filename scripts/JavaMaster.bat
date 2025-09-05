@echo off
echo ========================================
echo        Java Learning Master Script
echo ========================================
echo.
echo Choose an option:
echo 1. Compile all Java files
echo 2. Run basics examples
echo 3. Run OOP examples  
echo 4. Run intermediate examples
echo 5. Run advanced examples
echo 6. Run projects
echo 7. Open workspace
echo 8. Generate documentation
echo 9. Health check
echo 0. Exit
echo.
set /p choice="Enter your choice (0-9): "

if "%choice%"=="1" call compile-all.bat
if "%choice%"=="2" call run-examples.bat basics
if "%choice%"=="3" call run-examples.bat oop
if "%choice%"=="4" call run-examples.bat intermediate  
if "%choice%"=="5" call run-examples.bat advanced
if "%choice%"=="6" call run-examples.bat projects
if "%choice%"=="7" cd workspace && start .
if "%choice%"=="8" call generate-docs.bat
if "%choice%"=="9" call health-check.bat
if "%choice%"=="0" exit

pause