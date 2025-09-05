@echo off
echo === Java Learning Examples Runner ===
echo.

:menu
echo Choose a category to run:
echo 1. Basics
echo 2. OOP (Object-Oriented Programming)
echo 3. Intermediate
echo 4. Advanced
echo 5. Projects
echo 6. Exit
echo.
set /p choice="Enter your choice (1-6): "

if "%choice%"=="1" goto basics
if "%choice%"=="2" goto oop
if "%choice%"=="3" goto intermediate
if "%choice%"=="4" goto advanced
if "%choice%"=="5" goto projects
if "%choice%"=="6" goto exit
goto menu

:basics
echo.
echo === BASICS ===
echo 1. HelloWorld
echo 2. Variables
echo 3. InputOutput
echo 4. Loops
echo 5. Methods
echo 6. Back to main menu
set /p basic_choice="Choose: "

if "%basic_choice%"=="1" (
    javac basics/HelloWorld.java && java -cp basics HelloWorld
) else if "%basic_choice%"=="2" (
    javac basics/Variables.java && java -cp basics Variables
) else if "%basic_choice%"=="3" (
    javac basics/InputOutput.java && java -cp basics InputOutput
) else if "%basic_choice%"=="4" (
    javac basics/loops.java && java -cp basics loops
) else if "%basic_choice%"=="5" (
    javac basics/Methods.java && java -cp basics Methods
) else if "%basic_choice%"=="6" (
    goto menu
)
pause
goto menu

:oop
echo.
echo === OOP ===
echo 1. Constructors
echo 2. Inheritance
echo 3. Abstraction
echo 4. Polymorphism (Poly)
echo 5. Back to main menu
set /p oop_choice="Choose: "

if "%oop_choice%"=="1" (
    javac oop/Constructors.java && java -cp oop Constructors
) else if "%oop_choice%"=="2" (
    javac oop/Inheritance.java && java -cp oop Inheritance
) else if "%oop_choice%"=="3" (
    javac oop/Abstraction.java && java -cp oop Abstraction
) else if "%oop_choice%"=="4" (
    javac oop/Poly.java && java -cp oop Poly
) else if "%oop_choice%"=="5" (
    goto menu
)
pause
goto menu

:intermediate
echo.
echo === INTERMEDIATE ===
echo 1. Exception Handling
echo 2. File Handling
echo 3. Collections
echo 4. Back to main menu
set /p inter_choice="Choose: "

if "%inter_choice%"=="1" (
    javac intermediate/ExceptionHandling.java && java -cp intermediate ExceptionHandling
) else if "%inter_choice%"=="2" (
    javac intermediate/FileHandling.java && java -cp intermediate FileHandling
) else if "%inter_choice%"=="3" (
    javac intermediate/Collections.java && java -cp intermediate Collections
) else if "%inter_choice%"=="4" (
    goto menu
)
pause
goto menu

:advanced
echo.
echo === ADVANCED ===
echo 1. Stream API
echo 2. Generics
echo 3. Lambda Expressions
echo 4. Back to main menu
set /p adv_choice="Choose: "

if "%adv_choice%"=="1" (
    javac advanced/StreamAPI.java && java -cp advanced StreamAPI
) else if "%adv_choice%"=="2" (
    javac advanced/Generics.java && java -cp advanced Generics
) else if "%adv_choice%"=="3" (
    javac advanced/LambdaExpressions.java && java -cp advanced LambdaExpressions
) else if "%adv_choice%"=="4" (
    goto menu
)
pause
goto menu

:projects
echo.
echo === PROJECTS ===
echo 1. Student Management System
echo 2. Back to main menu
set /p proj_choice="Choose: "

if "%proj_choice%"=="1" (
    javac projects/StudentManagementSystem.java && java -cp projects StudentManagementSystem
) else if "%proj_choice%"=="2" (
    goto menu
)
pause
goto menu

:exit
echo Thanks for using Java Learning Examples!
pause