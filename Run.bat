
@echo off
cd /d "%~dp0"

echo Compiling Smart Expense Tracker...

javac -cp ".;sqlite-jdbc-3.54.1.0.jar" DBConnection.java ExpenseTracker.java

if errorlevel 1 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Starting Smart Expense Tracker...

java -cp ".;sqlite-jdbc-3.54.1.0.jar" ExpenseTracker

pause
