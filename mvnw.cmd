@ECHO OFF
setlocal
set WRAPPER_JAR=.mvn/wrapper/maven-wrapper.jar
set WRAPPER_PROPERTIES=.mvn/wrapper/maven-wrapper.properties

set JAVA_EXE=java
if not "%JAVA_HOME%"=="" set JAVA_EXE=%JAVA_HOME%\bin\java.exe

"%JAVA_EXE%" -cp "%WRAPPER_JAR%" org.apache.maven.wrapper.MavenWrapperMain %*
