@echo off
REM ###################################################################
REM Balz Game Build Script - Build Both Versions (Windows)
REM Author: CJ Remillard (cjRem44x on Github)
REM
REM Description: Compiles both the new and archived versions
REM ###################################################################

echo =========================================
echo   Balz Game - Building All Versions
echo =========================================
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

REM Compile new version
echo.
echo [BUILD] Compiling NEW version (Complete Breakout Game)...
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
    echo [ERROR] New version compilation failed!
    exit /b 1
)
echo [BUILD] ✓ New version compiled successfully!

REM Compile archived version
echo.
echo [BUILD] Compiling ARCHIVED version (v0.x Original)...
javac -d "%BIN%" ^
    archived\app\v0\*.java ^
    archived\*.java

if %ERRORLEVEL% neq 0 (
    echo [ERROR] Archived version compilation failed!
    exit /b 1
)
echo [BUILD] ✓ Archived version compiled successfully!

REM Return to project root
cd "%PROJ%"

echo.
echo =========================================
echo   BUILD COMPLETE!
echo =========================================
echo.
echo Both versions are ready to play:
echo.
echo NEW VERSION (Complete Breakout):
echo   cd bin
echo   java main.java.Main
echo.
echo ARCHIVED VERSION (v0.x Original):
echo   cd bin
echo   java archived.Main
echo.
pause
