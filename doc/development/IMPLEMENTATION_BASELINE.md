# 初始工程实施基线（2026-12-10）

用户确认 TypeScript、Vite、原生 WebGL 2、原生 HTML/CSS、Web Audio API 和自研物理方向。首个工程为验证用原型，不是完整游戏。运行时无第三方 JS 框架；Node.js 仅用于开发构建。初始物理频率 120Hz、绳索 12 段、简易位置约束、几何占位美术均为暂定测试参数。未实现多刚体关节、机关碰撞、破坏、完整关卡、计分、商业化及原生移动外壳。WebGL2 使用 canvas 容器，不使用 Canvas 2D。初始音频只包含生命周期接口，尚无声音资源。平台接口只实现浏览器本地存储。

开发：Node.js 22.12+，npm install，npm run dev。npm test 运行固定时间步、绳索及控制单元测试；npm run build 构建 dist。GitHub Actions Game CI 自动检查并上传构建产物。初始直接依赖固定版本，后续生成并提交 lockfile、改用 npm ci。当前未配置浏览器端 GPU 自动化或真机测试，不能以 CI 成功代替视觉及性能验收。
