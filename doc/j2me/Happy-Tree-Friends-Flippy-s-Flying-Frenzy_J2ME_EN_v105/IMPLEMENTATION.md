# 实现分解（静态解析）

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

## 后续验证步骤
1. 用 CFR 反编译后，对照 javap 确认 i.keyPressed / keyReleased 的状态位、MIDlet.run 的循环间隔。
2. 从 h 和 l 的调用关系追踪位置、速度、加速度、角度、整数缩放和时间步；确认绳索是否真实模拟、角度查表还是动画近似。不要根据类名直接认定算法。
3. 从 c 的布尔方法与 l.a(JJLc;IZ)Z 的调用点还原接触几何及伤害判定、重复接触冷却、碰撞顺序。
4. 从 k 的 DataInputStream 读取顺序追踪关卡文件头、记录长度、坐标和类型；抽样比较 REAL-LEVEL1/18。
5. 从 e、l 追踪分数、生命、连击计时、通关条件和重置逻辑；记录状态迁移。
6. 在兼容模拟器逐帧测试上升、下降、摆幅、速度、障碍接触和连击；输出独立测试用例。当前未完成这些验证。
