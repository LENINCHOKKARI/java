@echo off
echo 🧪 Testing all Java examples...
echo.

echo === TESTING BASICS ===
echo Testing HelloWorld...
java -cp basics HelloWorld > test_results.txt 2>&1
if %errorlevel% equ 0 (echo ✓ HelloWorld works) else (echo ✗ HelloWorld failed)

echo Testing Variables...
java -cp basics Variables > test_results.txt 2>&1
if %errorlevel% equ 0 (echo ✓ Variables works) else (echo ✗ Variables failed)

echo === TESTING OOP ===
echo Testing Inheritance...
java -cp oop Inheritance > test_results.txt 2>&1
if %errorlevel% equ 0 (echo ✓ Inheritance works) else (echo ✗ Inheritance failed)

echo Testing Constructors...
java -cp oop Constructors > test_results.txt 2>&1
if %errorlevel% equ 0 (echo ✓ Constructors works) else (echo ✗ Constructors failed)

echo === TESTING INTERMEDIATE ===
echo Testing Collections...
java -cp intermediate Collections > test_results.txt 2>&1
if %errorlevel% equ 0 (echo ✓ Collections works) else (echo ✗ Collections failed)

echo === TESTING ADVANCED ===
echo Testing StreamAPI...
java -cp advanced StreamAPI > test_results.txt 2>&1
if %errorlevel% equ 0 (echo ✓ StreamAPI works) else (echo ✗ StreamAPI failed)

echo Testing Generics...
java -cp advanced Generics > test_results.txt 2>&1
if %errorlevel% equ 0 (echo ✓ Generics works) else (echo ✗ Generics failed)

del test_results.txt 2>nul
echo.
echo 🎉 All tests completed!