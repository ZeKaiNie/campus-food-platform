<p align="center">
  <h1 align="center">🍜 校园美食分享平台</h1>
  <p align="center">
    <strong>Campus Food Sharing Platform</strong> — 让每一个"今天吃什么"都有答案
  </p>
  <p align="center">
    <img src="https://img.shields.io/badge/Java-17-orange?logo=openjdk" alt="Java 17">
    <img src="https://img.shields.io/badge/Spring_Boot-3.2.5-brightgreen?logo=springboot" alt="Spring Boot 3">
    <img src="https://img.shields.io/badge/Vue-3.4-4FC08D?logo=vuedotjs" alt="Vue 3">
    <img src="https://img.shields.io/badge/Vite-5.2-646CFF?logo=vite" alt="Vite 5">
    <img src="https://img.shields.io/badge/MySQL-8.0-4479A1?logo=mysql" alt="MySQL 8">
    <img src="https://img.shields.io/badge/Element_Plus-2.6-409EFF?logo=element" alt="Element Plus">
    <img src="https://img.shields.io/badge/ECharts-6.1-AA344D" alt="ECharts 6">
    <img src="https://img.shields.io/badge/license-MIT-blue" alt="License MIT">
  </p>
</p>

---

## 📖 项目简介

本项目是一个**前后端分离**的校园食堂美食点评与心愿共享平台，专为高校食堂场景设计（以**四川轻化工大学**三大食堂为蓝本）。

学生可以浏览各食堂菜品、匿名点赞/点踩、发布"想吃"心愿；管理员拥有数据大屏，可管理菜品和心愿。系统自带 12 道真实菜品 + 6 条心愿的种子数据，下载即用。

> 🎯 适合作为 **Java Web 课程设计、期末大作业、毕业设计** 参考项目。

---

## ✨ 核心功能

### 🧑‍🎓 学生端
| 模块 | 功能说明 |
|------|---------|
| 🍽️ 菜品浏览 | 按食堂（器美/令雅/品正）筛选，支持搜索、按热度/点赞/时间排序 |
| 👍 匿名投票 | 每道菜品可"喜欢"或"不喜欢"，一人一票，实时统计 |
| 🙏 心愿墙 | 发布想吃但食堂没有的菜品，为他人心愿点赞助威 |
| 🏆 排行榜 | 菜品 TOP10 排行榜 + 心愿 TOP10 排行榜 |
| 👤 个人中心 | 查看个人信息、我的点赞记录 |

### 🛠️ 管理员端
| 模块 | 功能说明 |
|------|---------|
| 📋 菜品管理 | 增删改查全部菜品，支持上传菜品图片 |
| 📝 心愿管理 | 查看/删除学生发布的心愿 |
| 📊 数据大屏 | ECharts 可视化：各食堂菜品分布、点赞/点踩统计、心愿热度 |

---

## 🏗️ 技术架构

```
┌──────────────────────────────────────────────────┐
│                    浏览器 / 客户端                  │
│              Vue 3 + Element Plus + ECharts        │
└─────────────────────┬────────────────────────────┘
                      │  Axios (JWT Token 鉴权)
                      ▼
┌──────────────────────────────────────────────────┐
│              Spring Boot 3 后端服务                │
│  ┌──────────┬──────────┬──────────┬──────────┐   │
│  │ Controller│ Service  │  Mapper  │   JWT   │   │
│  │  (REST)  │ (业务层) │ (MyBatis)│ (拦截器) │   │
│  └──────────┴──────────┴──────────┴──────────┘   │
└─────────────────────┬────────────────────────────┘
                      │  JDBC
                      ▼
┌──────────────────────────────────────────────────┐
│                MySQL 8.0 数据库                    │
│   user │ dish │ wish │ vote │ wish_like           │
└──────────────────────────────────────────────────┘
```

### 技术栈明细

| 层级 | 技术 | 版本 |
|------|------|------|
| 前端框架 | Vue 3 (Composition API) | 3.4 |
| UI 组件库 | Element Plus | 2.6 |
| 状态管理 | Pinia | 2.1 |
| 路由 | Vue Router | 4.3 |
| 图表 | ECharts + vue-echarts | 6.1 |
| 构建工具 | Vite | 5.2 |
| 后端框架 | Spring Boot | 3.2.5 |
| ORM | MyBatis (注解模式) | 3.0 |
| 安全 | JWT + BCrypt | jjwt 0.12 |
| 数据库 | MySQL | 8.0 |

---

## 🚀 快速开始

### 环境要求

- **Java** 17+
- **Maven** 3.8+
- **Node.js** 18+
- **MySQL** 8.0+

### 1️⃣ 克隆项目

```bash
git clone https://github.com/ZeKaiNie/campus-food-platform.git
cd campus-food-platform
```

### 2️⃣ 初始化数据库

```bash
mysql -u root -p < campus-food-server/src/main/resources/db/init.sql
```

> 执行后自动创建 `campus_food` 数据库、5 张表，并插入 12 条菜品 + 6 条心愿 + 2 个默认账号。

### 3️⃣ 修改数据库配置

编辑 `campus-food-server/src/main/resources/application.yml`，将数据库用户名密码改为你自己的：

```yaml
spring:
  datasource:
    username: root      # 改成你的 MySQL 用户名
    password: 123456    # 改成你的 MySQL 密码
```

### 4️⃣ 启动后端

```bash
cd campus-food-server
mvn spring-boot:run
```

后端运行在 → http://localhost:8080

### 5️⃣ 启动前端

```bash
cd campus-food-ui
npm install
npm run dev
```

前端运行在 → http://localhost:3000

### 🎉 一键启动（Linux/macOS）

