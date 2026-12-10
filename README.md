# AI Must Die

原创竖屏、单手操作的物理破坏解压游戏。玩家控制直升机，利用绳索悬挂 AI 机器人，通过原创机关产生丰富的碰撞、损伤和机械解体效果。

**当前阶段（2026-12-10）：初始工程开发。** 原作研究已完成计划内动态覆盖；新游戏进入技术原型阶段。以下设计文档包含已确认方向与待验证建议，具体状态以各文档为准。

## 项目目录

| 路径 | 用途 |
| --- | --- |
| [src/](src/) | 游戏核心模块与 WebGL 2 技术原型 |
| [tests/](tests/) | 核心逻辑自动测试 |
| [doc/design/](doc/design/) | AI Must Die 自身的原创游戏设计与技术规格 |
| [doc/j2me/](doc/j2me/) | 参考游戏 J2ME 版本及研究资料，不属于新游戏运行时代码 |
| [.github/workflows/](.github/workflows/) | 原作研究、模拟器验证等自动化工作流 |

## 1. AI Must Die 设计文档

| 文档 | 内容 |
| --- | --- |
| [初始工程实施基线](doc/design/IMPLEMENTATION_BASELINE.md) | 技术选型、运行方法与原型范围 |
| [竖屏与单手操作](doc/design/PORTRAIT_GAMEPLAY.md) | 横向自动卷动、按住上升/松开下降、镜头与屏幕适配 |
| [自研轻量级游戏引擎](doc/design/ENGINE_ARCHITECTURE.md) | 原生 WebGL 2.0、物理与渲染分离、性能目标 |
| [机器人机械骨骼与物理破坏](doc/design/ROBOT_PHYSICS.md) | 多刚体、绳索、可断裂关节、局部损伤及机器人候选类型 |
| [原创关卡设计与自动化验证](doc/design/LEVEL_DESIGN_SYSTEM.md) | 固定关卡生成、可通关验证、难度与节奏 |
| [无尽模式](doc/design/ENDLESS_MODE.md) | 通关第6关解锁、连续生成、机器人报废后自动替换 |
| [人类驾驶员设计](doc/design/PILOT_CHARACTER.md) | 固定原创角色、驾驶舱可辨识度及表情反馈 |
| [商业化设计](doc/design/MONETIZATION.md) | 免费下载、永久移除强制广告、可选激励广告及独立内购 |

## 2. 参考游戏研究：Happy Tree Friends — Flippy's Flying Frenzy (J2ME)

研究入口：[原作研究总览与 AI Must Die 需求输入](doc/j2me/Happy-Tree-Friends-Flippy-s-Flying-Frenzy_J2ME_EN_v105/RESEARCH_OVERVIEW.md) · [研究目录及复现方法](doc/j2me/Happy-Tree-Friends-Flippy-s-Flying-Frenzy_J2ME_EN_v105/README.md)。

| 阶段 | 研究内容 |
| --- | --- |
| [Phase 1](doc/j2me/Happy-Tree-Friends-Flippy-s-Flying-Frenzy_J2ME_EN_v105/PHASE1_CORE_MECHANICS.md) | 飞行、绳索、碰撞及关卡格式 |
| [Phase 2](doc/j2me/Happy-Tree-Friends-Flippy-s-Flying-Frenzy_J2ME_EN_v105/PHASE2_GAME_SYSTEMS.md) | 机关、计分、连击、生命、解锁、菜单及存储 |
| [Phase 3](doc/j2me/Happy-Tree-Friends-Flippy-s-Flying-Frenzy_J2ME_EN_v105/PHASE3_EMULATOR_VALIDATION.md) | 模拟器运行及核心机制验证 |
| [Phase 4](doc/j2me/Happy-Tree-Friends-Flippy-s-Flying-Frenzy_J2ME_EN_v105/PHASE4_LEVEL_ANALYSIS.md) | 18 个原版关卡的数据与难度分析 |
| [Phase 5](doc/j2me/Happy-Tree-Friends-Flippy-s-Flying-Frenzy_J2ME_EN_v105/PHASE5_SPECIAL_RESEARCH.md) | 特殊机关、联动、资源分析 |
| [Phase 6](doc/j2me/Happy-Tree-Friends-Flippy-s-Flying-Frenzy_J2ME_EN_v105/PHASE6_FLOW_RESEARCH.md) | 角色、损伤、解锁、暂停、存档及游戏流程 |
| [Phase 7](doc/j2me/Happy-Tree-Friends-Flippy-s-Flying-Frenzy_J2ME_EN_v105/PHASE7_AUDIO_RESEARCH.md) | 音频资源、播放机制及验证 |
| [Phase 8](doc/j2me/Happy-Tree-Friends-Flippy-s-Flying-Frenzy_J2ME_EN_v105/PHASE8_TRAVERSAL_RESEARCH.md) | 全部 18 关独立动态推进验证 |

辅助资料：[功能分解](doc/j2me/Happy-Tree-Friends-Flippy-s-Flying-Frenzy_J2ME_EN_v105/FUNCTIONS.md) · [实现分解](doc/j2me/Happy-Tree-Friends-Flippy-s-Flying-Frenzy_J2ME_EN_v105/IMPLEMENTATION.md) · [资源清单](doc/j2me/Happy-Tree-Friends-Flippy-s-Flying-Frenzy_J2ME_EN_v105/RESOURCES.md) · [运动基线](doc/j2me/Happy-Tree-Friends-Flippy-s-Flying-Frenzy_J2ME_EN_v105/MOTION_BASELINE.md)。

原作研究已记录 18/18 关独立动态推进、21 类机关的 42 项受控碰撞测试、三个尺寸的 111 项流程断言及 10 种声音资源的逐项播放验证。上述结论不代表穷尽所有输入、随机轨迹或真机延迟测试，详见研究总览。

## 3. 开发原则

- 新游戏使用独立原创代码、角色、素材、机关及关卡布局；原作研究仅用于理解玩法规律和建立验收基线，原作代码与素材不进入新游戏发行包。
- 主游戏采用原生 WebGL 2.0 自研渲染，不引入通用渲染框架；物理系统先进行自研原型验证。
- 优先验证飞行手感、绳索约束、机器人多刚体和破坏反馈，再扩展关卡、无尽模式与商业化。
- 尚未确定的参数、创意和候选方案不得视为最终需求；以最新设计文档和用户确认的决策为准。
- 新增或调整设计、研究文档时，应同步维护本 README 的导航。

## 4. 启动与构建

Node.js 22.12+。运行 `npm install`、`npm run dev`；`npm test` 运行逻辑测试，`npm run build` 生成 `dist/`。GitHub Actions 的 Game CI 在代码变更时检查与构建。当前仅为飞行与绳索技术原型，尚无完整游戏玩法或真机性能验收。
