# Flippy’s Flying Frenzy — 研究索引

研究对象：同目录上一级的 `Happy-Tree-Friends-Flippy-s-Flying-Frenzy_J2ME_EN_v105.jar`（156554 bytes；Git blob ab2deb1c4384c9e442e901cf701734f32eb44cab）。
原包 Manifest：版本 1.05，CLDC 1.0 / MIDP 1.0；实际字节码引用 GameCanvas。语言文件为 UTF-16LE 俄语，虽然文件名标记 EN。

## 目录
- [功能分解](FUNCTIONS.md)：玩法、输入、状态、计分、资源。
- [实现分解](IMPLEMENTATION.md)：已确认的类、方法签名与后续研究路线。
- [资源清单](RESOURCES.md)：关卡和素材容器。
- `decompile.sh`：生成 CFR Java 反编译及 javap 字节码结果。
- `.github/workflows/research-j2me.yml`：一次性 push 触发或手动运行。

## 反编译结果
执行脚本后输出 `java/`、`bytecode/`、`metadata/`。CI 打包为 j2me-research artifact，保留 3 天；经项目所有者明确要求，同时将生成的 java/、bytecode/、metadata/ 保存至本目录。当前仓库为 public；第三方游戏仍受版权约束，公开传播须自行确认授权。仅使用独立实现的游戏机制，不复制原作表达。

本报告基于对 JAR ZIP 目录、class 常量池、方法签名、方法长度及原包说明的静态解析；尚未运行游戏。首次 CFR 与 javap 工作流（run 48246951145）已成功，完整输出尚未逐个审查。推断不等同于已验证算法。

## 深入研究
- [第一阶段核心机制](PHASE1_CORE_MECHANICS.md)
- [第二阶段完整系统与机关](PHASE2_GAME_SYSTEMS.md)
- [研究总览与新游戏需求输入](RESEARCH_OVERVIEW.md)

- [运动基准数据](MOTION_BASELINE.md)
- [第四阶段：18关解析与难度设计](PHASE4_LEVEL_ANALYSIS.md)
- [关卡统计复现脚本](analyze-levels.py)

- [第五阶段：特殊机关、资源与音频专项](PHASE5_SPECIAL_RESEARCH.md)

- [第六阶段：角色、流程、存档与显示](PHASE6_FLOW_RESEARCH.md)
- [第七阶段：实际音频播放与时序](PHASE7_AUDIO_RESEARCH.md)

- [第八阶段：全部关卡推进覆盖](PHASE8_TRAVERSAL_RESEARCH.md)

## 当前研究状态（2026-12-09）
阶段一至八已完成计划内静态与动态专项：18关逐关真实逻辑通关、21类机关、流程持久化与10项音频播放。早期章节中的未运行或待覆盖为当时历史状态；最新结论以 [研究总览](RESEARCH_OVERVIEW.md) 和 [第八阶段](PHASE8_TRAVERSAL_RESEARCH.md) 为准。模拟器加速测试不是连续正式模式全程人工通关，真机声光触觉延迟待新游戏真机测试。原始 JAR 未修改，新游戏尚未开发。
