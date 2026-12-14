@echo off
setlocal
cd /d "%~dp0"

:: Specify the path to javac.exe here (or pass it as an argument when running the script)
set "JAVAC_PATH=C:\Users\lawrenceg9247\AppData\Local\Programs\Eclipse Adoptium\jdk-8.0.514.1-hotspot\bin\javac.exe"
if not "%~1"=="" set "JAVAC_PATH=%~1"

:: Verify javac.exe exists (either at the given path or in system PATH)
if not exist "%JAVAC_PATH%" (
    where "%JAVAC_PATH%" >nul 2>&1
    if errorlevel 1 (
        echo Error: Could not find javac at "%JAVAC_PATH%"
        echo Update JAVAC_PATH in compile.bat or pass the path as an argument.
        exit /b 1
    )
)

:: Use java.exe from the same folder as javac.exe (or fall back to PATH)
for %%F in ("%JAVAC_PATH%") do set "JDK_BIN=%%~dpF"
if exist "%JDK_BIN%java.exe" (
    set "JAVA_PATH=%JDK_BIN%java.exe"
) else (
    set "JAVA_PATH=java"
)

:: Create the "compiled" folder if it doesn't exist
if not exist "compiled" mkdir "compiled"

:: Compile all .java files into the "compiled" folder
echo Compiling...
"%JAVAC_PATH%" -d compiled *.java
if errorlevel 1 (
    echo Compilation failed.
    exit /b 1
)

:: Run Main
echo Running Main...
echo.
"%JAVA_PATH%" -cp compiled Main