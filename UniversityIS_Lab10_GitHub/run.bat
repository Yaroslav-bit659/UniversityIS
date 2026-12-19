@echo off
setlocal
cd /d "%~dp0"
chcp 866 >nul
java -Dapp.encoding=IBM866 -jar UniversityIS.jar
pause
