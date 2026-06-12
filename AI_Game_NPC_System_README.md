# 基于 Spring Boot 的游戏 NPC 对话树与任务剧情智能生成系统

## 1. 项目简介

本项目是一个面向游戏策划与游戏内容生产场景的智能化辅助系统，主要用于管理游戏中的 NPC 角色、世界观设定、任务剧情、对话树结构，并结合大模型能力自动生成 NPC 对话、任务剧情和剧情分支内容。

本系统不是简单的 AI 聊天机器人，而是将大模型能力嵌入到游戏剧情生产流程中。系统通过结构化的 NPC 设定、世界观设定和任务信息构造 Prompt，引导 AI 输出符合游戏设定的结构化内容，再由后端解析并保存到数据库中，形成可管理、可编辑、可追溯的游戏剧情数据。

项目适合作为 Java Web 课程设计，能够体现 Spring Boot 后端开发、数据库设计、业务模块设计、AI 接口调用、JSON 解析、任务状态机、对话树建模等综合能力。

---

## 2. 项目名称

**基于 Spring Boot 的游戏 NPC 对话树与任务剧情智能生成系统**

可选项目名称：

- 基于 Java 与大模型的游戏剧情内容智能生成系统
- 基于 Spring Boot 的 NPC 对话树与任务剧情生成平台
- 面向角色扮演游戏的 NPC 对话与任务剧情智能生成系统

---

## 3. 项目背景

随着开放世界游戏、角色扮演游戏和剧情向游戏的发展，游戏中的 NPC 数量、任务数量和剧情文本规模不断增加。传统游戏内容生产主要依赖策划人员手工编写 NPC 台词、任务描述、玩家选项和剧情分支，存在以下问题：

1. 内容生产效率较低；
2. NPC 设定容易前后不一致；
3. 支线任务和对话分支编写成本较高；
4. 不同策划人员生成的文本风格不统一；
5. 游戏剧情内容难以结构化管理。

大语言模型具有较强的文本生成、角色扮演和内容组织能力，可以辅助游戏策划生成 NPC 对话、任务剧情、角色背景和剧情分支。但如果只是简单调用 AI 生成一段文本，系统价值有限，也难以满足课程设计对系统完整性的要求。

因此，本项目设计了一个完整的游戏剧情内容管理平台，将 NPC、世界观、任务、对话树、玩家选项、任务状态机和 AI 生成记录结合起来，实现从数据管理到 AI 内容生成再到结构化保存的完整流程。

---

## 4. 项目目标

本项目的主要目标如下：

1. 实现 NPC 角色信息的增删改查；
2. 实现游戏世界观设定的管理；
3. 实现任务剧情的管理；
4. 实现任务状态机，支持任务状态流转；
5. 实现 NPC 对话树结构的管理；
6. 接入 AI 大模型，根据世界观、NPC 和任务信息生成对话树；
7. 接入 AI 大模型，根据世界观和 NPC 信息生成任务剧情；
8. 保存 AI 生成记录，支持后续查看和版本追踪；
9. 提供 Web 页面或接口用于系统演示；
10. 形成一个完整、可运行、可答辩的 Java 课程设计项目。

---

## 5. 项目核心卖点

本项目相比普通管理系统，有以下特点：

### 5.1 不是普通 CRUD 系统

普通课设往往是学生管理系统、图书管理系统、商品管理系统等，本项目面向游戏剧情生产场景，具有更明确的业务特色。

### 5.2 不是简单 AI 聊天机器人

系统不是让用户直接和 AI 聊天，而是将 AI 作为内容生成引擎，服务于 NPC 对话树和任务剧情生成。

### 5.3 AI 输出结构化

系统要求 AI 按指定 JSON 格式输出内容，后端解析 JSON 后保存到数据库中，而不是直接展示一段文本。

### 5.4 包含游戏系统设计

系统设计了 NPC、世界观、任务、对话节点、玩家选项等对象，能够体现游戏策划和游戏系统建模能力。

### 5.5 包含任务状态机

任务模块不是简单保存文本，而是设计了任务状态流转机制，支持任务从未触发到完成或失败的生命周期管理。

---

## 6. 技术栈

### 6.1 后端技术

| 技术 | 说明 |
|---|---|
| Java | 后端主要开发语言 |
| Spring Boot | 快速构建 Java Web 应用 |
| Spring Web | 提供 Controller 和 REST API |
| MyBatis-Plus | 简化数据库 CRUD 操作 |
| MySQL | 存储 NPC、任务、对话树等数据 |
| Lombok | 简化实体类代码 |
| Jackson | JSON 序列化和反序列化 |
| Validation | 参数校验 |
| Maven | 项目依赖管理 |

### 6.2 前端技术

可选方案一：简单稳定版

| 技术 | 说明 |
|---|---|
| Thymeleaf | 服务端模板引擎 |
| Bootstrap | 页面样式 |
| HTML/CSS/JavaScript | 基础页面开发 |

可选方案二：前后端分离版

| 技术 | 说明 |
|---|---|
| Vue | 前端框架 |
| Axios | 调用后端 API |
| Element Plus | UI 组件库 |

如果只是 Java 课程设计，推荐使用：

```text
Spring Boot + Thymeleaf + MySQL + MyBatis-Plus
```

这样更容易按时完成。

### 6.3 AI 接入方案

可以选择以下任意一种：

