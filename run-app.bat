@echo off
echo ========================================
echo    Secure Banking System - Local Run
echo ========================================
echo.

echo Checking Java installation...
java -version
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 17 or higher
    pause
    exit /b 1
)

echo.
echo Creating directories...
if not exist "target\classes" mkdir target\classes

echo.
echo Downloading dependencies (if needed)...
echo Note: This requires Maven to be installed
echo If you don't have Maven, please install it first

echo.
echo Compiling application...
echo This may take a moment on first run...

mvn clean compile spring-boot:run

if %errorlevel% neq 0 (
    echo.
    echo ========================================
    echo   Alternative: Manual Compilation
    echo ========================================
    echo Maven failed. Trying manual compilation...
    echo.
    
    echo Compiling core classes...
    javac -d target/classes src/main/java/com/varun/banking/*.java
    javac -d target/classes src/main/java/com/varun/banking/*/*.java
    
    echo.
    echo Manual compilation complete, but Spring Boot requires Maven
    echo Please install Maven to run the full application
    echo.
    echo You can test the core banking logic with:
    echo java -cp target/classes com.varun.banking.BankingSystemTest
    pause
    exit /b 1
)

echo.
echo ========================================
echo   Application Started Successfully!
echo ========================================
echo.
echo Web Interface: http://localhost:8080
echo H2 Database Console: http://localhost:8080/h2-console
echo Health Check: http://localhost:8080/actuator/health
echo.
echo Login Credentials:
echo   User: user / password (Basic operations)
echo   Admin: admin / admin123 (Full access)
echo.
echo Press Ctrl+C to stop the application
echo ========================================

pause