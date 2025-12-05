@echo off
REM ###################################################################
REM Run Archived Version Script (Windows)
REM Author: CJ Remillard (cjRem44x on Github)
REM ###################################################################

echo =========================================
echo   Balz v0.x (Archived Original)
echo =========================================
echo.

cd ..
set PROJ=%CD%
set BIN=%PROJ%\bin

cd "%BIN%"
java archived.Main
pause
