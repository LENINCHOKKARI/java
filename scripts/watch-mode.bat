@echo off
echo 👀 Starting Watch Mode - Auto-compile on file changes...
echo Press Ctrl+C to stop watching
echo.

:watch_loop
for /r %%f in (*.java) do (
    for /f %%a in ('dir /b /od "%%f" 2^>nul') do set newest=%%a
    if not "!newest!"=="!last_newest!" (
        echo 🔄 Change detected in %%f
        echo 🔨 Compiling...
        javac "%%f" 2>nul
        if !errorlevel! equ 0 (
            echo ✅ Compiled successfully!
        ) else (
            echo ❌ Compilation failed!
        )
        set last_newest=!newest!
        echo.
    )
)
timeout /t 2 /nobreak >nul
goto watch_loop