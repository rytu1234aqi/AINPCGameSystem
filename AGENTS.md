# AGENTS.md — 游戏 NPC 对话树与任务剧情智能生成系统

> 本文件面向 AI 编程助手。如果你从未接触过本项目，请先阅读本文件。

---

## 项目概述

本项目名为「基于 Spring Boot 的游戏 NPC 对话树与任务剧情智能生成系统」，是一个面向游戏策划与游戏内容生产场景的智能化辅助系统。项目当前状态为**文档与教程阶段**，目录下仅包含设计文档和分步开发教程，**尚未包含实际可运行的源代码**。开发者需要按照教程逐步实现。

项目核心目标：
- 管理游戏中的 NPC 角色、世界观设定、任务剧情和对话树结构；
- 结合大语言模型能力，根据结构化的 NPC/世界观/任务信息构造 Prompt；
- 引导 AI 按指定 JSON 格式输出内容，后端解析后保存到数据库，形成可管理、可编辑、可追溯的游戏剧情数据；
- 最终形成一个完整、可运行、可用于 Java 课程设计的综合性项目。

**核心定位**：不是简单的 AI 聊天机器人，而是将大模型嵌入到游戏剧情生产流程中的结构化内容管理平台。

---

## 当前项目结构

```
AINPCGameSystem/
├── AI_Game_NPC_System_README.md   # 系统完整设计文档（需求、架构、数据库、接口、Prompt 等）
├── TUTORIAL.md                    # 从零开始的分步开发教程（共 10 个阶段）
└── AGENTS.md                      # 本文件
```

**注意**：当前不存在 `src/`、`pom.xml`、`application.properties` 或任何配置文件。所有技术细节均以文档形式存在于上述两个 Markdown 文件中。

---

## 技术栈

### 后端（文档规划）

| 技术 | 说明 |
|------|------|
| Java 17+ | 开发语言 |
| Spring Boot 3.x | Web 应用框架 |
| Spring Web | REST API / 页面控制器 |
| MyBatis-Plus 3.5.5 | 数据库 CRUD 简化 |
| MySQL 8.0 | 关系型数据库 |
| Lombok | 实体类代码简化 |
| Jackson (含 jsr310) | JSON 序列化/反序列化 |
| Maven | 依赖管理与构建 |

### 前端（推荐方案）

| 技术 | 说明 |
|------|------|
| Thymeleaf | 服务端模板引擎（适合课设快速完成） |
| Bootstrap / 自定义 CSS | 页面样式 |
| HTML5 | 基础页面 |

> 文档中也提供了前后端分离方案（Vue + Axios + Element Plus），但课程设计推荐使用 Thymeleaf 方案。

### AI 接入（推荐方案）

| 方案 | 说明 | 难度 |
|------|------|------|
| 直接 HTTP 调用大模型 API | 课设首选，先用固定 JSON 模拟，再接入真实 API | 低 |
| Spring AI | 与 Spring Boot 结合更规范 | 中 |
| LangChain4j | Java 生态大模型应用框架 | 中 |
| Ollama 本地模型 | 本地运行，避免 API 成本 | 中 |

---

## 系统架构设计（文档规划）

采用经典三层架构：

```
用户浏览器
    ↓
Controller 层（接收请求，返回页面或 JSON）
    ↓
Service 层（业务逻辑，含 AI 调用与 JSON 解析）
    ↓
Mapper 层（MyBatis-Plus 操作数据库）
    ↓
MySQL 数据库
```

AI 调用链路：
```
Service → AI Client → 大模型 API
```

### 规划中的后端包结构

```
com.example.aigamenpc
├── AiGameNpcApplication.java
├── config/               # WebConfig 等配置
├── controller/           # NpcController, QuestController, AiGenerateController 等
├── service/              # 业务接口
├── service.impl/         # 业务实现
├── mapper/               # MyBatis-Plus Mapper 接口
├── entity/               # 数据库实体类
├── dto/                  # 数据传输对象（请求/响应）
├── enums/                # QuestStatus, GenerateType 等枚举
└── client/               # AiClient（调用大模型）
```

---

## 数据库设计（文档规划）

数据库名：`ai_game_npc_system`，字符集 `utf8mb4`。

共 7 张表：

| 表名 | 说明 |
|------|------|
| `user` | 用户表（登录/注册） |
| `npc` | NPC 角色表（姓名、身份、性格、阵营、背景、说话风格等） |
| `world_setting` | 世界观设定表（世界名称、时代背景、势力、冲突、风格等） |
| `quest` | 任务表（名称、类型、背景、目标、状态等，关联 NPC 和世界观） |
| `dialogue_node` | 对话节点表（NPC 台词、是否开场节点） |
| `dialogue_choice` | 玩家选项表（选项文本、NPC 回应、下一节点 ID） |
| `ai_generate_record` | AI 生成记录表（类型、输入、Prompt、结果、是否采纳、版本号） |

