#!/bin/bash

echo "========================================="
echo "启动实时数据显示系统 - 后端服务"
echo "========================================="
echo ""

# 检查是否安装了Java
if ! command -v java &> /dev/null; then
    echo "❌ 错误: 未找到Java环境，请先安装JDK 17或更高版本"
    exit 1
fi

# 检查Java版本
JAVA_VERSION=$(java -version 2>&1 | awk -F '"' '/version/ {print $2}' | cut -d'.' -f1)
if [ "$JAVA_VERSION" -lt 17 ]; then
    echo "❌ 错误: Java版本过低，需要JDK 17或更高版本"
    exit 1
fi

echo "✓ Java环境检查通过"

# 检查是否安装了Maven
if ! command -v mvn &> /dev/null; then
    echo "❌ 错误: 未找到Maven，请先安装Maven 3.6+或使用./mvnw"
    exit 1
fi

echo "✓ Maven环境检查通过"
echo ""

# 进入后端目录
cd backend || exit

echo "开始编译项目..."
mvn clean install -DskipTests

if [ $? -eq 0 ]; then
    echo ""
    echo "✓ 编译成功！"
    echo ""
    echo "启动Spring Boot应用..."
    echo "========================================="
    mvn spring-boot:run
else
    echo ""
    echo "❌ 编译失败，请检查错误信息"
    exit 1
fi
