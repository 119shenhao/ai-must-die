# Flippy’s Flying Frenzy — 原版研究索引

本目录只维护原版研究证据与复现工具；原创产品要求见[需求索引](../../design/GAME_REQUIREMENTS.md)。早期阶段的未完成描述仅代表当时状态，最新研究状态以本页为准。

## 原包及复现
[JAR](../Happy-Tree-Friends-Flippy-s-Flying-Frenzy_J2ME_EN_v105.jar)，156554 bytes，Git blob ab2deb1c4384c9e442e901cf701734f32eb44cab；Manifest 1.05，CLDC 1.0 / MIDP 1.0，实际引用 GameCanvas；文件名 EN 但语言文件为 UTF-16LE 俄语。核心类 FlippysFlyingFrenzy.class 与 a.class 至 l.class，另有 Nokia 兼容类。原始 JAR 未修改。
[decompile.sh](decompile.sh) 生成 java/、bytecode/、metadata/；[研究工作流](../../../.github/workflows/research-j2me.yml) 首次成功 run 48246951145，产物 j2me-research 保留3天。依项目所有者要求保留生成证据；第三方资料公开传播须确认授权，不复制原作表达或素材至新作。

## 专项证据
| 报告 | 内容 |
|---|---|
| [Phase 1](PHASE1_CORE_MECHANICS.md) | 飞行、绳索、碰撞、关卡格式 |
| [Phase 2](PHASE2_GAME_SYSTEMS.md) | 机关、计分、连击、生命、菜单及存储 |
| [Phase 3](PHASE3_EMULATOR_VALIDATION.md) | 动态运动、碰撞及连击 |
| [运动补充](MOTION_BASELINE.md) | 第5/6轮轨迹及扣命量化数据 |
| [Phase 4](PHASE4_LEVEL_ANALYSIS.md) | 关卡解析及难度，[复现脚本](analyze-levels.py) |
| [Phase 5](PHASE5_SPECIAL_RESEARCH.md) | 特殊机关和资源审计 |
| [Phase 6](PHASE6_FLOW_RESEARCH.md) | 角色、流程、存档及显示 |
| [Phase 7](PHASE7_AUDIO_RESEARCH.md) | 实际音频播放与时序 |
| [Phase 8](PHASE8_TRAVERSAL_RESEARCH.md) | 全部关卡动态推进 |

## 当前研究状态（2026-12-09）
计划内静态及动态专项完成。逐关动态推进见 Phase 8，机关覆盖见 Phase 5，流程断言见 Phase 6，逐项声音验证见 Phase 7，连击公式动态复核见 Phase 3。未穷尽所有输入、随机轨迹、连续正式模式全程人工通关；真实硬件声光触觉延迟未验证。原创游戏状态见[项目状态](../../management/PROJECT_STATUS.md)。

## 早期静态类索引（推断不等于实测）
方法后的数字为 JVM Code 字节长度，不是源码行数。混淆名必须结合描述符区分。

| 类 | 证据 | 初步职责 |
|---|---|---|
| FlippysFlyingFrenzy | MIDlet；startApp、run、pauseApp、destroyApp | 生命周期、线程 |
| i | GameCanvas；paint、keyPressed、keyReleased | 输入与绘制入口 |
| e | 109 字段；m()V 2105 bytes；菜单/关卡/分数文案 | 游戏状态、界面编排（推断） |
| l | 134 字段；a(BIIII)V 2807；g()V 2403；a([[I)V 1955；a(JJLc;IZ)Z 358；大量 Graphics 方法 | 世界/障碍/渲染/碰撞候选 |
| h | 46 字段；b()V 553；d()V 689；e()V 405；a(Graphics)V 1187；rotateTick、chopper、角色部件资源名 | 飞行器与角色运动候选 |
| c | 24 字段；a(II)Z、b(II)Z、a(Lc;)Z、b(Lc;)Z | 空间几何/碰撞候选 |
| k | DataInputStream、Image.createImage、REAL-LEVEL、kspr 名称 | 二进制资源和关卡加载 |
| a | drawRegion、drawImage | 精灵绘制 |
| b | Media Manager.createPlayer、AMR、MIDI | 音频 |
| d | RecordStore；sound/vibra 等由其他类调用 | 配置存储 |
| f | 读取 language.txt；Unicode 校验 | 本地化 |
| g | splash PNG、flippy 部件、Graphics | 启动/展示候选 |
| j | RecordStore、默认分数与名字 | 排行榜 |


