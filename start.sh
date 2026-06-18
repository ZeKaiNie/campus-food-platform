#!/bin/bash
# ==========================================
# 校园饮食分享平台 — 一键启动脚本
# 使用方法: bash start.sh
# ==========================================

PROJECT_DIR=~/程序设计课小程序

echo "========================================"
echo "  校园饮食分享平台 — 一键启动"
echo "========================================"

# 1. 检查并启动 MySQL
echo ""
echo "[1/3] 检查 MySQL..."
if pgrep -x mysqld > /dev/null; then
    echo "  ✓ MySQL 已在运行"
else
    echo "  正在启动 MySQL..."
    sudo service mysql start 2>/dev/null || {
        echo "  ✗ MySQL 启动失败，请手动执行: sudo service mysql start"
        exit 1
    }
    echo "  ✓ MySQL 已启动"
fi

# 2. 启动后端
echo ""
echo "[2/3] 启动后端 (Spring Boot)..."
cd "$PROJECT_DIR/campus-food-server"

# 检查后端是否已经在运行
if lsof -i :8080 -t > /dev/null 2>&1; then
    echo "  ✓ 后端已在运行 (端口 8080)"
else
    echo "  正在编译启动后端，请耐心等待 30-60 秒..."
    # 后台启动，日志输出到文件
    nohup mvn spring-boot:run > /tmp/campus-food-backend.log 2>&1 &
    BACKEND_PID=$!
    echo "  后端进程 PID: $BACKEND_PID"

    # 等待后端启动完成
    for i in $(seq 1 60); do
        if curl -s http://localhost:8080/api/dishes > /dev/null 2>&1; then
            echo "  ✓ 后端启动成功！"
            break
        fi
        if [ $i -eq 60 ]; then
            echo "  ✗ 后端启动超时，请检查日志: tail -f /tmp/campus-food-backend.log"
            exit 1
        fi
        sleep 1
    done
fi

# 3. 启动前端
echo ""
echo "[3/3] 启动前端 (Vue + Vite)..."
cd "$PROJECT_DIR/campus-food-ui"

# 检查前端是否已经在运行
if lsof -i :3000 -t > /dev/null 2>&1; then
    echo "  ✓ 前端已在运行 (端口 3000)"
else
    # 后台启动
    nohup npm run dev > /tmp/campus-food-frontend.log 2>&1 &
    FRONTEND_PID=$!
    echo "  前端进程 PID: $FRONTEND_PID"
    sleep 3
    if lsof -i :3000 -t > /dev/null 2>&1; then
        echo "  ✓ 前端启动成功！"
    else
        echo "  ✗ 前端可能未启动成功，请检查日志: tail -f /tmp/campus-food-frontend.log"
    fi
fi

echo ""
echo "========================================"
echo "  启动完成！"
echo "  前端地址: http://localhost:3000"
echo "  后端地址: http://localhost:8080"
echo ""
echo "  默认账号: student / admin"
echo "  默认密码: 123456"
echo ""
echo "  查看后端日志: tail -f /tmp/campus-food-backend.log"
echo "  查看前端日志: tail -f /tmp/campus-food-frontend.log"
echo "========================================"
