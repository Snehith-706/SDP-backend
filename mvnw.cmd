@echo off
setlocal EnableExtensions EnableDelayedExpansion

set "MAVEN_PROJECTBASEDIR=%~dp0"
if not exist "%MAVEN_PROJECTBASEDIR%.mvn\wrapper\maven-wrapper.properties" (
  echo Cannot find .mvn\wrapper\maven-wrapper.properties in %MAVEN_PROJECTBASEDIR%
  exit /b 1
)

set "DISTRIBUTION_URL="
for /f "usebackq tokens=1,* delims==" %%A in ("%MAVEN_PROJECTBASEDIR%.mvn\wrapper\maven-wrapper.properties") do (
  if /I "%%A"=="distributionUrl" set "DISTRIBUTION_URL=%%B"
)

if not defined DISTRIBUTION_URL (
  echo distributionUrl not found in .mvn\wrapper\maven-wrapper.properties
  exit /b 1
)

for %%I in ("%DISTRIBUTION_URL%") do set "DISTRIBUTION_FILE=%%~nxI"
set "DISTRIBUTION_NAME=%DISTRIBUTION_FILE:-bin.zip=%"
set "MAVEN_CACHE_DIR=%USERPROFILE%\.m2\wrapper\dists\%DISTRIBUTION_NAME%"
set "MAVEN_CMD=%MAVEN_CACHE_DIR%\bin\mvn.cmd"

if not exist "%MAVEN_CMD%" (
  echo Downloading Maven %DISTRIBUTION_NAME%...
  set "TMP_DIR=%TEMP%\mvnw-%RANDOM%%RANDOM%"
  mkdir "%TMP_DIR%" >nul 2>&1
  powershell -NoProfile -ExecutionPolicy Bypass -Command ^
	"$url = '%DISTRIBUTION_URL%'; $tmp = '%TMP_DIR%'; $cache = '%MAVEN_CACHE_DIR%'; $zip = Join-Path $tmp ([IO.Path]::GetFileName($url)); Invoke-WebRequest -Uri $url -OutFile $zip; Expand-Archive -Path $zip -DestinationPath $tmp -Force; $root = Get-ChildItem -Path $tmp -Directory | Select-Object -First 1; if (Test-Path $cache) { Remove-Item $cache -Recurse -Force }; New-Item -ItemType Directory -Path (Split-Path $cache) -Force | Out-Null; Move-Item $root.FullName $cache"
  if errorlevel 1 (
	echo Failed to download or unpack Maven distribution.
	rmdir /s /q "%TMP_DIR%" >nul 2>&1
	exit /b 1
  )
  rmdir /s /q "%TMP_DIR%" >nul 2>&1
)

if not exist "%MAVEN_CMD%" (
  echo Maven launcher not found at %MAVEN_CMD%
  exit /b 1
)

"%MAVEN_CMD%" %*
exit /b %ERRORLEVEL%