| 方案 | 说明 | 难度 |
|---|---|---|
| 直接 HTTP 调用大模型 API | 最简单，适合课设 | 低 |
| Spring AI | 和 Spring Boot 结合更规范 | 中 |
| LangChain4j | Java 生态下的大模型应用框架 | 中 |
| Ollama 本地模型 | 可以本地运行模型，避免 API 成本 | 中 |

课程设计推荐优先使用：

```text
直接 HTTP 调用大模型 API
```

等系统跑通后，再考虑升级为 Spring AI 或 LangChain4j。

---

## 7. 系统角色

本系统可以设计为单用户系统，也可以设计为多用户系统。

### 7.1 简化版角色

| 角色 | 权限 |
|---|---|
| 用户 | 管理 NPC、世界观、任务，调用 AI 生成内容 |

### 7.2 完整版角色

| 角色 | 权限 |
|---|---|
| 管理员 | 用户管理、数据管理、AI 生成记录管理 |
| 游戏策划 | NPC 管理、世界观管理、任务管理、AI 生成 |
| 查看者 | 查看任务和对话内容 |

课程设计建议使用简化版即可。

---

## 8. 系统功能模块

系统主要包含以下模块：

```text
1. 用户模块
2. NPC 管理模块
3. 世界观管理模块
4. 任务管理模块
5. 对话树管理模块
6. AI 生成模块
7. AI 生成记录模块
8. 首页统计模块
```

---

## 9. 功能模块详细说明

### 9.1 用户模块

用户模块用于系统登录和基本身份管理。

#### 功能列表

- 用户注册
- 用户登录
- 用户退出
- 用户信息查看

#### 简化建议

如果课程设计时间紧，可以先不做复杂权限，只做一个简单登录页面。

#### 用户表字段

| 字段名 | 类型 | 说明 |
|---|---|---|
| id | BIGINT | 用户 ID |
| username | VARCHAR | 用户名 |
| password | VARCHAR | 密码 |
| nickname | VARCHAR | 昵称 |
| role | VARCHAR | 角色 |
| create_time | DATETIME | 创建时间 |
| update_time | DATETIME | 更新时间 |

---

### 9.2 NPC 管理模块

NPC 管理模块用于维护游戏中的角色设定，是 AI 生成对话和任务的重要输入数据。

#### 功能列表

- 新增 NPC
- 编辑 NPC
- 删除 NPC
- 查询 NPC 列表
- 查看 NPC 详情

#### NPC 信息包括

- NPC 名称
- 身份
- 性格
- 阵营
- 背景故事
- 说话风格
- 所在地点
- 与玩家关系

#### 示例数据

```text
姓名：林照
身份：古城守夜人
性格：沉默、谨慎、有秘密
阵营：守城者
背景：年轻时参与过西城门失守事件
说话风格：短句、含蓄、带有警告意味
所在地：西城门
与玩家关系：陌生但有所试探
```

---

### 9.3 世界观管理模块

世界观管理模块用于维护游戏背景设定，为 AI 生成内容提供上下文约束。

#### 功能列表

- 新增世界观
- 编辑世界观
- 删除世界观
- 查询世界观列表
- 查看世界观详情

#### 世界观信息包括

- 世界名称
- 时代背景
- 主要势力
- 核心冲突
- 重要地点
- 历史事件
- 禁忌设定
- 整体风格

#### 示例数据

```text
世界名称：云麓古城
时代背景：架空古代
主要势力：守城者、商旅会、旧王族
核心冲突：古城封印即将破裂，各势力争夺碑文线索
重要地点：西城门、旧王陵、碑文塔、地下水道
历史事件：三十年前西城门失守，旧王族消失
整体风格：悬疑、古风、克制、带有宿命感
```

#### 答辩说明

可以这样解释：

> 世界观模块用于约束 AI 生成内容，使 NPC 对话和任务剧情不会脱离游戏背景，从而提高生成内容的一致性。

---

### 9.4 任务管理模块

任务管理模块用于维护游戏任务信息，并支持任务状态流转。

#### 功能列表

- 新增任务
- 编辑任务
- 删除任务
- 查询任务列表
- 查看任务详情
- 修改任务状态
- 根据 NPC 和世界观生成任务剧情

#### 任务信息包括

- 任务名称
- 任务类型
- 任务背景
- 任务目标
- 前置条件
- 完成条件
- 失败条件
- 任务奖励
- 关联 NPC
- 关联世界观
- 当前状态

#### 任务类型

```text
主线任务
支线任务
探索任务
收集任务
对话任务
战斗任务
```

#### 任务状态

```text
未触发
已触发
进行中
可提交
已完成
已失败
```

#### 任务状态机

```text
NOT_STARTED
     ↓
TRIGGERED
     ↓
IN_PROGRESS
   ↓      ↓
READY_SUBMIT  FAILED
   ↓
COMPLETED
```

状态说明：

| 状态 | 说明 |
|---|---|
| NOT_STARTED | 任务尚未触发 |
| TRIGGERED | 任务已触发，但尚未正式进行 |
| IN_PROGRESS | 任务进行中 |
| READY_SUBMIT | 任务条件已满足，可提交 |
| COMPLETED | 任务已完成 |
| FAILED | 任务失败 |

---

### 9.5 对话树管理模块

对话树模块用于管理 NPC 与玩家之间的剧情对话。

普通对话只是一段文本，而对话树是一种分支结构：

```text
NPC 台词
  ├── 玩家选项 A → NPC 回应 A
  ├── 玩家选项 B → NPC 回应 B
  └── 玩家选项 C → NPC 回应 C
```

