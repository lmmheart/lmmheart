#!/bin/bash

echo "========================================="
echo "启动实时数据显示系统 - 前端服务"
echo "========================================="
echo ""

# 检查是否安装了Node.js
if ! command -v node &> /dev/null; then
    echo "❌ 错误: 未找到Node.js环境，请先安装Node.js 16或更高版本"
    exit 1
fi

# 检查Node.js版本
NODE_VERSION=$(node -v | cut -d'v' -f2 | cut -d'.' -f1)
if [ "$NODE_VERSION" -lt 16 ]; then
    echo "❌ 错误: Node.js版本过低，需要16或更高版本"
    exit 1
fi

echo "✓ Node.js环境检查通过 ($(node -v))"

# 检查是否安装了npm
if ! command -v npm &> /dev/null; then
    echo "❌ 错误: 未找到npm"
    exit 1
fi

echo "✓ npm环境检查通过 ($(npm -v))"
echo ""

# 检查node_modules是否存在
if [ ! -d "node_modules" ]; then
    echo "正在安装依赖..."
    npm install
    if [ $? -ne 0 ]; then
        echo "❌ 依赖安装失败"
        exit 1
    fi
    echo "✓ 依赖安装成功"
    echo ""
fi

echo "启动开发服务器..."
echo "========================================="
echo "前端地址: http://localhost:5173"
echo "实时监控页面: http://localhost:5173/#/realtime"
echo "========================================="
echo ""

npm run dev
