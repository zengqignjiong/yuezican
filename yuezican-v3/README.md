# 月子点餐系统 (Diancan)

这是一个基于 Vite + Vue3 + TypeScript + Pinia + Element Plus + TailwindCSS 的前端模板，放在 `/Users/jhon/Desktop/beautimix/diancan`。

快速开始：

```bash
cd /Users/jhon/Desktop/beautimix/diancan
npm install
npm run dev
```

功能：
- 新增/编辑/删除菜品（本地 mock，保存在 localStorage）
- 购物车添加/修改/结算（简单提示）

注意：首次运行请安装依赖并启动开发服务器。

添加图片说明：

1. 将你本地的六张菜品图片从 `/Users/jhon/Downloads/s` 复制到项目的 `public/images/dishes/` 目录（如果没有该目录，请创建）。
2. 将图片重命名为 `dish1.jpg` .. `dish6.jpg`，以匹配 `src/data/menu-six.ts` 中 `picUrl` 字段。
3. 重新启动开发服务器，组件将会显示这些图片。
