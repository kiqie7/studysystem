# Tlias 智能学习辅助管理系统

培训机构一体化管理平台，围绕"班级-学员-员工"三大核心业务线，实现从招生入学到毕业离校的全流程数字化管理。

![技术栈](https://img.shields.io/badge/Spring_Boot-3.5.14-brightgreen) ![技术栈](https://img.shields.io/badge/Vue-3.2-blue) ![技术栈](https://img.shields.io/badge/Java-17-orange) ![技术栈](https://img.shields.io/badge/MySQL-8.0-blue)

## 功能模块

| 模块 | 功能 |
|------|------|
| **首页看板** | 数据概览卡片、快捷入口、系统信息 |
| **部门管理** | 部门列表、新增/编辑/删除 |
| **员工管理** | 条件分页查询、新增（含工作经历）、编辑、批量删除、头像上传 |
| **班级管理** | 班级 CRUD、条件分页、班主任关联 |
| **学员管理** | 学员 CRUD、条件分页、批量删除、违纪处理与追踪 |
| **数据统计** | 员工职位/性别分布图、学员学历/班级/性别图表、违纪 TOP10 |
| **操作日志** | 模块操作统计、系统状态监控、操作记录列表 |
| **登录认证** | JWT 无状态认证、路由守卫、Token 自动续期 |

## 技术栈

### 后端
- **Spring Boot 3.5** — 核心框架
- **MyBatis** — ORM 框架（XML 动态 SQL + 注解混合）
- **MySQL 8.0** — 关系型数据库
- **JWT (jjwt 0.12)** — 无状态认证
- **Spring AOP** — 操作日志 + 方法耗时监控
- **Lombok** — 代码简化

### 前端
- **Vue 3** — Composition API
- **Element Plus** — UI 组件库
- **Vue Router 4** — 路由管理
- **Axios** — HTTP 客户端（拦截器封装）
- **Chart.js** — 数据可视化图表
- **Vite** — 构建工具

## 项目结构

```
studysystem/
├── backend/                              # Spring Boot 后端
│   └── src/main/java/com/shiro/
│       ├── controller/                   # 控制器层
│       │   ├── DeptController.java       # 部门管理
│       │   ├── EmpController.java        # 员工管理
│       │   ├── ClazzController.java      # 班级管理
│       │   ├── StudentController.java    # 学员管理
│       │   ├── LoginController.java      # 登录认证
│       │   └── UploadController.java     # 文件上传
│       ├── service/                      # 服务层接口 + impl/
│       ├── mapper/                       # MyBatis Mapper + resources/mapper/*.xml
│       ├── pojo/                         # 实体类 (Dept/Emp/EmpExpr/Clazz/Student/Result/PageResult/LoginInfo)
│       ├── aop/                          # LogAspect + TimeAspect
│       ├── config/                       # WebConfig + BeanConfig
│       ├── interceptor/                  # LoginInterceptor
│       ├── utils/                        # JwtUtils
│       └── exception/                    # GlobalExceptionHandler
│
├── frontend/                             # Vue 3 前端
│   └── src/
│       ├── api/                          # API 模块 (dept/emp/clazz/student/login)
│       ├── views/                        # 页面组件
│       │   ├── layout/                   # 布局框架（侧边栏+顶栏）
│       │   ├── index/                    # 首页看板
│       │   ├── dept/                     # 部门管理
│       │   ├── emp/                      # 员工管理
│       │   ├── clazz/                    # 班级管理
│       │   ├── stu/                      # 学员管理
│       │   ├── login/                    # 登录页
│       │   ├── report/emp/              # 员工统计
│       │   ├── report/stu/              # 学员统计
│       │   └── log/                      # 操作日志
│       ├── router/                       # 路由配置
│       └── utils/                        # 请求封装
│
└── .gitignore
```

## 快速启动

### 环境要求
- JDK 17+
- MySQL 8.0+
- Node.js 16+
- Maven 3.6+

### 1. 数据库初始化

```sql
-- 创建数据库
CREATE DATABASE IF NOT EXISTS tlias DEFAULT CHARSET utf8mb4;

-- 执行建表与初始数据
USE tlias;
SOURCE backend/src/main/resources/init.sql;
SOURCE backend/src/main/resources/seed_data.sql;
```

### 2. 启动后端

```bash
cd backend
# 修改 src/main/resources/application.yml 中的数据库连接信息
mvn spring-boot:run
# 启动在 http://localhost:8080
```

### 3. 启动前端

```bash
cd frontend
npm install
npm run dev
# 启动在 http://localhost:5173
```

### 4. 登录

浏览器打开 `http://localhost:5173`，使用以下账号：

| 用户名 | 密码 | 角色 |
|--------|------|------|
| jinyong | 123456 | 讲师 |
| shinaian | 123456 | 教研主管 |
| songjiang | 123456 | 讲师 |

## API 接口

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/login` | 登录认证 |
| GET | `/depts` | 部门列表 |
| POST | `/depts` | 新增部门 |
| PUT | `/depts` | 修改部门 |
| DELETE | `/depts?id=` | 删除部门 |
| GET | `/depts/{id}` | 查询部门 |
| GET | `/emps?name=&gender=&begin=&end=&page=&pageSize=` | 员工条件分页 |
| POST | `/emps` | 新增员工（含工作经历） |
| PUT | `/emps` | 修改员工 |
| DELETE | `/emps?ids=` | 批量删除员工 |
| GET | `/emps/{id}` | 员工详情 |
| GET | `/emps/list` | 全部员工 |
| GET | `/emps/statJob` | 职位统计 |
| GET | `/emps/statGender` | 性别统计 |
| GET | `/clazzs?name=&begin=&end=&page=&pageSize=` | 班级条件分页 |
| POST | `/clazzs` | 新增班级 |
| PUT | `/clazzs` | 修改班级 |
| DELETE | `/clazzs/{id}` | 删除班级 |
| GET | `/clazzs/{id}` | 班级详情 |
| GET | `/clazzs/list` | 全部班级 |
| GET | `/students?name=&degree=&clazzId=&page=&pageSize=` | 学员条件分页 |
| POST | `/students` | 新增学员 |
| PUT | `/students` | 修改学员 |
| DELETE | `/students/{ids}` | 批量删除学员 |
| GET | `/students/{id}` | 学员详情 |
| PUT | `/students/violation/{id}/{score}` | 违纪处理 |
| POST | `/upload` | 文件上传 |
