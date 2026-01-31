@echo off
chcp 65001 > nul
echo ========================================
echo   BIÊN DỊCH VÀ CHẠY HỆ CHUYÊN GIA
echo ========================================
echo.

echo [1/2] Đang biên dịch các file Java...
javac -encoding UTF-8 *.java

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ❌ Lỗi biên dịch! Vui lòng kiểm tra lại code.
    pause
    exit /b 1
)

echo ✓ Biên dịch thành công!
echo.

echo [2/2] Đang chạy hệ thống...
echo.
java -Dfile.encoding=UTF-8 ExpertSystem
//# Biên dịch
javac -encoding UTF-8 *.java

# Tạo JAR
jar cvfm ExpertSystem.jar MANIFEST.MF *.class

# Chạy JAR
java -jar ExpertSystem.jar
pause