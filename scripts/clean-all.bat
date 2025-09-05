@echo off
echo 🧹 Cleaning all compiled files...

del /q basics\*.class 2>nul
del /q oop\*.class 2>nul
del /q intermediate\*.class 2>nul
del /q advanced\*.class 2>nul
del /q projects\*.class 2>nul
del /q workspace\bin\*.class 2>nul

echo ✅ All .class files removed!
echo 🎉 Workspace is clean!