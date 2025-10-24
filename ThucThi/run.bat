@echo off
chcp 65001 >nul
echo ╔═════════════════════════════════════════════════════════════╗
echo ║                                                             ║
echo ║        ỨNG DỤNG TÍNH TOÁN CHI PHÍ DU LỊCH                  ║
echo ║        TRAVEL COST ESTIMATOR                                ║
echo ║                                                             ║
echo ║        MSSV: 2212499 - Phan Ngọc Vy                        ║
echo ║                                                             ║
echo ╚═════════════════════════════════════════════════════════════╝
echo.

cd /d "%~dp0"

REM Kiểm tra Java đã cài đặt chưa
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo    Lỗi: Không tìm thấy Java!
    echo    Vui lòng cài đặt Java JDK và thêm vào PATH.
    pause
    exit /b 1
)

REM Tạo thư mục bin nếu chưa tồn tại
if not exist "bin" mkdir bin

echo  Đang biên dịch chương trình...
echo.

REM Biên dịch các file Java
javac -encoding UTF-8 -d bin ..\Source\strategy\*.java ..\Source\model\*.java ..\Source\Main.java

if %errorlevel% neq 0 (
    echo.
    echo  Lỗi biên dịch! Vui lòng kiểm tra mã nguồn.
    pause
    exit /b 1
)

echo  Biên dịch thành công!
echo.
echo ▶  Đang khởi chạy chương trình...
echo.
echo ═════════════════════════════════════════════════════════════
echo.

REM Copy file trips.txt vào thư mục bin
if exist "..\trips.txt" (
    copy "..\trips.txt" "bin\trips.txt" >nul
)

REM Chạy chương trình
cd bin
java Main

echo.
echo ═════════════════════════════════════════════════════════════
echo.
echo  Chương trình đã kết thúc.
pause