#### 功能列表

- 查看某个任务下的对话树
- AI 生成 NPC 对话树
- 保存 NPC 开场白
- 保存玩家选项
- 保存 NPC 回应
- 编辑对话内容
- 删除对话节点

#### 对话树示例

```text
NPC：你不该在这个时候来西城门。

玩家选项 A：这里发生过什么？
NPC 回应 A：三十年前，这里死过很多人。

玩家选项 B：我只是路过。
NPC 回应 B：路过的人不会盯着城墙上的裂痕看。

玩家选项 C：你在隐瞒什么？
NPC 回应 C：有些事，知道得越早，死得越快。
```

---

### 9.6 AI 生成模块

AI 生成模块是本系统的核心模块。

#### 功能列表

- AI 生成 NPC 对话树
- AI 生成任务剧情
- AI 生成 NPC 背景故事
- AI 生成任务奖励
- AI 生成剧情分支

课程设计最少需要完成：

```text
1. AI 生成 NPC 对话树
2. AI 生成任务剧情
```

#### AI 生成流程

```text
用户选择 NPC、世界观、任务
        ↓
后端读取数据库中的结构化信息
        ↓
系统拼接 Prompt
        ↓
调用大模型 API
        ↓
AI 返回 JSON 格式结果
        ↓
后端解析 JSON
        ↓
保存到数据库
        ↓
页面展示生成结果
```

---

### 9.7 AI 生成记录模块

AI 生成记录模块用于保存每一次 AI 生成的输入、Prompt 和输出结果。

#### 功能列表

- 查询 AI 生成记录
- 查看生成详情
- 查看 Prompt 内容
- 查看 AI 原始输出
- 标记是否采纳
- 删除生成记录

#### 保存内容

- 生成类型
- 输入内容
- Prompt 内容
- AI 输出结果
- 是否采纳
- 版本号
- 创建时间

#### 作用

1. 方便调试 AI 生成效果；
2. 支持生成内容追溯；
3. 支持同一任务生成多个版本；
4. 防止 AI 内容直接进入正式剧情库。

---

## 10. 系统架构设计

### 10.1 分层架构

系统采用经典三层架构：

```text
Controller 层：接收请求，返回页面或 JSON
Service 层：处理业务逻辑
Mapper 层：操作数据库
Database：MySQL 数据库
AI Client：调用大模型接口
```

### 10.2 架构图

```text
用户浏览器
   ↓
Controller
   ↓
Service
   ↓
Mapper
   ↓
MySQL 数据库

Service
   ↓
AI Client
   ↓
大模型 API
```

### 10.3 后端包结构

```text
src/main/java/com/example/aigamenpc
│
├── AiGameNpcApplication.java
│
├── controller
│   ├── NpcController.java
│   ├── WorldSettingController.java
│   ├── QuestController.java
│   ├── DialogueController.java
│   └── AiGenerateController.java
│
├── service
│   ├── NpcService.java
│   ├── WorldSettingService.java
│   ├── QuestService.java
│   ├── DialogueService.java
│   └── AiGenerateService.java
│
├── service.impl
│   ├── NpcServiceImpl.java
│   ├── WorldSettingServiceImpl.java
│   ├── QuestServiceImpl.java
│   ├── DialogueServiceImpl.java
│   └── AiGenerateServiceImpl.java
│
├── mapper
│   ├── NpcMapper.java
│   ├── WorldSettingMapper.java
│   ├── QuestMapper.java
│   ├── DialogueNodeMapper.java
│   ├── DialogueChoiceMapper.java
│   └── AiGenerateRecordMapper.java
│
├── entity
│   ├── User.java
│   ├── Npc.java
│   ├── WorldSetting.java
│   ├── Quest.java
│   ├── DialogueNode.java
│   ├── DialogueChoice.java
│   └── AiGenerateRecord.java
│
├── dto
│   ├── DialogueGenerateRequest.java
│   ├── QuestGenerateRequest.java
│   ├── DialogueTreeDTO.java
│   └── QuestGenerateResultDTO.java
│
├── enums
│   ├── QuestStatus.java
│   └── GenerateType.java
│
├── config
│   └── WebConfig.java
│
└── client
    └── AiClient.java
```

---

## 11. 数据库设计

### 11.1 数据库名称

```sql
CREATE DATABASE ai_game_npc_system DEFAULT CHARACTER SET utf8mb4;
USE ai_game_npc_system;
```

---

### 11.2 user 用户表

```sql
CREATE TABLE user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    username VARCHAR(100) NOT NULL COMMENT '用户名',
    password VARCHAR(255) NOT NULL COMMENT '密码',
    nickname VARCHAR(100) COMMENT '昵称',
    role VARCHAR(50) DEFAULT 'USER' COMMENT '角色',
    create_time DATETIME COMMENT '创建时间',
    update_time DATETIME COMMENT '更新时间'
) COMMENT='用户表';
```

---

### 11.3 npc NPC 表

```sql
CREATE TABLE npc (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT 'NPC ID',
    name VARCHAR(100) NOT NULL COMMENT 'NPC名称',
    identity VARCHAR(100) COMMENT '身份',
    personality VARCHAR(255) COMMENT '性格',
    faction VARCHAR(100) COMMENT '阵营',
    background TEXT COMMENT '背景故事',
    speech_style VARCHAR(255) COMMENT '说话风格',
    location VARCHAR(100) COMMENT '所在地点',
    relation_with_player VARCHAR(255) COMMENT '与玩家关系',
    create_time DATETIME COMMENT '创建时间',
    update_time DATETIME COMMENT '更新时间'
) COMMENT='NPC角色表';
```

