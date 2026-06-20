@echo off
set JAVA_HOME=E:\Program Files\Java\jdk1.8.0_241
set CATALINA_HOME=E:\java\Tomcat\Tomcat 8.5
cd /d E:\java\Tomcat\Tomcat 8.5\bin
call catalina.bat start
echo Tomcat is starting...
timeout /t 5
netstat -ano | findstr :8080
pause
