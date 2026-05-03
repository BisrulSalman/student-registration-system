@echo off
setlocal

set MAVEN_VERSION=3.9.6
set MAVEN_DIST=apache-maven-%MAVEN_VERSION%
set WRAPPER_DIR=%USERPROFILE%\.m2\wrapper\dists\%MAVEN_DIST%
set MVN_CMD=%WRAPPER_DIR%\bin\mvn.cmd
set DOWNLOAD_URL=https://archive.apache.org/dist/maven/maven-3/%MAVEN_VERSION%/binaries/%MAVEN_DIST%-bin.zip
set ZIP_FILE=%TEMP%\%MAVEN_DIST%-bin.zip

if not exist "%MVN_CMD%" (
    echo Maven not found. Downloading Maven %MAVEN_VERSION%...
    if not exist "%WRAPPER_DIR%" mkdir "%WRAPPER_DIR%"
    powershell -Command "Invoke-WebRequest -Uri '%DOWNLOAD_URL%' -OutFile '%ZIP_FILE%'"
    echo Extracting Maven...
    powershell -Command "Expand-Archive -Path '%ZIP_FILE%' -DestinationPath '%USERPROFILE%\.m2\wrapper\dists\' -Force"
    echo Maven downloaded successfully.
)

"%MVN_CMD%" %*
endlocal
