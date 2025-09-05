@echo off
echo 🏥 Java Development Environment Health Check
echo.

echo ✅ Checking Java installation...
java -version 2>&1 | findstr "version" >nul
if %errorlevel% equ 0 (
    echo    ✓ Java Runtime found
    java -version 2>&1 | findstr "version"
) else (
    echo    ✗ Java Runtime not found
)

javac -version 2>&1 >nul
if %errorlevel% equ 0 (
    echo    ✓ Java Compiler found
    javac -version
) else (
    echo    ✗ Java Compiler not found
)

echo.
echo ✅ Checking environment variables...
if defined JAVA_HOME (
    echo    ✓ JAVA_HOME: %JAVA_HOME%
) else (
    echo    ⚠️  JAVA_HOME not set
)

echo.
echo ✅ Checking project structure...
if exist "basics" (echo    ✓ basics folder exists) else (echo    ✗ basics folder missing)
if exist "oop" (echo    ✓ oop folder exists) else (echo    ✗ oop folder missing)
if exist "intermediate" (echo    ✓ intermediate folder exists) else (echo    ✗ intermediate folder missing)
if exist "advanced" (echo    ✓ advanced folder exists) else (echo    ✗ advanced folder missing)
if exist "projects" (echo    ✓ projects folder exists) else (echo    ✗ projects folder missing)
if exist "workspace" (echo    ✓ workspace folder exists) else (echo    ✗ workspace folder missing)

echo.
echo ✅ Checking key files...
for %%f in (JavaMaster.bat run-examples.bat compile-all.bat) do (
    if exist "%%f" (echo    ✓ %%f exists) else (echo    ✗ %%f missing)
)

echo.
echo 🎉 Health check complete!