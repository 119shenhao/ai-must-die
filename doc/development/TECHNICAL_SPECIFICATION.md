# 技术实现规范
以 [引擎架构](ENGINE_ARCHITECTURE.md) 和 [实施基线](IMPLEMENTATION_BASELINE.md) 为准。接口建议不是已实现功能。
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
关卡数据版本化，保存种子、固定布局、机关参数与终点；自动通关使用同一模拟。存档验证及迁移，平台接口隔离。资源释放、上下文丢失恢复、有限对象池；性能降级仅影响非关键视觉。120Hz、12段、15–25刚体为实验参数。保持严格 TypeScript，新增依赖须说明；后续提交 lockfile 并改 npm ci。