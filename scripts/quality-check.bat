@echo off
echo ✅ Running code quality check...
echo.

set issues=0

echo 🔍 Checking for common issues...

echo Checking for missing main methods...
for %%f in (basics\*.java oop\*.java intermediate\*.java advanced\*.java projects\*.java) do (
    findstr /c:"public static void main" "%%f" >nul
    if errorlevel 1 (
        echo ⚠️  No main method in %%f
        set /a issues+=1
    )
)

echo Checking for proper class names...
for %%f in (*.java) do (
    set filename=%%~nf
    findstr /c:"public class !filename!" "%%f" >nul
    if errorlevel 1 (
        echo ⚠️  Class name mismatch in %%f
        set /a issues+=1
    )
)

echo.
if %issues% equ 0 (
    echo 🎉 No issues found! Code quality is good.
) else (
    echo ⚠️  Found %issues% potential issues.
)

echo ✅ Quality check complete!