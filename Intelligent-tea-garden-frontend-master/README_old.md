# 🌱 智能茶园监控系统

> 基于Vue3 + Vite构建的现代化智能茶园监控前端系统

[![Vue](https://img.shields.io/badge/Vue-3.0+-green.svg)](https://vuejs.org/)
[![Vite](https://img.shields.io/badge/Vite-4.0+-blue.svg)](https://vitejs.dev/)
[![TailwindCSS](https://img.shields.io/badge/TailwindCSS-3.0+-38B2AC.svg)](https://tailwindcss.com/)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

## 📖 项目简介

智能茶园监控系统是一个基于物联网技术的现代化茶园管理平台，提供实时数据监控、设备管理、数据分析等功能。系统采用前后端分离架构，前端使用Vue3 + Vite构建，具备响应式设计和优秀的用户体验。

## ✨ 核心特性

- 🎯 **实时监控** - 茶园环境数据实时采集与展示
- 📊 **数据可视化** - 丰富的图表展示，支持多种数据维度分析
- 🔧 **设备管理** - 智能设备状态监控与参数配置
- 👥 **用户管理** - 多角色权限管理，支持管理员、维护人员等
- 📱 **响应式设计** - 适配PC端和移动端，提供一致的用户体验
- 🎨 **现代化UI** - 基于TailwindCSS的优雅界面设计

## 🛠️ 技术栈

### 前端框架
- **Vue 3** - 渐进式JavaScript框架
- **Vite** - 下一代前端构建工具
- **Vue Router** - 官方路由管理器
- **Pinia** - Vue状态管理库

### UI & 样式
- **TailwindCSS** - 实用优先的CSS框架
- **SCSS** - CSS预处理器
- **SVG Icons** - 自定义图标系统

### 开发工具
- **ESLint** - 代码质量检查
- **PostCSS** - CSS后处理器
- **Axios** - HTTP客户端

## 🚀 快速开始

### 环境要求
- Node.js >= 16.0.0
- npm >= 8.0.0

### 安装依赖
```bash
npm install
```

### 开发环境运行
```bash
npm run dev
```

### 生产环境构建
```bash
npm run build
```

### 代码检查
```bash
npm run lint
```

## 📁 项目结构

```
intelligent-tea-garden-frontend/
├── public/                 # 静态资源
├── src/
│   ├── api/               # API接口管理
│   │   ├── admin.js       # 管理员相关接口
│   │   ├── deviceInfo.js  # 设备信息接口
│   │   ├── login.js       # 登录认证接口
│   │   └── ...
│   ├── assets/            # 资源文件
│   │   ├── icons/         # SVG图标
│   │   ├── imgs/          # 图片资源
│   │   └── fonts/         # 字体文件
│   ├── components/        # 组件目录
│   │   ├── admin/         # 管理员组件
│   │   ├── data/          # 数据可视化组件
│   │   └── ...
│   ├── router/            # 路由配置
│   ├── stores/            # 状态管理
│   ├── utils/             # 工具函数
│   └── styles/            # 全局样式
├── package.json
└── vite.config.js
```

## 🎨 组件使用指南

### SVG图标系统
项目使用自定义SVG图标系统，使用方法：

1. 在 `/src/assets/icons/` 目录下创建SVG文件
2. 复制SVG代码到文件中
3. 在组件中使用：
```vue
<svg class="icon" aria-hidden="true">
  <use xlink:href="#icon-文件名"></use>
</svg>
```

### 网络请求
- `/src/utils/` - 网络请求工具
- `/src/api/` - API接口管理
- `/src/stores/` - 状态管理
- `/src/router/` - 路由管理

## 🔧 开发规范

### 代码风格
- 使用ESLint进行代码质量检查
- 遵循Vue3 Composition API最佳实践
- 组件命名采用PascalCase
- 文件命名采用kebab-case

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

## 🤝 贡献指南

1. Fork 本仓库
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 开启 Pull Request

## 📄 许可证

本项目采用 MIT 许可证 - 查看 [LICENSE](LICENSE) 文件了解详情

## 👥 作者

- **林雪** - 前端开发工程师
- **郑境涛** - 后端开发工程师  
- **李淳** - 产品经理

## 🙏 致谢

感谢所有为这个项目做出贡献的开发者和用户！

---

⭐ 如果这个项目对你有帮助，请给我们一个星标！