---

### 11.4 world_setting 世界观表

```sql
CREATE TABLE world_setting (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '世界观ID',
    name VARCHAR(100) NOT NULL COMMENT '世界名称',
    era_background TEXT COMMENT '时代背景',
    main_factions TEXT COMMENT '主要势力',
    core_conflict TEXT COMMENT '核心冲突',
    important_locations TEXT COMMENT '重要地点',
    history_events TEXT COMMENT '历史事件',
    forbidden_rules TEXT COMMENT '禁忌设定',
    style VARCHAR(255) COMMENT '整体风格',
    create_time DATETIME COMMENT '创建时间',
    update_time DATETIME COMMENT '更新时间'
) COMMENT='世界观设定表';
```

---

### 11.5 quest 任务表

```sql
CREATE TABLE quest (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '任务ID',
    title VARCHAR(100) NOT NULL COMMENT '任务名称',
    quest_type VARCHAR(50) COMMENT '任务类型',
    background TEXT COMMENT '任务背景',
    objective TEXT COMMENT '任务目标',
    precondition_text TEXT COMMENT '前置条件',
    completion_condition TEXT COMMENT '完成条件',
    failure_condition TEXT COMMENT '失败条件',
    reward TEXT COMMENT '任务奖励',
    npc_id BIGINT COMMENT '关联NPC ID',
    world_id BIGINT COMMENT '关联世界观ID',
    status VARCHAR(50) DEFAULT 'NOT_STARTED' COMMENT '任务状态',
    create_time DATETIME COMMENT '创建时间',
    update_time DATETIME COMMENT '更新时间'
) COMMENT='任务表';
```

---

### 11.6 dialogue_node 对话节点表

```sql
CREATE TABLE dialogue_node (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '对话节点ID',
    npc_id BIGINT COMMENT 'NPC ID',
    quest_id BIGINT COMMENT '任务ID',
    node_title VARCHAR(100) COMMENT '节点标题',
    npc_line TEXT COMMENT 'NPC台词',
    is_start TINYINT DEFAULT 0 COMMENT '是否为开始节点',
    create_time DATETIME COMMENT '创建时间',
    update_time DATETIME COMMENT '更新时间'
) COMMENT='对话节点表';
```

---

### 11.7 dialogue_choice 玩家选项表

```sql
CREATE TABLE dialogue_choice (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '选项ID',
    node_id BIGINT COMMENT '所属对话节点ID',
    choice_text TEXT COMMENT '玩家选项文本',
    npc_response TEXT COMMENT 'NPC回应',
    next_node_id BIGINT COMMENT '下一个节点ID',
    create_time DATETIME COMMENT '创建时间',
    update_time DATETIME COMMENT '更新时间'
) COMMENT='玩家选项表';
```

---

### 11.8 ai_generate_record AI 生成记录表

```sql
CREATE TABLE ai_generate_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '记录ID',
    generate_type VARCHAR(50) COMMENT '生成类型',
    input_text TEXT COMMENT '输入内容',
    prompt_text TEXT COMMENT 'Prompt内容',
    result_text TEXT COMMENT 'AI输出结果',
    adopted TINYINT DEFAULT 0 COMMENT '是否采纳',
    version_no INT DEFAULT 1 COMMENT '版本号',
    create_time DATETIME COMMENT '创建时间'
) COMMENT='AI生成记录表';
```

---

## 12. 实体类设计

### 12.1 Npc 实体类

```java
@Data
public class Npc {
    private Long id;
    private String name;
    private String identity;
    private String personality;
    private String faction;
    private String background;
    private String speechStyle;
    private String location;
    private String relationWithPlayer;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
```

---

### 12.2 WorldSetting 实体类

```java
@Data
public class WorldSetting {
    private Long id;
    private String name;
    private String eraBackground;
    private String mainFactions;
    private String coreConflict;
    private String importantLocations;
    private String historyEvents;
    private String forbiddenRules;
    private String style;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
```

---

### 12.3 Quest 实体类

```java
@Data
public class Quest {
    private Long id;
    private String title;
    private String questType;
    private String background;
    private String objective;
    private String preconditionText;
    private String completionCondition;
    private String failureCondition;
    private String reward;
    private Long npcId;
    private Long worldId;
    private String status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
```

---

### 12.4 DialogueNode 实体类

```java
@Data
public class DialogueNode {
    private Long id;
    private Long npcId;
    private Long questId;
    private String nodeTitle;
    private String npcLine;
    private Integer isStart;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
```

---

### 12.5 DialogueChoice 实体类

```java
@Data
public class DialogueChoice {
    private Long id;
    private Long nodeId;
    private String choiceText;
    private String npcResponse;
    private Long nextNodeId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
```

---

### 12.6 AiGenerateRecord 实体类

```java
@Data
public class AiGenerateRecord {
    private Long id;
    private String generateType;
    private String inputText;
    private String promptText;
    private String resultText;
    private Integer adopted;
    private Integer versionNo;
    private LocalDateTime createTime;
}
```

---

## 13. 枚举设计

### 13.1 QuestStatus 任务状态枚举

```java
public enum QuestStatus {
    NOT_STARTED("未触发"),
    TRIGGERED("已触发"),
    IN_PROGRESS("进行中"),
    READY_SUBMIT("可提交"),
    COMPLETED("已完成"),
    FAILED("已失败");

    private final String desc;

    QuestStatus(String desc) {
        this.desc = desc;
    }

    public String getDesc() {
        return desc;
    }
}
```