---

## 核心功能模块

1. **用户模块** — 注册、登录、退出（简化版可只做单用户登录）
2. **NPC 管理模块** — NPC 的增删改查
3. **世界观管理模块** — 世界观设定的增删改查
4. **任务管理模块** — 任务的增删改查，关联 NPC 和世界观
5. **对话树管理模块** — 查看和管理 NPC 对话分支结构
6. **AI 生成模块** — 根据 NPC + 世界观 + 任务信息，调用 AI 生成任务剧情或对话树
7. **AI 生成记录模块** — 保存每次生成的输入、Prompt 和输出，支持追溯和版本管理
8. **首页统计模块** — 展示 NPC 数量、世界观数量、任务数量、AI 生成次数

---

## 开发约定与规范（基于文档）

### 代码组织
- 实体类使用 Lombok `@Data` 注解；主键使用 `@TableId(type = IdType.AUTO)`。
- Service 层采用「接口 + 实现类」模式，实现类放在 `service.impl` 包下。
- Mapper 接口继承 `BaseMapper<T>`，并标注 `@Mapper`。
- 启动类标注 `@MapperScan("com.example.aigamenpc.mapper")`。
- DTO 用于 AI 生成请求和结果传输；枚举用于任务状态和生成类型。

### 任务状态机
任务状态流转必须严格遵守以下规则，非法流转应抛出异常：

```
NOT_STARTED（未触发）
    ↓
TRIGGERED（已触发）
    ↓
IN_PROGRESS（进行中）
    ↓      ↓
READY_SUBMIT（可提交）  FAILED（已失败）
    ↓
COMPLETED（已完成）
```

### AI 生成规范
- **必须要求 AI 输出严格 JSON**，禁止输出解释性文字；
- 后端使用 Jackson 解析 JSON，解析失败需抛出明确异常；
- 开发阶段建议先用固定 JSON 模拟 AI 返回，确保解析和数据库保存流程跑通后，再接入真实 API；
- 每次 AI 生成必须保存记录到 `ai_generate_record` 表。

### Prompt 设计原则
- Prompt 中必须包含世界观、NPC 设定、任务信息等结构化输入；
- 必须在 Prompt 中明确要求 JSON 字段名和格式；
- 任务生成要求 AI 从限定类型（主线/支线/探索/收集/对话/战斗）中选择。

---

## 构建与运行（按教程实施后的预期命令）

由于当前项目为纯文档状态，尚无实际构建脚本。按教程完成开发后，预期的构建与运行方式如下：

### 环境准备
- JDK 17+
- Maven 3.9+
- MySQL 8.0（本地服务需启动）
- IntelliJ IDEA（推荐）

### 数据库初始化
```sql
CREATE DATABASE ai_game_npc_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
-- 然后执行文档中提供的建表 SQL
```

### 项目构建与启动
```bash
# 在 IDEA 中运行，或使用 Maven
mvn spring-boot:run
```

### 访问地址
- 首页：`http://localhost:8080`
- 各模块页面路径遵循 Controller 中定义的 `@RequestMapping`

---

## 测试策略（基于文档）

本项目为课程设计性质，文档中建议的测试方式：

1. **功能测试**：逐个验证 NPC、世界观、任务的增删改查页面是否正常；
2. **状态机测试**：验证任务状态必须按规则流转，非法流转被阻止；
3. **AI 生成测试**：
   - 先用固定 JSON 模拟，验证解析和保存流程；
   - 再接入真实 API，验证 Prompt 效果和 JSON 格式稳定性；
4. **数据完整性测试**：验证 AI 生成后，任务/对话树/生成记录三张表数据一致性；
5. **异常测试**：AI 返回非 JSON 时的错误提示、数据库连接失败处理等。

---

## 安全与注意事项

1. **数据库密码**：`application.properties` 中配置的 MySQL 密码为示例（如 `123456`），实际部署需修改；
2. **AI API Key**：接入真实大模型时，API Key 不应硬编码提交到版本控制；
3. **用户密码**：简化版课设中用户密码未提及加密，若扩展为多用户系统，建议增加加密存储；
4. **SQL 注入**：使用 MyBatis-Plus 的 `BaseMapper` 方法可有效避免基础 SQL 注入风险。

---

## 文档索引

| 文件 | 内容 | 用途 |
|------|------|------|
| `AI_Game_NPC_System_README.md` | 项目背景、目标、技术栈、数据库设计、接口设计、Prompt 模板、答辩指南等 | 整体设计与参考 |
| `TUTORIAL.md` | 从环境准备到系统完成的 10 个阶段分步教程，含完整代码片段 | 开发实施手册 |

---

## 语言

本项目所有文档、注释、页面文案均使用**中文**。AI 助手在处理代码注释和文档时，应保持中文。
