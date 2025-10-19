@echo off
chcp 65001 >nul
echo =========================================
echo 启动实时数据显示系统 - 后端服务
echo =========================================
echo.

REM 检查Java环境
where java >nul 2>nul
if %errorlevel% neq 0 (
    echo ❌ 错误: 未找到Java环境，请先安装JDK 17或更高版本
    pause
    exit /b 1
)

echo ✓ Java环境检查通过

REM 检查Maven环境
where mvn >nul 2>nul
if %errorlevel% neq 0 (
    echo ❌ 错误: 未找到Maven，请先安装Maven 3.6+
    pause
    exit /b 1
)

echo ✓ Maven环境检查通过
echo.

REM 进入后端目录
cd backend
if %errorlevel% neq 0 (
    echo ❌ 错误: 找不到backend目录
    pause
    exit /b 1
)

echo 开始编译项目...
call mvn clean install -DskipTests

if %errorlevel% equ 0 (
    echo.
    echo ✓ 编译成功！
    echo.
    echo 启动Spring Boot应用...
    echo =========================================
    call mvn spring-boot:run
) else (
    echo.
    echo ❌ 编译失败，请检查错误信息
    pause
    exit /b 1
)

pause
