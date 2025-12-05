@echo off
REM ###################################################################
REM Balz Game Build Script (Windows)
REM Author: CJ Remillard (cjRem44x on Github)
REM
REM Description: Compiles and runs the Balz game project on Windows
REM ###################################################################

echo =========================================
echo   Balz Game Build System (NEW Version)
echo =========================================
echo.
echo NOTE: To build both versions, use build-all.bat
echo.

REM Project directories
cd ..
set PROJ=%CD%
set BIN=%PROJ%\bin
set SRC=%PROJ%\src
set JAVA_SRC=%SRC%\main\java

REM Clean build directory
echo [BUILD] Cleaning build directory...
if exist "%BIN%" rmdir /s /q "%BIN%"
mkdir "%BIN%"

REM Compile java app
echo [BUILD] Compiling game source files...
cd "%JAVA_SRC%"

javac -d "%BIN%" ^
    game\config\*.java ^
    game\entities\*.java ^
    game\input\*.java ^
    game\renderer\*.java ^
    game\engine\*.java ^
    game\*.java ^
    *.java

if %ERRORLEVEL% neq 0 (
    echo [ERROR] Compilation failed!
    exit /b 1
)

echo [BUILD] Compilation successful!

REM Compile tests (optional)
if exist "%SRC%\test\java" (
    echo [BUILD] Compiling test files...
    cd "%SRC%\test\java"
    javac -d "%BIN%" *.java

    if %ERRORLEVEL% neq 0 (
        echo [WARNING] Test compilation failed, continuing...
    )
)

REM Run application
echo.
echo =========================================
echo   Starting Game
echo =========================================
echo.

cd "%BIN%"
java main.java.Main

REM Return to project root
cd "%PROJ%"

echo.
echo [BUILD] Build script completed
pause
