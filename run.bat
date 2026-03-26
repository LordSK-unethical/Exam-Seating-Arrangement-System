@echo off
echo Compiling and Running Exam Seating Arrangement System...
echo.

REM Compile all Java files
javac -cp ".;mysql-connector-java-8.0.33.jar" *.java model\*.java dao\*.java controller\*.java view\*.java

if errorlevel 1 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful!
echo.

REM Run the application
java -cp ".;mysql-connector-java-8.0.33.jar" Main

pause