@echo off
setlocal

cd /d "%~dp0"

echo [1/4] Releasing port 8081 if occupied...
for /f "tokens=5" %%P in ('netstat -ano ^| findstr :8081 ^| findstr LISTENING') do (
  echo Killing PID %%P
  taskkill /F /PID %%P >nul 2>&1
)

echo [2/4] Verifying Java and Maven wrapper...
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\java.exe" set "PATH=%JAVA_HOME%\bin;%PATH%"

where java >nul 2>&1
if errorlevel 1 (
  echo Java not found in PATH. Install JDK 17+ and reopen terminal.
  exit /b 1
)

if not exist "%~dp0mvnw.cmd" (
  echo mvnw.cmd is missing in project root.
  exit /b 1
)

if not exist "%~dp0.mvn\wrapper\maven-wrapper.properties" (
  echo Maven wrapper configuration is missing at .mvn\wrapper\maven-wrapper.properties
  exit /b 1
)

echo Java version in this session:
java -version

echo [3/4] Building backend...
call mvnw.cmd clean compile -DskipTests
if errorlevel 1 (
  echo Build failed. Exiting.
  exit /b 1
)

echo [4/4] Running Spring Boot on port 8081...
call mvnw.cmd spring-boot:run

