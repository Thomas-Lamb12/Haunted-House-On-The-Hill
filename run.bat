@echo off
setlocal EnableExtensions DisableDelayedExpansion

set "main_class=hauntedhousehill.HauntedHouseHill"
if /i "%~1"=="--test" set "main_class=hauntedhousehill.GameFlowTest"

set "game_javac=javac.exe"
set "game_java=java.exe"
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\javac.exe" if exist "%JAVA_HOME%\bin\java.exe" (
    set "game_javac=%JAVA_HOME%\bin\javac.exe"
    set "game_java=%JAVA_HOME%\bin\java.exe"
)

"%game_javac%" -version >nul 2>&1
if errorlevel 1 goto missing_jdk
"%game_java%" -version >nul 2>&1
if errorlevel 1 goto missing_jdk

pushd "%~dp0" || exit /b 1
set "build_dir=%TEMP%\haunted-house-%RANDOM%-%RANDOM%"
mkdir "%build_dir%" || goto build_dir_error

(
    for %%F in (*.java) do echo "%%F"
    if /i "%~1"=="--test" echo "tests/GameFlowTest.java"
) > "%build_dir%\sources.txt"
if errorlevel 1 goto cleanup

"%game_javac%" -encoding UTF-8 -d "%build_dir%" @"%build_dir%\sources.txt"
if errorlevel 1 goto cleanup

"%game_java%" -cp "%build_dir%" %main_class%

:cleanup
set "game_exit=%errorlevel%"
rmdir /s /q "%build_dir%"
popd
exit /b %game_exit%

:build_dir_error
popd
exit /b 1

:missing_jdk
echo Install a Java JDK and set JAVA_HOME or add its bin folder to PATH. 1>&2
exit /b 1
