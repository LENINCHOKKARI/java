@echo off
if "%1"=="" (
    echo Usage: create-project.bat ProjectName
    exit /b 1
)

set PROJECT_NAME=%1
set PROJECT_DIR=src\%PROJECT_NAME%

echo Creating Java project: %PROJECT_NAME%

REM Create project directory
if not exist "%PROJECT_DIR%" mkdir "%PROJECT_DIR%"

REM Create main class
echo public class %PROJECT_NAME% { > "%PROJECT_DIR%\%PROJECT_NAME%.java"
echo     public static void main(String[] args) { >> "%PROJECT_DIR%\%PROJECT_NAME%.java"
echo         System.out.println("Hello from %PROJECT_NAME%!"); >> "%PROJECT_DIR%\%PROJECT_NAME%.java"
echo         // Add your code here >> "%PROJECT_DIR%\%PROJECT_NAME%.java"
echo     } >> "%PROJECT_DIR%\%PROJECT_NAME%.java"
echo } >> "%PROJECT_DIR%\%PROJECT_NAME%.java"

REM Create README
echo # %PROJECT_NAME% > "%PROJECT_DIR%\README.md"
echo. >> "%PROJECT_DIR%\README.md"
echo ## Description >> "%PROJECT_DIR%\README.md"
echo Add your project description here. >> "%PROJECT_DIR%\README.md"
echo. >> "%PROJECT_DIR%\README.md"
echo ## How to Run >> "%PROJECT_DIR%\README.md"
echo ```cmd >> "%PROJECT_DIR%\README.md"
echo javac -d ..\..\bin %PROJECT_NAME%.java >> "%PROJECT_DIR%\README.md"
echo java -cp ..\..\bin %PROJECT_NAME%.%PROJECT_NAME% >> "%PROJECT_DIR%\README.md"
echo ``` >> "%PROJECT_DIR%\README.md"

echo Project %PROJECT_NAME% created successfully!
echo Location: %PROJECT_DIR%\
echo Main file: %PROJECT_DIR%\%PROJECT_NAME%.java