```bash
bash start.sh
```

---

## 🔑 默认账号

| 账号 | 密码 | 角色 | 说明 |
|------|------|------|------|
| `student` | `123456` | 学生 | 浏览菜品、点赞点踩、发布心愿 |
| `admin` | `123456` | 食堂管理员 | 菜品/心愿管理 + 数据大屏 |

---

## 📁 项目结构

```
campus-food-platform/
│
├── campus-food-server/                # Spring Boot 后端
│   └── src/main/
│       ├── java/com/food/
│       │   ├── config/                # CORS、JWT拦截器、全局异常、密码加密
│       │   ├── controller/            # 6 个 REST 控制器
│       │   │   ├── AuthController     # 登录/注册
│       │   │   ├── DishController     # 菜品 CRUD + 搜索排序
│       │   │   ├── RankingController  # 排行榜
│       │   │   ├── UploadController   # 图片上传
│       │   │   ├── UserController     # 用户信息
│       │   │   └── WishController     # 心愿管理
│       │   ├── dto/Result.java        # 统一响应体
│       │   ├── entity/                # 实体类（Dish, User, Vote, Wish, WishLike）
│       │   ├── mapper/                # MyBatis 注解式 Mapper（5 个）
│       │   ├── service/               # 业务逻辑层
│       │   └── util/                  # JWT 工具类 + ThreadLocal 用户上下文
│       └── resources/
│           ├── application.yml        # 应用配置
│           └── db/init.sql            # 数据库初始化脚本（含种子数据）
│
├── campus-food-ui/                    # Vue 3 前端
│   └── src/
│       ├── api/                       # Axios 封装 + 6 个 API 模块
│       │   ├── request.js             # 请求拦截器（自动附带 JWT Token）
│       │   └── index.js               # 所有 API 接口定义
│       ├── components/                # 公共组件（Layout, Sidebar）
│       ├── router/index.js            # 路由配置（含权限守卫）
│       ├── stores/user.js             # Pinia 用户状态管理
│       ├── utils/helpers.js           # 工具函数
│       └── views/
│           ├── student/               # 学生端页面
│           │   ├── DishListView       # 菜品浏览（食堂筛选 + 搜索排序）
│           │   ├── DishDetailView     # 菜品详情 + 点赞点踩
│           │   ├── RankingView        # TOP10 排行榜
│           │   └── WishListView       # 心愿墙
│           ├── admin/                 # 管理员端页面
│           │   ├── AdminDishView      # 菜品管理
│           │   ├── AdminWishView      # 心愿管理
│           │   └── AdminStatsView     # 数据大屏（ECharts）
│           ├── login/LoginView        # 登录页
│           └── profile/ProfileView    # 个人中心
│
├── start.sh                           # 一键启动脚本（后端 + 前端）
├── CAMPUS_FOOD_WIKI.md                # 深度项目讲解（答辩必备）
├── 给组员看的项目讲解.md                # 组内技术分享文档
├── 答辩讲稿.md                         # 答辩逐字稿
└── README.md                          # 本文件
```

---

## 📊 数据库 ER 图

```
┌──────────┐     ┌──────────┐     ┌───────────┐
│   user   │     │   dish   │     │   wish    │
├──────────┤     ├──────────┤     ├───────────┤
│ id (PK)  │◄───┐│ id (PK)  │     │ id (PK)   │
│ username │    ││ name     │     │ title     │
│ password │    ├│ price    │     │ description│
│ nickname │    ││ canteen  │     │ like_count│
│ role     │    ││ like_count│    │ create_by ├──┐
│create_time│   ││dislike_cnt│    │create_time│  │
└──────────┘   ││create_by ├──┐ └───────────┘  │
               ││create_time│ │                │
               │└──────────┘ │                │
               │             │                │
               │  ┌──────────┴──┐  ┌──────────┴──┐
               │  │    vote     │  │  wish_like  │
               │  ├─────────────┤  ├─────────────┤
               └──│ user_id(FK) │  │ user_id(FK) │
                  │ dish_id(FK) │  │ wish_id(FK) │
                  │ type        │  │ create_time │
                  └─────────────┘  └─────────────┘
```

- `vote` 表记录用户对菜品的赞/踩（唯一约束：一人一票）
- `wish_like` 表记录用户对心愿的点赞（唯一约束：一人一票）

---

## 🔐 安全设计

- **密码加密**: BCrypt 哈希存储，即使数据库泄露也无法还原明文
- **JWT 鉴权**: 登录后返回 Token，前端存储于 Pinia + localStorage，每次请求自动携带
- **拦截器**: 后端 `JwtInterceptor` 拦截所有 `/api/**` 请求，校验 Token 并注入用户上下文
- **角色权限**: 前端路由守卫 + 后端接口双重校验，`/admin/**` 路由仅管理员可访问

---

## 📄 相关文档

| 文档 | 说明 |
|------|------|
| [CAMPUS_FOOD_WIKI.md](./CAMPUS_FOOD_WIKI.md) | 万字深度拆解：数据库、前后端、部署、答辩FAQ |
| [给组员看的项目讲解.md](./给组员看的项目讲解.md) | 面向组员的技术讲解，适合新人快速上手 |
| [答辩讲稿.md](./答辩讲稿.md) | 答辩逐字稿，涵盖项目背景、技术选型、演示流程 |

---

## 👥 贡献者

- **ZeKaiNie** — 全栈开发 & 架构设计
- 2班3组全体成员

---

## 📝 License

MIT License — 自由使用、修改、分发。

---

<p align="center">
  <sub>Made with ❤️ for 四川轻化工大学 程序设计课程</sub>
</p>
