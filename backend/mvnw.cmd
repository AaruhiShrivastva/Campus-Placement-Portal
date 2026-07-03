@REM ============================================================
@REM Maven Wrapper startup batch script for Java 21+ (Java 25 compatible)
@REM ============================================================
@ECHO OFF
SETLOCAL

SET MAVEN_PROJECTBASEDIR=%~dp0.

@REM Resolve JAVA_HOME
IF NOT "%JAVA_HOME%"=="" (
    SET JAVA_CMD=%JAVA_HOME%\bin\java.exe
) ELSE (
    SET JAVA_CMD=java.exe
)

@REM Location of the wrapper JAR
SET WRAPPER_JAR=%~dp0.mvn\wrapper\maven-wrapper.jar

@REM Launch the Maven wrapper
@REM --enable-native-access=ALL-UNNAMED silences the Java 25 native access warning
"%JAVA_CMD%" --enable-native-access=ALL-UNNAMED -Dmaven.multiModuleProjectDirectory="%MAVEN_PROJECTBASEDIR%" -classpath "%WRAPPER_JAR%" org.apache.maven.wrapper.MavenWrapperMain %*

EXIT /B %ERRORLEVEL%
