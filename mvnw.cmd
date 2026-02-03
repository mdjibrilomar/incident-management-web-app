@ECHO OFF
SETLOCAL
set WRAPPER_DIR=%~dp0.mvn\wrapper
set PROPERTIES_FILE=%WRAPPER_DIR%\maven-wrapper.properties
IF NOT EXIST "%PROPERTIES_FILE%" (
  ECHO Cannot find %PROPERTIES_FILE%
  EXIT /B 1
)
set MAVEN_WRAPPER_JAR=%WRAPPER_DIR%\maven-wrapper.jar
IF NOT EXIST "%MAVEN_WRAPPER_JAR%" (
  FOR /F "tokens=2 delims==" %%A IN ('findstr /R /C:"wrapperUrl=" "%PROPERTIES_FILE%"') DO (
    set WRAPPER_URL=%%A
  )
  ECHO Downloading Maven Wrapper jar from %WRAPPER_URL%
  IF NOT EXIST "%WRAPPER_DIR%" mkdir "%WRAPPER_DIR%"
  powershell -Command "Invoke-WebRequest -UseBasicParsing -Uri '%WRAPPER_URL%' -OutFile '%MAVEN_WRAPPER_JAR%'"
)
set JAVA_EXEC=java
"%JAVA_EXEC%" -cp "%MAVEN_WRAPPER_JAR%" org.apache.maven.wrapper.MavenWrapperMain %*
