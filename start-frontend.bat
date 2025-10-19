@echo off
chcp 65001 >nul
echo =========================================
echo 启动实时数据显示系统 - 前端服务
echo =========================================
echo.

REM 检查Node.js环境
where node >nul 2>nul
if %errorlevel% neq 0 (
    echo ❌ 错误: 未找到Node.js环境，请先安装Node.js 16或更高版本
    pause
    exit /b 1
)

echo ✓ Node.js环境检查通过
node -v

REM 检查npm环境
where npm >nul 2>nul
if %errorlevel% neq 0 (
    echo ❌ 错误: 未找到npm
    pause
    exit /b 1
)

echo ✓ npm环境检查通过
npm -v
echo.

REM 检查node_modules是否存在
if not exist "node_modules\" (
    echo 正在安装依赖...
    call npm install
    if %errorlevel% neq 0 (
        echo ❌ 依赖安装失败
        pause
        exit /b 1
    )
    echo ✓ 依赖安装成功
    echo.
)

echo 启动开发服务器...
echo =========================================
echo 前端地址: http://localhost:5173
echo 实时监控页面: http://localhost:5173/#/realtime
echo =========================================
echo.

call npm run dev

pause
