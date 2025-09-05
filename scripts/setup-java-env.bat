@echo off
echo Setting up Java Development Environment...

REM Create Java workspace structure
if not exist "workspace" mkdir workspace
if not exist "workspace\src" mkdir workspace\src
if not exist "workspace\bin" mkdir workspace\bin
if not exist "workspace\lib" mkdir workspace\lib
if not exist "workspace\docs" mkdir workspace\docs

REM Create build script
echo @echo off > workspace\build.bat
echo echo Compiling Java files... >> workspace\build.bat
echo javac -d bin -cp "lib\*" src\*.java >> workspace\build.bat
echo if %%ERRORLEVEL%% EQU 0 ( >> workspace\build.bat
echo     echo Compilation successful! >> workspace\build.bat
echo ) else ( >> workspace\build.bat
echo     echo Compilation failed! >> workspace\build.bat
echo ) >> workspace\build.bat

REM Create run script
echo @echo off > workspace\run.bat
echo if "%%1"=="" ( >> workspace\run.bat
echo     echo Usage: run.bat ClassName >> workspace\run.bat
echo     exit /b 1 >> workspace\run.bat
echo ) >> workspace\run.bat
echo java -cp "bin;lib\*" %%1 >> workspace\run.bat

REM Create clean script
echo @echo off > workspace\clean.bat
echo echo Cleaning compiled files... >> workspace\clean.bat
echo del /q bin\*.class 2^>nul >> workspace\clean.bat
echo echo Clean complete! >> workspace\clean.bat

echo Java environment setup complete!
echo.
echo Workspace structure:
echo   workspace\
echo   ├── src\     (Java source files)
echo   ├── bin\     (Compiled .class files)
echo   ├── lib\     (External JAR libraries)
echo   ├── docs\    (Documentation)
echo   ├── build.bat (Compile all Java files)
echo   ├── run.bat   (Run Java programs)
echo   └── clean.bat (Clean compiled files)
echo.
echo To use:
echo   1. Put .java files in workspace\src\
echo   2. Run workspace\build.bat to compile
echo   3. Run workspace\run.bat ClassName to execute