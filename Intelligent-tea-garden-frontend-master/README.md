# 🍃 GreenLeaf 智慧茶园

> 基于 Vue 3 + Vite 构建的现代化智能茶园监控系统前端

[![Vue](https://img.shields.io/badge/Vue-3.3+-4FC08D?style=for-the-badge&logo=vue.js&logoColor=white)](https://vuejs.org/)
[![Vite](https://img.shields.io/badge/Vite-4.4+-646CFF?style=for-the-badge&logo=vite&logoColor=white)](https://vitejs.dev/)
[![TailwindCSS](https://img.shields.io/badge/TailwindCSS-3.3+-06B6D4?style=for-the-badge&logo=tailwindcss&logoColor=white)](https://tailwindcss.com/)
[![License](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)](LICENSE)
[![PRs Welcome](https://img.shields.io/badge/PRs-welcome-brightgreen?style=for-the-badge)](CONTRIBUTING.md)

## 📋 目录

- [项目简介](#项目简介)
- [核心功能](#核心功能)
- [技术栈](#技术栈)
- [快速开始](#快速开始)
- [项目结构](#项目结构)
- [开发指南](#开发指南)
- [部署说明](#部署说明)
- [贡献指南](#贡献指南)
- [许可证](#许可证)
- [团队](#团队)

## 🎯 项目简介

GreenLeaf 智慧茶园是一个专为智能茶园管理设计的现代化前端监控系统。系统采用 Vue 3 + Vite 技术栈，提供实时数据监控、设备管理、用户权限控制等核心功能，助力茶园数字化转型。

### 主要特性

- ⚡ **高性能** - 基于 Vite 构建，支持热更新和快速开发
- 📱 **响应式设计** - 完美适配桌面端和移动端
- 🎨 **现代化UI** - 采用 TailwindCSS 构建优雅的用户界面
- 🔐 **权限管理** - 多角色用户系统，支持管理员、维护人员等
- 📊 **数据可视化** - 丰富的图表展示，支持多维度数据分析
- 🔧 **设备管理** - 智能设备状态监控与参数配置
- 🌐 **实时通信** - 支持 WebSocket 实时数据推送

## 🚀 核心功能

| 功能模块 | 描述 | 状态 |
|---------|------|------|
| 实时监控 | 茶园环境数据实时采集与展示 | ✅ |
| 设备管理 | 智能设备状态监控与参数配置 | ✅ |
| 数据分析 | 多维度数据统计与可视化 | ✅ |
| 用户管理 | 多角色权限管理与用户操作 | ✅ |
| 系统日志 | 操作日志记录与查询 | ✅ |
| 离线模式 | 支持离线数据缓存 | ✅ |

## 🛠️ 技术栈

### 前端框架
- **Vue 3.3+** - 渐进式 JavaScript 框架
- **Vite 4.4+** - 下一代前端构建工具
- **Vue Router 4** - 官方路由管理器
- **Pinia** - Vue 状态管理库

### UI & 样式
- **TailwindCSS 3.3+** - 实用优先的 CSS 框架
- **SCSS** - CSS 预处理器
- **PostCSS** - CSS 后处理器

### 开发工具
- **ESLint** - 代码质量检查
- **Axios** - HTTP 客户端
- **SVG Icons** - 自定义图标系统

### 构建工具
- **Node.js 16+** - JavaScript 运行时
- **npm 8+** - 包管理器

## 🚀 快速开始

### 环境要求

- Node.js >= 16.0.0
- npm >= 8.0.0

### 安装步骤

1. **克隆项目**
```bash
git clone https://github.com/your-username/greenleaf-tea-garden.git
cd greenleaf-tea-garden
```

2. **安装依赖**
```bash
npm install
```

3. **启动开发服务器**
```bash
npm run dev
```

4. **构建生产版本**
```bash
npm run build
```

### 开发命令

```bash
# 启动开发服务器
npm run dev

# 构建生产版本
npm run build

# 代码检查
npm run lint

# 预览生产构建
npm run preview
```

## 📁 项目结构

```
greenleaf-tea-garden/
├── public/                 # 静态资源目录
│   └── vite.svg           # Vite 图标
├── src/                   # 源代码目录
│   ├── api/              # API 接口管理
│   │   ├── admin.js      # 管理员接口
│   │   ├── analysis.js   # 数据分析接口
│   │   ├── deviceInfo.js # 设备信息接口
│   │   ├── login.js      # 登录认证接口
│   │   └── ...
│   ├── assets/           # 资源文件
│   │   ├── icons/        # SVG 图标
│   │   ├── imgs/         # 图片资源
│   │   ├── fonts/        # 字体文件
│   │   └── ...
│   ├── components/       # 组件目录
│   │   ├── admin/        # 管理员组件
│   │   │   ├── Database.vue
│   │   │   ├── Log.vue
│   │   │   └── ...
│   │   ├── data/         # 数据可视化组件
│   │   │   ├── bingtu.vue
│   │   │   └── HorizontalBar.vue
│   │   └── ...
│   ├── router/           # 路由配置
│   │   └── index.js
│   ├── stores/           # 状态管理
│   │   └── device.js
│   ├── utils/            # 工具函数
│   │   ├── http.js
│   │   ├── request.js
│   │   └── ...
│   ├── styles/           # 全局样式
│   │   ├── index.scss
│   │   └── preflight.css
│   ├── App.vue           # 根组件
│   └── main.js           # 入口文件
├── package.json          # 项目配置
├── vite.config.js        # Vite 配置
├── tailwind.config.js    # TailwindCSS 配置
└── README.md            # 项目说明
```

## 💻 开发指南

### 代码规范

- 使用 **ESLint** 进行代码质量检查
- 遵循 **Vue 3 Composition API** 最佳实践
- 组件命名采用 **PascalCase**
- 文件命名采用 **kebab-case**
- 使用 **TypeScript** 进行类型检查（推荐）

### 组件开发

```vue
<template>
  <div class="component-container">
    <!-- 组件内容 -->
  </div>
</template>

<script setup>
// 使用 Composition API
import { ref, onMounted } from 'vue'

// 响应式数据
const data = ref(null)

// 生命周期钩子
onMounted(() => {
  // 初始化逻辑
})
</script>

<style scoped>
.component-container {
  /* 组件样式 */
}
</style>
```

### API 接口管理

```javascript
// src/api/example.js
import request from '@/utils/request'

export const getData = (params) => {
  return request({
    url: '/api/data',
    method: 'GET',
    params
  })
}
```

### 状态管理

```javascript
// src/stores/example.js
import { defineStore } from 'pinia'

export const useExampleStore = defineStore('example', {
  state: () => ({
    data: null
  }),
  actions: {
    async fetchData() {
      // 获取数据逻辑
    }
  }
})
```

## 🚀 部署说明

### 生产环境构建

```bash
# 构建生产版本
npm run build

# 预览构建结果
npm run preview
```

### Docker 部署

```dockerfile
# Dockerfile
FROM node:16-alpine as build
WORKDIR /app
COPY package*.json ./
RUN npm install
COPY . .
RUN npm run build

FROM nginx:alpine
COPY --from=build /app/dist /usr/share/nginx/html
EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]
```

### Nginx 配置

```nginx
server {
    listen 80;
    server_name your-domain.com;
    root /usr/share/nginx/html;
    index index.html;

    location / {
        try_files $uri $uri/ /index.html;
    }

    location /api {
        proxy_pass http://backend-server;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
    }
}
```

## 🤝 贡献指南

我们欢迎所有形式的贡献！请阅读以下指南：

### 贡献流程

1. **Fork** 本仓库
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 开启 **Pull Request**

### 提交规范

```bash
feat: 新功能
fix: 修复bug
docs: 文档更新
style: 代码格式调整
refactor: 代码重构
test: 测试相关
chore: 构建过程或辅助工具的变动
```

### 开发环境设置

```bash
# 克隆项目
git clone https://github.com/your-username/greenleaf-tea-garden.git

# 安装依赖
npm install

# 启动开发服务器
npm run dev
```

## 📄 许可证

本项目采用 **MIT** 许可证 - 查看 [LICENSE](LICENSE) 文件了解详情

## 👥 团队

<table>
  <tr>
    <td align="center">
      <a href="https://github.com/linxue">
        <sub><b>林雪</b></sub>
      </a>
      <br />
      <sub>前端开发工程师</sub>
    </td>
    <td align="center">
      <a href="https://github.com/zhengjingtao">
        <sub><b>郑境涛</b></sub>
      </a>
      <br />
      <sub>前端开发工程师</sub>
    </td>
    <td align="center">
      <a href="https://github.com/lichun">
        <sub><b>李淳</b></sub>
      </a>
      <br />
      <sub>前端开发工程师</sub>
    </td>
  </tr>
</table>

## 🙏 致谢

感谢所有为这个项目做出贡献的开发者和用户！

---

<div align="center">
  <p>如果这个项目对你有帮助，请给我们一个 ⭐️</p>
  <p>Made with ❤️ by GreenLeaf 智慧茶园团队</p>
</div>
