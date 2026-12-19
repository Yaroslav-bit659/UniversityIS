@echo off
setlocal
cd /d "%~dp0"
chcp 866 >nul
title UniversityIS - Java build
echo UniversityIS - Lab 10
echo.
set "JDK="
if exist "%JAVA_HOME%\bin\javac.exe" set "JDK=%JAVA_HOME%\bin"
if not defined JDK for %%J in (javac.exe) do if not "%%~$PATH:J"=="" for %%K in ("%%~$PATH:J") do set "JDK=%%~dpK."
if not defined JDK for %%D in ("%ProgramFiles%\Java\jdk*" "%ProgramFiles%\Eclipse Adoptium\jdk*" "%ProgramFiles%\Microsoft\jdk*" "%USERPROFILE%\.jdks\*") do for /d %%K in (%%D) do if exist "%%~K\bin\javac.exe" set "JDK=%%~K\bin"
if not defined JDK goto missing
set "PATH=%JDK%;%PATH%"
javac -version
if errorlevel 1 goto failed
if not exist out mkdir out
if not exist checks mkdir checks
echo.
echo [1/3] javac -encoding UTF-8 -d out src\*.java
javac -encoding UTF-8 -d out src\*.java
if errorlevel 1 goto failed
dir /b out\*.class
echo.
echo [2/3] javac -encoding UTF-8 -cp out -d checks tests\Check.java
javac -encoding UTF-8 -cp out -d checks tests\Check.java
if errorlevel 1 goto failed
echo.
echo [3/3] java -ea -cp "out;checks" Check
java -Dfile.encoding=IBM866 -ea -cp "out;checks" Check
if errorlevel 1 goto failed
echo.
echo BUILD SUCCESSFUL - compilation and tests passed.
pause
exit /b 0
:missing
echo JDK not found. Install a JDK or set JAVA_HOME to your JDK folder.
:failed
echo BUILD FAILED
pause
exit /b 1
