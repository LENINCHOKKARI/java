@echo off 
echo Compiling Java files... 
javac -d bin -cp "lib\*" src\*.java 
if %ERRORLEVEL% EQU 0 ( 
    echo Compilation successful! 
) else ( 
    echo Compilation failed! 
) 