---

### 13.2 GenerateType 生成类型枚举

```java
public enum GenerateType {
    DIALOGUE_TREE("对话树生成"),
    QUEST_STORY("任务剧情生成"),
    NPC_BACKGROUND("NPC背景生成"),
    QUEST_REWARD("任务奖励生成");

    private final String desc;

    GenerateType(String desc) {
        this.desc = desc;
    }

    public String getDesc() {
        return desc;
    }
}
```

---

## 14. DTO 设计

### 14.1 DialogueGenerateRequest

```java
@Data
public class DialogueGenerateRequest {
    private Long npcId;
    private Long worldId;
    private Long questId;
}
```

---

### 14.2 DialogueTreeDTO

```java
@Data
public class DialogueTreeDTO {
    private String npcLine;
    private List<ChoiceDTO> choices;

    @Data
    public static class ChoiceDTO {
        private String choiceText;
        private String npcResponse;
    }
}
```

---

### 14.3 QuestGenerateRequest

```java
@Data
public class QuestGenerateRequest {
    private Long npcId;
    private Long worldId;
}
```

---

### 14.4 QuestGenerateResultDTO

```java
@Data
public class QuestGenerateResultDTO {
    private String title;
    private String questType;
    private String background;
    private String objective;
    private String precondition;
    private String completionCondition;
    private String failureCondition;
    private String reward;
}
```

---

## 15. AI Prompt 设计

### 15.1 NPC 对话树生成 Prompt

```text
你是一个游戏剧情策划助手，请根据以下游戏世界观、NPC 设定和任务信息，生成一段 NPC 对话树。

要求：
1. 必须符合世界观设定；
2. 必须符合 NPC 性格和说话风格；
3. 生成 1 句 NPC 开场白；
4. 生成 3 个玩家选项；
5. 每个玩家选项都要有对应 NPC 回应；
6. 不要输出解释文字；
7. 只输出 JSON；
8. JSON 字段名必须严格符合要求。

世界观：
{worldSetting}

NPC 设定：
{npcInfo}

任务信息：
{questInfo}

请严格按照以下 JSON 格式输出：

{
  "npcLine": "NPC 开场白",
  "choices": [
    {
      "choiceText": "玩家选项1",
      "npcResponse": "NPC回应1"
    },
    {
      "choiceText": "玩家选项2",
      "npcResponse": "NPC回应2"
    },
    {
      "choiceText": "玩家选项3",
      "npcResponse": "NPC回应3"
    }
  ]
}
```

---

### 15.2 任务剧情生成 Prompt

```text
你是一个 RPG 游戏任务策划助手，请根据世界观和 NPC 设定生成一个游戏任务。

要求：
1. 任务必须符合世界观；
2. 任务必须和 NPC 背景有关；
3. 任务目标必须清晰；
4. 任务奖励必须合理；
5. 任务类型只能从：主线任务、支线任务、探索任务、收集任务、对话任务、战斗任务 中选择；
6. 不要输出解释文字；
7. 只输出 JSON；
8. JSON 字段名必须严格符合要求。

世界观：
{worldSetting}

NPC 设定：
{npcInfo}

请严格按照以下 JSON 格式输出：

{
  "title": "任务名称",
  "questType": "任务类型",
  "background": "任务背景",
  "objective": "任务目标",
  "precondition": "前置条件",
  "completionCondition": "完成条件",
  "failureCondition": "失败条件",
  "reward": "任务奖励"
}
```

---

## 16. AI 生成业务流程

### 16.1 生成任务剧情流程

```text
用户选择世界观和 NPC
        ↓
系统查询 world_setting 和 npc 表
        ↓
拼接任务生成 Prompt
        ↓
调用大模型 API
        ↓
AI 返回任务 JSON
        ↓
后端使用 Jackson 解析 JSON
        ↓
保存到 quest 表
        ↓
保存到 ai_generate_record 表
        ↓
页面展示生成结果
```

---

### 16.2 生成 NPC 对话树流程

```text
用户选择世界观、NPC 和任务
        ↓
系统查询 world_setting、npc、quest 表
        ↓
拼接对话树生成 Prompt
        ↓
调用大模型 API
        ↓
AI 返回对话树 JSON
        ↓
后端使用 Jackson 解析 JSON
        ↓
保存 NPC 台词到 dialogue_node 表
        ↓
保存玩家选项到 dialogue_choice 表
        ↓
保存生成记录到 ai_generate_record 表
        ↓
页面展示对话树
```

---

## 17. Controller 接口设计

### 17.1 NPC 接口

| 请求方式 | URL | 说明 |
|---|---|---|
| GET | /npc/list | NPC 列表 |
| GET | /npc/{id} | NPC 详情 |
| GET | /npc/add | 新增 NPC 页面 |
| POST | /npc/add | 提交新增 NPC |
| GET | /npc/edit/{id} | 编辑 NPC 页面 |
| POST | /npc/update | 提交编辑 NPC |
| POST | /npc/delete/{id} | 删除 NPC |

---

### 17.2 世界观接口

| 请求方式 | URL | 说明 |
|---|---|---|
| GET | /world/list | 世界观列表 |
| GET | /world/{id} | 世界观详情 |
| GET | /world/add | 新增世界观页面 |
| POST | /world/add | 提交新增世界观 |
| GET | /world/edit/{id} | 编辑世界观页面 |
| POST | /world/update | 提交编辑世界观 |
| POST | /world/delete/{id} | 删除世界观 |

