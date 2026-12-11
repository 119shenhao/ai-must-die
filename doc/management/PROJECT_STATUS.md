# 项目状态与交接
2026-12-11。基线源码提交 2e946d10160fb4481210567e9baca25203de933b。
已实现：TypeScript/Vite、WebGL2 几何渲染、120Hz 固定步长、12段位置约束绳索（当前实验实现值，非最终规格）、升降控制、指针输入、音频生命周期（尚无声音资源）、浏览器本地存储接口、几何占位美术、简易位置约束。四项逻辑测试。[首次 Game CI](https://github.com/119shenhao/ai-must-die/actions/runs/48452173449) 测试、构建及产物上传成功。
未实现：真正机器人刚体骨骼、机关碰撞与破坏、关卡计分、完整 UI、音效资源、原生壳和商业化。未做 GPU 浏览器自动化和真机验收；缺 lockfile。原版研究完成范围见[研究索引](../j2me/Happy-Tree-Friends-Flippy-s-Flying-Frenzy_J2ME_EN_v105/README.md)。
下一步：依据 [需求索引](../design/GAME_REQUIREMENTS.md) 逐项确认飞行、绳索、机器人与机关规则，然后实施核心物理切片。未决参数不擅定。
交接记录模板：日期、任务/需求ID、分支/SHA、已完成、未完成、测试证据、风险与阻塞、下一步。每次任务结束更新本页。
2026-12-11 文档重构：产品规则按专题唯一维护；实施基线合并进架构、实现规范和项目状态；早期研究摘要合并进研究索引与专项报告，保留原始证据。本次不修改游戏源码。

2026-12-11 跨会话交接与项目约束：强化 AGENTS 接手门禁，新增独立 Project Guard 静态检查及其测试规范。游戏源码和既有 Game CI 不变。首次 Project Guard 执行结果以对应 Actions 记录为准；ChatGPT 项目指令与分支强制保护须另行确认，不能假定已经配置。

2026-12-11 A01 美术风格可替换性：用户在需求讨论中明确批准作为硬性架构要求。权威正文见[引擎架构 A01](../development/ENGINE_ARCHITECTURE.md)，验收见[测试规范 A01](../development/TESTING_STANDARD.md)。本次仅修改文档，最终美术风格 Q08 仍待确认，游戏源码与既有技术栈不变；实现及验收未执行。下一步在核心物理切片阶段落实并验证表现层与模拟边界。文档检查以本次提交差异及 Project Guard 结果为准。

2026-12-11 G01/Q01 灰模验证：用户批准先做可操作灰模再选美术。main 基线 a7b55b4；新增独立灰模模拟与几何渲染模块、循环测试路线、简化 AABB 接触计数及闪光、暂停/重置、首次触摸开始、保持画面比例；绳索增加实验横向受力以呈现摆动。权威需求见[操作](../design/PORTRAIT_GAMEPLAY.md)。未完成正式关节、碰撞解算、损伤、计分或关卡；实验参数不得当作已确认规格。CI 结果以对应提交 Actions 为准，视觉及真机手感待用户验收。下一步据实际运行画面调整比例与视野，再比较美术。

2026-12-11 灰模在线预览：用户批准 GitHub Pages 发布；新增 [Pages 工作流](../../.github/workflows/pages.yml)，仅 main 构建测试通过后发布 dist/，保留手动触发；不发布原版研究或其他仓库文件。配置提交 5ee6eb5，首次运行 [48733707039](https://github.com/119shenhao/ai-must-die/actions/runs/48733707039)。首次运行因 Pages 未启用失败；用户随后开启 GitHub Actions 发布源，同一运行第2次尝试 build/deploy 均成功。手机运行仍须实际验收。灰模源码不变。

2026-12-11 G01/Q01 横竖屏灰模对比：基线 main d53e6f5；用户要求新增横屏实验并保留竖屏。默认入口 https://119shenhao.github.io/ai-must-die/ ，横屏入口 https://119shenhao.github.io/ai-must-die/?view=landscape 。共享原模拟与关卡；仅扩大镜头及渲染可见范围并适配 HUD 容器，不改变正式竖屏需求或物理参数。新增视野与模拟一致性回归测试。实际 CI/发布以本次提交对应 Actions 为准，手机体验及最终方向待用户确认。

2026-12-11 G01/Q01 横屏自适应：基线 main 54c0b96，上一版 Game CI、Project Guard 和 Pages 发布已成功（Pages #48742059031）。用户要求消除固定16:9造成的横屏黑边。本次横屏按画布实际宽高比更新 WebGL 投影，保持720逻辑高度、等比物体和载具25%横向位置，HUD 适配安全区；竖屏入口及物理不变。增加相机比例和超宽视野回归测试。具体规范见[操作](../design/PORTRAIT_GAMEPLAY.md)，实际发布及真机验收以对应证据为准。

2026-12-11 G01/Q01 近景横屏对比：基线 main 9c3009b，上一版 Game CI、Project Guard、Pages #48742624032 成功。用户反馈原两种视野过短/过长并批准新镜头实验。新增 https://119shenhao.github.io/ai-must-die/?view=near ，保留旧入口，参数及验收见[操作专题](../design/PORTRAIT_GAMEPLAY.md)。实现等比近景、纵向取景及机关边缘提示、独立实验滚动速度；新增镜头和物理回归测试。实际 CI/部署以本提交对应 Actions 为准，手机手感及最终方向待确认。
