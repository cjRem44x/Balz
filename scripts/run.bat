@echo off
REM ###################################################################
REM Balz Game Build Script (Windows)
REM Author: CJ Remillard (cjRem44x on Github)
REM
REM Description: Runs the Balz game project on Windows
REM ###################################################################

REM Project directories
cd ..
set PROJ=%CD%
set BIN=%PROJ%\bin
set SRC=%PROJ%\src
set JAVA_SRC=%SRC%\main\java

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

pause
