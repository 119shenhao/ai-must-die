# AI 开发协作规范
新会话先读 README、本文、GAME_REQUIREMENTS、ENGINE_ARCHITECTURE、TECHNICAL_SPECIFICATION、PROJECT_STATUS 和任务相关专题，核对分支和实际源码。不得用聊天记忆替代仓库。
用户确认优先；玩法以设计专题为权威，需求总表负责追踪，技术以架构文档为准，进度以代码和验收证据为准。冲突须报告。区分已确认、暂定实验、待决定与实现、验收状态。
固定 TypeScript、Vite、原生 WebGL2、HTML/CSS、Web Audio、Pointer Events、自研物理方向。禁止 Canvas 2D 游戏绘制、通用渲染/游戏/UI 框架及未经批准的物理库；技术栈变更须用户明确批准。原版代码与素材不得进入发行包。
每项任务明确需求编号、范围、验收；不夹带无关改动，不覆盖他人修改，不提交密钥。保持模拟与渲染分离，固定时间步，可重复测试。
需求确认后同步专题和索引，记录日期、确认依据、影响、验收；新增文档同步 README。未决玩法不得擅定，可逆实验注明暂定。
代码改动运行 npm test、npm run build 和专项测试，真机及视觉另验；文档变更核对链接与差异。提交后核对远端 SHA、适用 CI 和产物，不能确认则如实报告。结束更新 PROJECT_STATUS 的完成项、证据、阻塞、下一步。