---

### 17.3 任务接口

| 请求方式 | URL | 说明 |
|---|---|---|
| GET | /quest/list | 任务列表 |
| GET | /quest/{id} | 任务详情 |
| GET | /quest/add | 新增任务页面 |
| POST | /quest/add | 提交新增任务 |
| GET | /quest/edit/{id} | 编辑任务页面 |
| POST | /quest/update | 提交编辑任务 |
| POST | /quest/delete/{id} | 删除任务 |
| POST | /quest/{id}/trigger | 触发任务 |
| POST | /quest/{id}/start | 开始任务 |
| POST | /quest/{id}/ready | 设置为可提交 |
| POST | /quest/{id}/complete | 完成任务 |
| POST | /quest/{id}/fail | 任务失败 |

---

### 17.4 AI 生成接口

| 请求方式 | URL | 说明 |
|---|---|---|
| GET | /ai/quest-generate | 任务生成页面 |
| POST | /ai/generate-quest | AI 生成任务 |
| GET | /ai/dialogue-generate | 对话树生成页面 |
| POST | /ai/generate-dialogue | AI 生成对话树 |
| GET | /ai/record/list | AI 生成记录列表 |
| GET | /ai/record/{id} | AI 生成记录详情 |

---

## 18. Service 方法设计

### 18.1 NpcService

```java
public interface NpcService {
    List<Npc> listAll();
    Npc getById(Long id);
    void add(Npc npc);
    void update(Npc npc);
    void deleteById(Long id);
}
```

---

### 18.2 QuestService

```java
public interface QuestService {
    List<Quest> listAll();
    Quest getById(Long id);
    void add(Quest quest);
    void update(Quest quest);
    void deleteById(Long id);
    void changeStatus(Long questId, QuestStatus targetStatus);
}
```

---

### 18.3 AiGenerateService

```java
public interface AiGenerateService {
    QuestGenerateResultDTO generateQuest(QuestGenerateRequest request);
    DialogueTreeDTO generateDialogueTree(DialogueGenerateRequest request);
}
```

---

## 19. 任务状态机实现思路

### 19.1 状态流转规则

```java
private boolean canChange(QuestStatus current, QuestStatus target) {
    if (current == QuestStatus.NOT_STARTED && target == QuestStatus.TRIGGERED) {
        return true;
    }
    if (current == QuestStatus.TRIGGERED && target == QuestStatus.IN_PROGRESS) {
        return true;
    }
    if (current == QuestStatus.IN_PROGRESS && target == QuestStatus.READY_SUBMIT) {
        return true;
    }
    if (current == QuestStatus.READY_SUBMIT && target == QuestStatus.COMPLETED) {
        return true;
    }
    if (current == QuestStatus.IN_PROGRESS && target == QuestStatus.FAILED) {
        return true;
    }
    return false;
}
```

### 19.2 状态修改方法

```java
public void changeStatus(Long questId, QuestStatus targetStatus) {
    Quest quest = questMapper.selectById(questId);
    if (quest == null) {
        throw new RuntimeException("任务不存在");
    }

    QuestStatus current = QuestStatus.valueOf(quest.getStatus());

    if (!canChange(current, targetStatus)) {
        throw new RuntimeException("非法的任务状态流转");
    }

    quest.setStatus(targetStatus.name());
    quest.setUpdateTime(LocalDateTime.now());
    questMapper.updateById(quest);
}
```

---

## 20. AI Client 设计

### 20.1 简化版 AiClient

```java
@Service
public class AiClient {

    public String chat(String prompt) {
        // 这里调用大模型 API
        // 为了前期测试，也可以先返回模拟 JSON
        return """
        {
          "npcLine": "你不该在这个时候来西城门。",
          "choices": [
            {
              "choiceText": "这里发生过什么？",
              "npcResponse": "三十年前，这里死过很多人。"
            },
            {
              "choiceText": "我只是路过。",
              "npcResponse": "路过的人不会盯着城墙上的裂痕看。"
            },
            {
              "choiceText": "你在隐瞒什么？",
              "npcResponse": "有些事，知道得越早，死得越快。"
            }
          ]
        }
        """;
    }
}
```

### 20.2 开发建议

第一阶段可以先返回固定 JSON，确保后端解析和数据库保存流程跑通。

第二阶段再接入真实大模型 API。

这样可以避免一开始被 AI 接口问题卡住。

---

## 21. 页面设计

如果使用 Thymeleaf，建议页面如下：

```text
templates
│
├── index.html
│
├── npc
│   ├── list.html
│   ├── add.html
│   ├── edit.html
│   └── detail.html
│
├── world
│   ├── list.html
│   ├── add.html
│   ├── edit.html
│   └── detail.html
│
├── quest
│   ├── list.html
│   ├── add.html
│   ├── edit.html
│   └── detail.html
│
├── dialogue
│   ├── generate.html
│   └── detail.html
│
└── ai
    ├── quest-generate.html
    ├── dialogue-generate.html
    ├── record-list.html
    └── record-detail.html
```

---

## 22. 首页设计

首页建议展示统计信息：

```text
NPC 数量
世界观数量
任务数量
AI 生成次数
```

首页功能入口：

```text
NPC 管理
世界观管理
任务管理
AI 生成任务
AI 生成对话树
AI 生成记录
```

---

