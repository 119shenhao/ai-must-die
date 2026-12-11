# 技术实现规范
以 [引擎架构](ENGINE_ARCHITECTURE.md) 为准。接口建议不是已实现功能。
| 现有模块 | 当前接口 | 后续职责 |
|---|---|---|
| engine/clock | FixedClock.advance | 固定步长、补步、插值 |
| game/flight | Flight.step | 载具状态与控制 |
| physics/rope | Rope.step | 绳索、刚体、碰撞与关节 |
| render/renderer | begin/rect/line/end | 批绘、镜头、资源生命周期 |
| input/pointer | held/clear | 触控及取消 |
| audio/audio | unlock/suspend | 音效事件及混音 |
| platform/platform | load/save | 存储、原生适配 |
模拟不依赖 DOM/GPU/真实时钟；固定 dt 输入控制，输出快照及事件；渲染只读。建议 World.step、Body、Joint、Contact、DamageEvent、LevelDefinition 类型；稳定 ID、统一秒/世界长度/弧度，配置集中。事件含模拟步、实体/部位、冲量、机关及去重依据。具体数据结构与公式待专项验证。
关卡数据版本化，保存种子、固定布局、机关参数与终点；自动通关使用同一模拟。存档验证及迁移，平台接口隔离。资源生命周期与性能降级原则见[架构](ENGINE_ARCHITECTURE.md)。保持严格 TypeScript，新增依赖须说明；后续提交 lockfile 并改 npm ci。

## 开发与构建
Node.js 22.12+；`npm install` 安装依赖、`npm run dev` 启动开发服务、`npm run build` 生成 `dist/`、`npm run preview` 预览。当前直接依赖固定版本，锁文件迁移事项见上文。测试及交付流程见[测试规范](TESTING_STANDARD.md)。
