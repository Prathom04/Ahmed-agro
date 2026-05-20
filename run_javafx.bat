@echo off
setlocal
set JDK_HOME=C:\Program Files\Java\jdk-26.0.1
set JAVAFX_HOME=C:\Users\User\Downloads\openjfx-26.0.1_windows-x64_bin-sdk\javafx-sdk-26.0.1
set MODULES=javafx.controls,javafx.swing,javafx.media

if not exist "%JAVAFX_HOME%\lib" (
  echo JavaFX SDK not found at %JAVAFX_HOME%
  echo Update run_javafx.bat with the correct OpenJFX SDK path.
  exit /b 1
)

if exist bin rd /s /q bin
mkdir bin
"%JDK_HOME%\bin\javac.exe" --module-path "%JAVAFX_HOME%\lib" --add-modules %MODULES% -d bin src\Company\*.java
if errorlevel 1 exit /b 1
"%JDK_HOME%\bin\java.exe" --module-path "%JAVAFX_HOME%\lib" --add-modules %MODULES% --enable-native-access=javafx.graphics --enable-native-access=javafx.media -cp bin Company.start
