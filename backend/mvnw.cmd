@echo off
setlocal
set "SCRIPT_DIR=%~dp0"
set "MAVEN_HOME=%SCRIPT_DIR%.mvn\apache-maven"

rem If mvn is available globally, use it
where mvn >nul 2>nul
if %ERRORLEVEL%==0 (
  mvn %*
  goto :eof
)

rem Ensure .mvn folder exists
if not exist "%SCRIPT_DIR%.mvn" mkdir "%SCRIPT_DIR%.mvn"

rem If local Maven not present, download and extract a stable Maven distribution
if not exist "%MAVEN_HOME%" (
  echo Downloading Apache Maven 3.8.8 to %SCRIPT_DIR%.mvn ...
  powershell -Command "Invoke-WebRequest -Uri 'https://archive.apache.org/dist/maven/maven-3/3.8.8/binaries/apache-maven-3.8.8-bin.zip' -OutFile '%SCRIPT_DIR%\.mvn\apache-maven.zip' -UseBasicParsing"
    powershell -Command "Add-Type -AssemblyName System.IO.Compression.FileSystem; [System.IO.Compression.ZipFile]::ExtractToDirectory('%SCRIPT_DIR%\.mvn\apache-maven.zip','%SCRIPT_DIR%\.mvn')"
  if exist "%SCRIPT_DIR%.mvn\apache-maven-3.8.8" (
    ren "%SCRIPT_DIR%.mvn\apache-maven-3.8.8" apache-maven
  )
  del "%SCRIPT_DIR%.mvn\apache-maven.zip" >nul 2>nul
)

"%MAVEN_HOME%\bin\mvn.cmd" %*
