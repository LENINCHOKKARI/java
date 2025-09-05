@echo off 
if "%1"=="" ( 
    echo Usage: run.bat ClassName 
    exit /b 1 
) 
java -cp "bin;lib\*" %1 
