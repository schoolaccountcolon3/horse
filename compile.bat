@echo off
setlocal
cd /d "%~dp0"

:: Default javac path if no argument is passed and javac isn't found in PATH
set "DEFAULT_JAVAC=C:\Users\lawrenceg9247\AppData\Local\Programs\Eclipse Adoptium\jdk-8.0.514.1-hotspot\bin\javac.exe"

if not "%~1"=="" (
    set "JAVAC_PATH=%~1"
) else if exist "%DEFAULT_JAVAC%" (
    set "JAVAC_PATH=%DEFAULT_JAVAC%"
) else (
    set "JAVAC_PATH=javac"
)

:: Resolve JAVAC_PATH (either as an explicit file path or via PATH lookup)
if not exist "%JAVAC_PATH%" (
    for /f "delims=" %%F in ('where "%JAVAC_PATH%" 2^>nul') do (
        set "JAVAC_PATH=%%~fF"
        goto :found_javac
    )
    >&2 echo Error: Could not find javac at "%JAVAC_PATH%".
    >&2 echo Install a JDK, add javac to PATH, or pass the javac path as an argument.
    exit /b 1
)
:found_javac

:: Use java.exe from the same folder as javac.exe (or fall back to PATH)
for %%F in ("%JAVAC_PATH%") do set "JDK_BIN=%%~dpF"
if exist "%JDK_BIN%java.exe" (
    set "JAVA_PATH=%JDK_BIN%java.exe"
) else (
    set "JAVA_PATH=java"
)

:: Verify src\ exists and gather all .java files recursively into a temp argfile
if not exist "src\" (
    >&2 echo Error: Could not find "src" directory.
    exit /b 1
)

set "SOURCES_FILE=%TEMP%\horse_sources_%RANDOM%.txt"
if exist "%SOURCES_FILE%" del "%SOURCES_FILE%"

for /r "src" %%F in (*.java) do (
    set "FILE=%%~fF"
    setlocal enabledelayedexpansion
    set "FILE=!FILE:\=\\!"
    >> "%SOURCES_FILE%" echo "!FILE!"
    endlocal
)

if not exist "%SOURCES_FILE%" (
    >&2 echo Error: No .java files found in "src".
    exit /b 1
)

if not exist "compiled" mkdir "compiled"

echo Compiling...
"%JAVAC_PATH%" -encoding UTF-8 -d compiled @"%SOURCES_FILE%"
set "COMPILE_ERR=%errorlevel%"
del "%SOURCES_FILE%" >nul 2>&1

if not "%COMPILE_ERR%"=="0" (
    >&2 echo Compilation failed.
    exit /b 1
)

echo Running Main...
echo.
"%JAVA_PATH%" -cp compiled horse.Main