## 23. 开发步骤

### 第 1 阶段：项目初始化

完成内容：

```text
1. 创建 Spring Boot 项目
2. 配置 MySQL 数据库
3. 引入 MyBatis-Plus
4. 创建基础目录结构
5. 启动项目成功
```

---

### 第 2 阶段：数据库建表

完成内容：

```text
1. 创建 ai_game_npc_system 数据库
2. 创建 npc 表
3. 创建 world_setting 表
4. 创建 quest 表
5. 创建 dialogue_node 表
6. 创建 dialogue_choice 表
7. 创建 ai_generate_record 表
```

---

### 第 3 阶段：完成 NPC 管理

完成内容：

```text
1. Npc 实体类
2. NpcMapper
3. NpcService
4. NpcController
5. NPC 列表页面
6. NPC 新增页面
7. NPC 编辑页面
8. NPC 删除功能
```

---

### 第 4 阶段：完成世界观管理

完成内容：

```text
1. WorldSetting 实体类
2. WorldSettingMapper
3. WorldSettingService
4. WorldSettingController
5. 世界观列表页面
6. 世界观新增和编辑页面
```

---

### 第 5 阶段：完成任务管理

完成内容：

```text
1. Quest 实体类
2. QuestMapper
3. QuestService
4. QuestController
5. 任务列表页面
6. 任务新增和编辑页面
7. 任务详情页面
```

---

### 第 6 阶段：完成任务状态机

完成内容：

```text
1. QuestStatus 枚举
2. 状态流转校验
3. 状态修改接口
4. 页面按钮控制状态变化
```

---

### 第 7 阶段：完成 AI 任务生成

完成内容：

```text
1. QuestGenerateRequest
2. QuestGenerateResultDTO
3. 任务生成 Prompt
4. AiClient 调用
5. JSON 解析
6. 保存任务数据
7. 保存 AI 生成记录
```

---

### 第 8 阶段：完成 AI 对话树生成

完成内容：

```text
1. DialogueGenerateRequest
2. DialogueTreeDTO
3. 对话树生成 Prompt
4. AiClient 调用
5. JSON 解析
6. 保存 dialogue_node
7. 保存 dialogue_choice
8. 页面展示对话树
```

---

### 第 9 阶段：完成 AI 生成记录

完成内容：

```text
1. AiGenerateRecord 实体类
2. 生成记录保存
3. 生成记录列表
4. 生成记录详情
5. Prompt 和原始输出查看
```

---

### 第 10 阶段：系统完善和答辩准备

完成内容：

```text
1. 首页统计
2. 页面美化
3. 异常处理
4. 测试数据准备
5. 课设报告
6. 答辩 PPT
7. 演示流程准备
```

---

## 24. 测试数据

### 24.1 世界观测试数据

```text
世界名称：云麓古城

时代背景：
架空古代，一座被群山和迷雾包围的古城。古城曾经是旧王朝的边防重镇，如今只剩下守城者、商旅和寻找遗迹的旅人。

主要势力：
守城者、商旅会、旧王族残部、碑文研究者。

核心冲突：
古城地下封印逐渐松动，不同势力都在寻找记载封印真相的古老碑文。

重要地点：
西城门、旧王陵、碑文塔、地下水道、雾隐街。

历史事件：
三十年前，西城门曾经失守，许多守城者在那场事件中死亡。事件真相被记录在破碎碑文中。

整体风格：
悬疑、古风、克制、带有宿命感。
```

---

### 24.2 NPC 测试数据

```text
姓名：林照
身份：古城守夜人
性格：沉默、谨慎、有秘密
阵营：守城者
背景：
林照年轻时曾参与西城门守卫战，是少数幸存者之一。他知道西城门失守的部分真相，但一直不愿主动提起。
说话风格：
短句、含蓄、带有警告意味。
所在地：西城门
与玩家关系：
初次见面，对玩家保持警惕。
```

---

### 24.3 任务测试数据

```text
任务名称：失落的碑文
任务类型：探索任务
任务背景：
玩家从守夜人林照口中得知，西城墙附近可能隐藏着记录旧日事件的破损碑文。
任务目标：
前往西城墙附近寻找破损碑文，并带回碑文拓片。
前置条件：
与林照完成第一次对话。
完成条件：
获得碑文拓片并交给林照。
失败条件：
无。
任务奖励：
古城密钥碎片、林照信任度提升。
```

---

## 25. 答辩演示流程

答辩演示建议按照以下顺序：

```text
1. 展示系统首页
2. 展示 NPC 管理页面
3. 新增或查看 NPC：林照
4. 展示世界观设定：云麓古城
5. 展示任务列表
6. 使用 AI 生成一个新任务
7. 查看生成任务详情
8. 使用 AI 为该任务生成 NPC 对话树
9. 展示 NPC 台词和玩家选项
10. 演示任务状态从未触发到进行中再到完成
11. 展示 AI 生成记录
```

---

## 26. 答辩讲解稿

可以参考以下讲解：

