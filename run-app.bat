@echo off
echo Starting Secure Banking System...
echo.
echo Compiling Java files...
javac -cp "lib/*" -d target/classes src/main/java/com/varun/banking/*.java src/main/java/com/varun/banking/*/*.java

if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo.
echo Starting Spring Boot application...
echo Open your browser to: http://localhost:8080
echo.
echo Login credentials:
echo   User: user / password
echo   Admin: admin / admin123
echo.

java -cp "target/classes;lib/*" com.varun.banking.SecureBankingApplication

pause