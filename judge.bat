@echo off
rem Usage:
rem   judge.bat TwoSum     run one problem (Java class name)
rem   judge.bat all        run every problem (summary only)
setlocal enabledelayedexpansion
cd /d "%~dp0"

if "%~1"=="" (
  echo Usage: judge.bat ClassName   or   judge.bat all
  exit /b 1
)

if /i "%~1"=="all" (
  set pass=0
  set fail=0
  for /r topics %%f in (*.java) do (
    pushd "%%~dpf"
    java "%%~nxf" >nul 2>&1
    if errorlevel 1 (
      echo   not accepted   %%~nf
      set /a fail+=1
    ) else (
      echo   ACCEPTED       %%~nf
      set /a pass+=1
    )
    popd
  )
  echo.
  echo Accepted: !pass!    Not yet: !fail!
  exit /b 0
)

for /r topics %%f in (%~1.java) do (
  if exist "%%f" (
    pushd "%%~dpf"
    java "%%~nxf"
    popd
    exit /b
  )
)
echo No problem named '%~1'. Use the Java class name, e.g. judge.bat TwoSum
exit /b 1