> 本项目是一个面向游戏剧情内容生产的智能生成系统，主要解决游戏策划过程中 NPC 对话和任务剧情编写效率较低的问题。系统首先通过 NPC 管理模块维护角色设定，通过世界观模块维护游戏背景，再通过任务模块管理剧情任务。  
>
> 在 AI 生成环节，系统不是简单地调用大模型生成一段文本，而是根据 NPC、世界观和任务信息构造 Prompt，要求大模型按照指定 JSON 格式输出内容。后端解析 JSON 后，将 NPC 台词保存到对话节点表，将玩家选项和 NPC 回应保存到选项表中，从而形成结构化的对话树。  
>
> 此外，任务模块设计了状态机机制，支持任务从未触发、已触发、进行中、可提交到已完成或失败的状态流转。系统还保存每一次 AI 生成记录，包括输入内容、Prompt 和输出结果，方便后续追溯和版本管理。  
>
> 因此，本系统不仅是一个 AI 文本生成工具，更是一个结合 Java Web 开发、数据库建模、游戏任务系统设计和大模型内容生成能力的综合性课程设计项目。

---

## 27. 课设报告目录

```text
第一章 绪论
1.1 项目背景
1.2 项目意义
1.3 国内外现状
1.4 本系统主要工作

第二章 系统需求分析
2.1 功能需求
2.2 非功能需求
2.3 用户角色分析
2.4 用例分析

第三章 系统总体设计
3.1 系统架构设计
3.2 功能模块设计
3.3 数据库设计
3.4 AI 生成流程设计
3.5 任务状态机设计

第四章 系统详细设计与实现
4.1 NPC 管理模块实现
4.2 世界观管理模块实现
4.3 任务管理模块实现
4.4 对话树模块实现
4.5 AI 生成模块实现
4.6 AI 生成记录模块实现

第五章 系统测试
5.1 测试环境
5.2 功能测试
5.3 AI 生成测试
5.4 异常测试

第六章 总结与展望
6.1 项目总结
6.2 不足之处
6.3 后续扩展
```

---

## 28. PPT 结构

建议答辩 PPT 控制在 8 到 10 页。

```text
第 1 页：项目标题
第 2 页：项目背景与意义
第 3 页：系统需求分析
第 4 页：系统总体架构
第 5 页：数据库设计
第 6 页：核心模块设计
第 7 页：AI 生成流程
第 8 页：任务状态机与对话树
第 9 页：系统运行效果
第 10 页：总结与展望
```

---

## 29. 项目亮点总结

### 29.1 业务场景明确

系统面向游戏剧情内容生产，不是泛泛的 AI 聊天工具。

### 29.2 模块完整

包含 NPC、世界观、任务、对话树、AI 生成记录等模块。

### 29.3 AI 结构化输出

通过 Prompt 约束 AI 输出 JSON，后端解析后保存数据库。

### 29.4 对话树建模

使用 dialogue_node 和 dialogue_choice 表描述分支剧情结构。

### 29.5 任务状态机

任务从未触发到完成或失败有明确的状态流转规则。

### 29.6 可扩展性强

后续可以扩展 NPC 记忆、世界观知识库、剧情图谱、Unity/UE 导出等功能。

---

## 30. 后续扩展方向

如果后期想继续完善，可以考虑：

```text
1. NPC 记忆系统
2. 世界观知识库检索
3. 多轮对话生成
4. 剧情分支图可视化
5. 导出 JSON 给 Unity 或 Unreal Engine 使用
6. 支持多种大模型切换
7. Prompt 模板管理
8. AI 生成内容审核
9. 多版本剧情对比
10. 玩家选择影响 NPC 好感度
```

---

## 31. 开发优先级建议

### 必须完成

```text
1. NPC 管理
2. 世界观管理
3. 任务管理
4. AI 生成任务
5. AI 生成对话树
6. AI 生成记录
```

### 推荐完成

```text
1. 任务状态机
2. 对话树结构化保存
3. 首页统计
4. 生成结果编辑
```

### 可选完成

```text
1. 用户权限
2. NPC 记忆
3. Prompt 模板管理
4. 剧情图可视化
5. Unity/UE 数据导出
```

---

## 32. 项目完成标准

项目至少达到以下标准即可用于课程设计答辩：

```text
1. Spring Boot 项目可以正常启动；
2. MySQL 数据库连接正常；
3. NPC 可以增删改查；
4. 世界观可以增删改查；
5. 任务可以增删改查；
6. 任务状态可以正常流转；
7. 可以调用 AI 生成任务剧情；
8. 可以调用 AI 生成 NPC 对话树；
9. 生成内容可以保存到数据库；
10. 页面可以展示生成结果；
11. 有完整课设报告和答辩 PPT。
```

---

## 33. 注意事项

### 33.1 不要一开始就接 AI

建议先用固定 JSON 模拟 AI 返回结果，把后端解析和数据库保存流程跑通。

### 33.2 不要把项目做成聊天框

如果系统只是用户输入一句话，AI 回复一句话，难度会显得不够。

### 33.3 不要忽略数据库设计

这个项目的难点之一在于如何把游戏剧情内容结构化保存。

### 33.4 Prompt 要固定格式

必须要求 AI 输出 JSON，否则后端不好解析。

### 33.5 答辩时重点讲系统设计

不要只讲“我调用了 AI 接口”，要重点讲：

```text
NPC 建模
世界观约束
任务状态机
对话树结构
AI 结构化输出
生成记录追溯
```

---

## 34. 一句话总结

本项目通过 Spring Boot、MySQL 和大模型 API 构建了一个面向游戏剧情内容生产的智能生成系统，实现了 NPC 管理、世界观设定、任务管理、对话树生成、任务状态机和 AI 生成记录管理等功能。系统将 AI 文本生成能力与游戏任务系统、对话树结构相结合，能够辅助游戏策划快速生成符合设定的 NPC 对话和任务剧情，具有较好的实用价值和课程设计展示价值。
