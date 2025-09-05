@echo off
title Java Development Environment

REM Deactivate Python virtual environment if active
if defined VIRTUAL_ENV (
    echo Deactivating Python virtual environment...
    call deactivate 2>nul
)

REM Set Java-specific environment variables
set JAVA_WORKSPACE=%CD%\workspace
set JAVA_SRC=%JAVA_WORKSPACE%\src
set JAVA_BIN=%JAVA_WORKSPACE%\bin
set JAVA_LIB=%JAVA_WORKSPACE%\lib

REM Add Java tools to PATH (if not already there)
set PATH=%JAVA_HOME%\bin;%PATH%

REM Set classpath for easy compilation and running
set CLASSPATH=%JAVA_BIN%;%JAVA_LIB%\*;.

echo ========================================
echo    Java Development Environment
echo ========================================
echo JAVA_HOME: %JAVA_HOME%
echo Java Version: 
java -version 2>&1 | findstr "version"
echo.
echo Workspace: %JAVA_WORKSPACE%
echo Source:    %JAVA_SRC%
echo Binaries:  %JAVA_BIN%
echo Libraries: %JAVA_LIB%
echo.
echo Quick Commands:
echo   jcompile [file.java] - Compile single file
echo   jrun [ClassName]     - Run compiled class
echo   jbuild               - Build all files in src/
echo   jclean               - Clean compiled files
echo ========================================

REM Create aliases for quick Java development
doskey jcompile=javac -d "%JAVA_BIN%" -cp "%JAVA_LIB%\*" $*
doskey jrun=java -cp "%JAVA_BIN%;%JAVA_LIB%\*" $*
doskey jbuild=call "%JAVA_WORKSPACE%\build.bat"
doskey jclean=call "%JAVA_WORKSPACE%\clean.bat"
doskey jsrc=cd /d "%JAVA_SRC%"
doskey jbin=cd /d "%JAVA_BIN%"
doskey jworkspace=cd /d "%JAVA_WORKSPACE%"

REM Start in Java workspace
cd /d "%JAVA_WORKSPACE%"

cmd /k