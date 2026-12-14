@echo off
rem ============================================================
rem  Start adsb-fx (Kotlin).
rem    run.bat              build (if needed) and run
rem    run.bat --rebuild    force a clean rebuild first
rem
rem  The Gradle wrapper does the work: it downloads Gradle and, if
rem  needed, the JDK 21 the build asks for, so only a JDK to start
rem  Gradle itself has to be installed.
rem ============================================================
setlocal

rem Work from this script's directory.
cd /d "%~dp0"

rem Gradle needs a JDK to start: JAVA_HOME if set, else java on PATH.
if defined JAVA_HOME (
    set "JAVA=%JAVA_HOME%\bin\java.exe"
) else (
    set "JAVA=java"
)
"%JAVA%" -version >nul 2>nul
if errorlevel 1 (
    echo Error: Java not found. Install a JDK 17+ ^(https://adoptium.net^) and try again.
    exit /b 1
)

set "TASKS=run"
if /I "%~1"=="--rebuild" set "TASKS=clean run"

echo Starting adsb-fx... ^(the very first run downloads Gradle and can take a few minutes^)
call gradlew.bat --quiet --console=plain %TASKS%
set "RESULT=%ERRORLEVEL%"

endlocal & exit /b %RESULT%
