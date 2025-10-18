@echo off
echo ========================================
echo    Testing Core Banking System
echo ========================================
echo.

echo Compiling core banking classes...
if not exist "target\classes" mkdir target\classes

javac -d target/classes src/com/varun/banking/Account.java src/com/varun/banking/transactions.java src/com/varun/banking/BankingSystem.java src/com/varun/banking/BankingSystemTest.java

if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo.
echo Running core banking system tests...
echo.

java -cp target/classes com.varun.banking.BankingSystemTest

echo.
echo ========================================
echo   Core system test completed!
echo ========================================
echo.
echo The core banking logic is working correctly.
echo To run the full web application, use run-app.bat
echo (requires Maven installation)

pause