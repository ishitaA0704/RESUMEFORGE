@echo off
setlocal EnableExtensions

set "PROJECT_DIR=%~dp0"
set "JAVAFX_VERSION=21.0.2"
set "MAVEN_REPO=%USERPROFILE%\.m2\repository"
set "FX_BASE=%MAVEN_REPO%\org\openjfx\javafx-base\%JAVAFX_VERSION%\javafx-base-%JAVAFX_VERSION%.jar"
set "FX_BASE_WIN=%MAVEN_REPO%\org\openjfx\javafx-base\%JAVAFX_VERSION%\javafx-base-%JAVAFX_VERSION%-win.jar"
set "FX_GRAPHICS=%MAVEN_REPO%\org\openjfx\javafx-graphics\%JAVAFX_VERSION%\javafx-graphics-%JAVAFX_VERSION%.jar"
set "FX_GRAPHICS_WIN=%MAVEN_REPO%\org\openjfx\javafx-graphics\%JAVAFX_VERSION%\javafx-graphics-%JAVAFX_VERSION%-win.jar"
set "FX_CONTROLS=%MAVEN_REPO%\org\openjfx\javafx-controls\%JAVAFX_VERSION%\javafx-controls-%JAVAFX_VERSION%.jar"
set "FX_CONTROLS_WIN=%MAVEN_REPO%\org\openjfx\javafx-controls\%JAVAFX_VERSION%\javafx-controls-%JAVAFX_VERSION%-win.jar"
set "FX_SWING=%MAVEN_REPO%\org\openjfx\javafx-swing\%JAVAFX_VERSION%\javafx-swing-%JAVAFX_VERSION%.jar"
set "FX_SWING_WIN=%MAVEN_REPO%\org\openjfx\javafx-swing\%JAVAFX_VERSION%\javafx-swing-%JAVAFX_VERSION%-win.jar"
set "MODULE_PATH=%FX_BASE%;%FX_BASE_WIN%;%FX_GRAPHICS%;%FX_GRAPHICS_WIN%;%FX_CONTROLS%;%FX_CONTROLS_WIN%;%FX_SWING%;%FX_SWING_WIN%"

set "JAVAW=javaw.exe"
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\javaw.exe" set "JAVAW=%JAVA_HOME%\bin\javaw.exe"

if not exist "%PROJECT_DIR%target\resumeforge-1.0-SNAPSHOT.jar" goto missing
if not exist "%FX_BASE%" goto missing
if not exist "%FX_BASE_WIN%" goto missing
if not exist "%FX_GRAPHICS%" goto missing
if not exist "%FX_GRAPHICS_WIN%" goto missing
if not exist "%FX_CONTROLS%" goto missing
if not exist "%FX_CONTROLS_WIN%" goto missing
if not exist "%FX_SWING%" goto missing
if not exist "%FX_SWING_WIN%" goto missing

start "ResumeForge" /D "%PROJECT_DIR%" "%JAVAW%" --module-path "%MODULE_PATH%" --add-modules javafx.controls,javafx.swing -classpath "%PROJECT_DIR%target\resumeforge-1.0-SNAPSHOT.jar" resumeforge.App
exit /b 0

:missing
echo ResumeForge needs compiled classes and JavaFX dependencies.
echo Build it once with: mvn process-classes
pause
exit /b 1
