@echo off
cd /d "%~dp0"
if not exist out mkdir out
javac -encoding UTF-8 -d out src\kargo\*.java
if errorlevel 1 exit /b 1
jar cfe KargoTakip.jar kargo.Main -C out .
echo Derleme tamamlandi.
pause
