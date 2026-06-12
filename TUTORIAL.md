# 🎮 从零开始开发：游戏 NPC 对话树与任务剧情智能生成系统

> 本教程面向零基础，一步一步带你完成整个项目。
> 不要跳步骤，每完成一个阶段再进入下一个。

---

## 📋 目录

- [第0阶段：环境准备](#第0阶段环境准备)
- [第1阶段：创建Spring Boot项目](#第1阶段创建spring-boot项目)
- [第2阶段：数据库搭建](#第2阶段数据库搭建)
- [第3阶段：NPC管理模块](#第3阶段npc管理模块)
- [第4阶段：世界观管理模块](#第4阶段世界观管理模块)
- [第5阶段：任务管理模块](#第5阶段任务管理模块)
- [第6阶段：任务状态机](#第6阶段任务状态机)
- [第7阶段：AI生成任务剧情](#第7阶段ai生成任务剧情)
- [第8阶段：AI生成对话树](#第8阶段ai生成对话树)
- [第9阶段：AI生成记录](#第9阶段ai生成记录)
- [第10阶段：首页统计与系统完善](#第10阶段首页统计与系统完善)

---

## 第0阶段：环境准备

### 目标
把开发需要的软件全部装好，确保能正常运行。

### 0.1 安装 JDK 17

Spring Boot 3.x 需要 JDK 17 或更高版本。

1. 访问 https://www.oracle.com/java/technologies/downloads/#java17
2. 下载适合你电脑的版本（Windows选 x64 Installer，Mac选 ARM64 DMG）
3. 双击安装，一直点"下一步"即可
4. 验证安装：打开命令提示符（Windows按 `Win+R`，输入 `cmd`；Mac打开"终端"），输入：
```bash
java -version
```
看到类似 `java version "17.0.x"` 的信息就表示安装成功了。

### 0.2 安装 Maven

Maven 是 Java 项目的构建工具，用来管理依赖（比如 Spring Boot、MySQL驱动等）。

1. 访问 https://maven.apache.org/download.cgi
2. 下载 `apache-maven-3.9.x-bin.zip`
3. 解压到一个没有中文的路径，比如 `D:\apache-maven-3.9.6`
4. 配置环境变量（Windows）：
   - 右键"此电脑" → 属性 → 高级系统设置 → 环境变量
   - 在"系统变量"中找到 `Path`，双击编辑
   - 点击"新建"，添加 `D:\apache-maven-3.9.6\bin`
   - 一路点击"确定"保存
5. 验证：在命令提示符中输入：
```bash
mvn -v
```
看到版本信息表示成功。

### 0.3 安装 IntelliJ IDEA

IDEA 是写 Java 代码的工具，类似写文档用的 Word。

1. 访问 https://www.jetbrains.com/idea/download/
2. 下载 **Community（社区版）**，免费且功能够用
3. 双击安装，一直点"下一步"
4. 安装完成后打开 IDEA

### 0.4 安装 MySQL

MySQL 是数据库，用来存储 NPC、任务等数据。

#### Windows 安装方式：
1. 访问 https://dev.mysql.com/downloads/installer/
2. 下载 `mysql-installer-community-8.0.x.x.msi`
3. 双击运行，选择 **Server only** 安装
4. 设置 root 密码，记住这个密码！后面要用！（建议设成 `123456`）
5. 安装完成后，MySQL 服务会自动启动

#### Mac 安装方式：
```bash
brew install mysql
brew services start mysql
mysql_secure_installation
```

#### 安装数据库管理工具 Navicat（可选但推荐）
Navicat 是可视化操作数据库的工具，不用写命令就能建表。

1. 访问 https://www.navicat.com/en/download/navicat-for-mysql
2. 下载试用版安装
3. 打开 Navicat，点击"连接" → "MySQL"
4. 连接名随便填，比如 `本地MySQL`
5. 密码填你刚才设置的 root 密码
6. 点击"测试连接"，显示成功即可

### 0.5 验证环境

打开 IDEA，新建一个空项目测试一下能否正常运行。如果能打开 IDEA，说明环境准备完成。

**本阶段完成标准**：JDK、Maven、IDEA、MySQL 全部安装好，并且能正常打开。

---

## 第1阶段：创建 Spring Boot 项目

### 目标
创建项目骨架，配置好数据库连接，确保项目能启动。

### 1.1 使用 Spring Initializr 创建项目

1. 打开 IDEA，点击 `File` → `New` → `Project`
2. 选择左侧的 `Spring Initializr`
3. 填写项目信息：
   - **Name**: `ai-game-npc-system`
   - **Location**: 选一个你能找到的文件夹
   - **Language**: `Java`
   - **Type**: `Maven`
   - **Group**: `com.example`
   - **Artifact**: `ai-game-npc-system`
   - **Package name**: `com.example.aigamenpc`
   - **JDK**: 选择 17
   - **Java**: 17
4. 点击 `Next`

### 1.2 选择依赖

勾选以下依赖（找不到可以搜索）：

| 依赖名 | 作用 |
|--------|------|
| `Spring Web` | 提供网页访问功能 |
| `Thymeleaf` | 网页模板，用来显示页面 |
| `Spring Boot DevTools` | 开发时自动重启 |
| `MySQL Driver` | 连接 MySQL 数据库 |
| `Lombok` | 简化代码 |

点击 `Create`，等待 IDEA 下载依赖（可能需要几分钟）。

### 1.3 配置 pom.xml 添加 MyBatis-Plus

MyBatis-Plus 是简化数据库操作的框架。Spring Initializr 里没有，需要手动添加。

打开 `pom.xml`（在项目根目录），找到 `<dependencies>` 标签，在里面添加：

```xml
<!-- MyBatis-Plus -->
<dependency>
    <groupId>com.baomidou</groupId>
    <artifactId>mybatis-plus-boot-starter</artifactId>
    <version>3.5.5</version>
</dependency>

<!-- Jackson 日期处理 -->
<dependency>
    <groupId>com.fasterxml.jackson.datatype</groupId>
    <artifactId>jackson-datatype-jsr310</artifactId>
</dependency>
```

添加完后，右键 `pom.xml` → `Maven` → `Reload Project`，等待依赖下载完成。

### 1.4 配置数据库连接

打开 `src/main/resources/application.properties`，把里面的内容全部替换为：

```properties
# 数据库连接配置
spring.datasource.url=jdbc:mysql://localhost:3306/ai_game_npc_system?useUnicode=true&characterEncoding=utf-8&serverTimezone=Asia/Shanghai
spring.datasource.username=root
spring.datasource.password=123456
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# MyBatis-Plus 配置
mybatis-plus.configuration.log-impl=org.apache.ibatis.logging.stdout.StdOutImpl
mybatis-plus.global-config.db-config.logic-delete-field=deleted
mybatis-plus.global-config.db-config.logic-delete-value=1
mybatis-plus.global-config.db-config.logic-not-delete-value=0

# Thymeleaf 配置
spring.thymeleaf.cache=false
spring.thymeleaf.prefix=classpath:/templates/
spring.thymeleaf.suffix=.html

# 服务器端口
server.port=8080
```

> 注意：如果你 MySQL 的 root 密码不是 `123456`，请把 `spring.datasource.password` 改成你的密码。

### 1.5 创建启动类（通常已自动生成）

打开 `src/main/java/com/example/aigamenpc/AiGameNpcApplication.java`，确认内容如下：

```java
package com.example.aigamenpc;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.aigamenpc.mapper")
public class AiGameNpcApplication {
    public static void main(String[] args) {
        SpringApplication.run(AiGameNpcApplication.class, args);
    }
}
```

### 1.6 测试启动

1. 在 IDEA 右侧找到 Maven 面板，点击刷新按钮
2. 找到 `AiGameNpcApplication`，点击类名左侧的绿色小箭头，选择 `Run`
3. 如果控制台最后出现 `Started AiGameNpcApplication in x.x seconds`，表示启动成功！

> 现在会报错说数据库不存在，没关系，下一阶段我们就建数据库。

**本阶段完成标准**：IDEA 中项目创建成功，`application.properties` 配置完成，点击运行能看到启动日志。

---

## 第2阶段：数据库搭建

### 目标
创建数据库和表，这是存储数据的地方。

### 2.1 创建数据库

打开 Navicat：
1. 连接到你的 MySQL
2. 右键连接名 → `新建数据库`
3. 数据库名填 `ai_game_npc_system`
4. 字符集选 `utf8mb4`，排序规则选 `utf8mb4_general_ci`
5. 点击"确定"

或者使用命令行创建：
```sql
CREATE DATABASE ai_game_npc_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
```

### 2.2 创建数据表

在 Navicat 中：
1. 双击打开 `ai_game_npc_system` 数据库
2. 点击上方的 `查询` → `新建查询`
3. 把下面的 SQL 全部粘贴进去
4. 点击 `运行`

```sql
-- 用户表
CREATE TABLE user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    username VARCHAR(100) NOT NULL COMMENT '用户名',
    password VARCHAR(255) NOT NULL COMMENT '密码',
    nickname VARCHAR(100) COMMENT '昵称',
    role VARCHAR(50) DEFAULT 'USER' COMMENT '角色',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) COMMENT='用户表';

-- NPC角色表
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
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) COMMENT='NPC角色表';

-- 世界观设定表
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
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) COMMENT='世界观设定表';

-- 任务表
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
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) COMMENT='任务表';

-- 对话节点表
CREATE TABLE dialogue_node (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '对话节点ID',
    npc_id BIGINT COMMENT 'NPC ID',
    quest_id BIGINT COMMENT '任务ID',
    node_title VARCHAR(100) COMMENT '节点标题',
    npc_line TEXT COMMENT 'NPC台词',
    is_start TINYINT DEFAULT 0 COMMENT '是否为开始节点',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) COMMENT='对话节点表';

-- 玩家选项表
CREATE TABLE dialogue_choice (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '选项ID',
    node_id BIGINT COMMENT '所属对话节点ID',
    choice_text TEXT COMMENT '玩家选项文本',
    npc_response TEXT COMMENT 'NPC回应',
    next_node_id BIGINT COMMENT '下一个节点ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) COMMENT='玩家选项表';

-- AI生成记录表
CREATE TABLE ai_generate_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '记录ID',
    generate_type VARCHAR(50) COMMENT '生成类型',
    input_text TEXT COMMENT '输入内容',
    prompt_text TEXT COMMENT 'Prompt内容',
    result_text TEXT COMMENT 'AI输出结果',
    adopted TINYINT DEFAULT 0 COMMENT '是否采纳',
    version_no INT DEFAULT 1 COMMENT '版本号',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='AI生成记录表';
```

### 2.3 验证表是否创建成功

在 Navicat 左侧展开 `ai_game_npc_system` → `表`，应该能看到 7 张表：
- `user`
- `npc`
- `world_setting`
- `quest`
- `dialogue_node`
- `dialogue_choice`
- `ai_generate_record`

### 2.4 再次启动项目测试

回到 IDEA，重新运行 `AiGameNpcApplication`。

这次应该能正常启动了！打开浏览器，访问：
```
http://localhost:8080
```

如果看到 Whitelabel Error Page（白标错误页面），表示 Spring Boot 启动成功了，只是没有首页而已。

**本阶段完成标准**：数据库创建成功，表全部建好，项目能正常启动不报数据库错误。

---

## 第3阶段：NPC 管理模块

### 目标
实现 NPC 的增删改查，这是系统的第一个功能模块。

### 3.1 创建实体类 Npc

实体类就是 Java 对象，和数据库表一一对应。

在 `src/main/java/com/example/aigamenpc/entity` 目录下，新建文件 `Npc.java`：

```java
package com.example.aigamenpc.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Npc {
    @TableId(type = IdType.AUTO)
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

### 3.2 创建 Mapper 接口

Mapper 是用来操作数据库的。

在 `src/main/java/com/example/aigamenpc/mapper` 目录下，新建文件 `NpcMapper.java`：

```java
package com.example.aigamenpc.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.aigamenpc.entity.Npc;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface NpcMapper extends BaseMapper<Npc> {
}
```

### 3.3 创建 Service 接口和实现类

Service 写业务逻辑。

在 `src/main/java/com/example/aigamenpc/service` 目录下，新建文件 `NpcService.java`：

```java
package com.example.aigamenpc.service;

import com.example.aigamenpc.entity.Npc;
import java.util.List;

public interface NpcService {
    List<Npc> listAll();
    Npc getById(Long id);
    void add(Npc npc);
    void update(Npc npc);
    void deleteById(Long id);
}
```

在 `src/main/java/com/example/aigamenpc/service/impl` 目录下，新建文件 `NpcServiceImpl.java`：

```java
package com.example.aigamenpc.service.impl;

import com.example.aigamenpc.entity.Npc;
import com.example.aigamenpc.mapper.NpcMapper;
import com.example.aigamenpc.service.NpcService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NpcServiceImpl implements NpcService {

    private final NpcMapper npcMapper;

    public NpcServiceImpl(NpcMapper npcMapper) {
        this.npcMapper = npcMapper;
    }

    @Override
    public List<Npc> listAll() {
        return npcMapper.selectList(null);
    }

    @Override
    public Npc getById(Long id) {
        return npcMapper.selectById(id);
    }

    @Override
    public void add(Npc npc) {
        npcMapper.insert(npc);
    }

    @Override
    public void update(Npc npc) {
        npcMapper.updateById(npc);
    }

    @Override
    public void deleteById(Long id) {
        npcMapper.deleteById(id);
    }
}
```

### 3.4 创建 Controller

Controller 接收浏览器请求，返回页面或数据。

在 `src/main/java/com/example/aigamenpc/controller` 目录下，新建文件 `NpcController.java`：

```java
package com.example.aigamenpc.controller;

import com.example.aigamenpc.entity.Npc;
import com.example.aigamenpc.service.NpcService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/npc")
public class NpcController {

    private final NpcService npcService;

    public NpcController(NpcService npcService) {
        this.npcService = npcService;
    }

    // NPC 列表
    @GetMapping("/list")
    public String list(Model model) {
        List<Npc> npcList = npcService.listAll();
        model.addAttribute("npcList", npcList);
        return "npc/list";
    }

    // 新增页面
    @GetMapping("/add")
    public String addPage() {
        return "npc/add";
    }

    // 提交新增
    @PostMapping("/add")
    public String add(Npc npc) {
        npcService.add(npc);
        return "redirect:/npc/list";
    }

    // 编辑页面
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        Npc npc = npcService.getById(id);
        model.addAttribute("npc", npc);
        return "npc/edit";
    }

    // 提交编辑
    @PostMapping("/update")
    public String update(Npc npc) {
        npcService.update(npc);
        return "redirect:/npc/list";
    }

    // 删除
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        npcService.deleteById(id);
        return "redirect:/npc/list";
    }
}
```

### 3.5 创建页面文件

页面放在 `src/main/resources/templates` 目录下。

#### 创建目录结构

在 `templates` 下新建文件夹 `npc`。

#### NPC 列表页面 list.html

在 `templates/npc/` 下新建 `list.html`：

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>NPC管理</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background: #f5f5f5; }
        h1 { color: #333; }
        table { width: 100%; border-collapse: collapse; background: white; }
        th, td { padding: 12px; text-align: left; border-bottom: 1px solid #ddd; }
        th { background: #4CAF50; color: white; }
        tr:hover { background: #f1f1f1; }
        .btn { padding: 8px 16px; text-decoration: none; color: white; border-radius: 4px; margin-right: 5px; display: inline-block; }
        .btn-add { background: #4CAF50; }
        .btn-edit { background: #2196F3; }
        .btn-delete { background: #f44336; }
        .mb-20 { margin-bottom: 20px; }
    </style>
</head>
<body>
    <h1>NPC 管理</h1>
    <div class="mb-20">
        <a href="/npc/add" class="btn btn-add">新增NPC</a>
        <a href="/" class="btn btn-edit" style="background:#666;">返回首页</a>
    </div>
    <table>
        <tr>
            <th>ID</th>
            <th>名称</th>
            <th>身份</th>
            <th>性格</th>
            <th>阵营</th>
            <th>所在地点</th>
            <th>操作</th>
        </tr>
        <tr th:each="npc : ${npcList}">
            <td th:text="${npc.id}"></td>
            <td th:text="${npc.name}"></td>
            <td th:text="${npc.identity}"></td>
            <td th:text="${npc.personality}"></td>
            <td th:text="${npc.faction}"></td>
            <td th:text="${npc.location}"></td>
            <td>
                <a th:href="@{/npc/edit/{id}(id=${npc.id})}" class="btn btn-edit">编辑</a>
                <form th:action="@{/npc/delete/{id}(id=${npc.id})}" method="post" style="display:inline;">
                    <button type="submit" class="btn btn-delete" onclick="return confirm('确定删除吗？')">删除</button>
                </form>
            </td>
        </tr>
    </table>
</body>
</html>
```

#### NPC 新增页面 add.html

在 `templates/npc/` 下新建 `add.html`：

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>新增NPC</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background: #f5f5f5; }
        .form-container { max-width: 600px; background: white; padding: 30px; border-radius: 8px; }
        label { display: block; margin-top: 15px; font-weight: bold; }
        input, textarea { width: 100%; padding: 10px; margin-top: 5px; border: 1px solid #ddd; border-radius: 4px; box-sizing: border-box; }
        textarea { height: 80px; resize: vertical; }
        .btn { padding: 12px 24px; border: none; border-radius: 4px; cursor: pointer; margin-top: 20px; }
        .btn-submit { background: #4CAF50; color: white; }
        .btn-back { background: #ccc; color: #333; text-decoration: none; display: inline-block; margin-left: 10px; }
    </style>
</head>
<body>
    <div class="form-container">
        <h1>新增 NPC</h1>
        <form action="/npc/add" method="post">
            <label>名称</label>
            <input type="text" name="name" required>

            <label>身份</label>
            <input type="text" name="identity">

            <label>性格</label>
            <input type="text" name="personality">

            <label>阵营</label>
            <input type="text" name="faction">

            <label>背景故事</label>
            <textarea name="background"></textarea>

            <label>说话风格</label>
            <input type="text" name="speechStyle">

            <label>所在地点</label>
            <input type="text" name="location">

            <label>与玩家关系</label>
            <input type="text" name="relationWithPlayer">

            <button type="submit" class="btn btn-submit">保存</button>
            <a href="/npc/list" class="btn btn-back">返回</a>
        </form>
    </div>
</body>
</html>
```

#### NPC 编辑页面 edit.html

在 `templates/npc/` 下新建 `edit.html`：

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>编辑NPC</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background: #f5f5f5; }
        .form-container { max-width: 600px; background: white; padding: 30px; border-radius: 8px; }
        label { display: block; margin-top: 15px; font-weight: bold; }
        input, textarea { width: 100%; padding: 10px; margin-top: 5px; border: 1px solid #ddd; border-radius: 4px; box-sizing: border-box; }
        textarea { height: 80px; resize: vertical; }
        .btn { padding: 12px 24px; border: none; border-radius: 4px; cursor: pointer; margin-top: 20px; }
        .btn-submit { background: #2196F3; color: white; }
        .btn-back { background: #ccc; color: #333; text-decoration: none; display: inline-block; margin-left: 10px; }
    </style>
</head>
<body>
    <div class="form-container">
        <h1>编辑 NPC</h1>
        <form action="/npc/update" method="post">
            <input type="hidden" name="id" th:value="${npc.id}">

            <label>名称</label>
            <input type="text" name="name" th:value="${npc.name}" required>

            <label>身份</label>
            <input type="text" name="identity" th:value="${npc.identity}">

            <label>性格</label>
            <input type="text" name="personality" th:value="${npc.personality}">

            <label>阵营</label>
            <input type="text" name="faction" th:value="${npc.faction}">

            <label>背景故事</label>
            <textarea name="background" th:text="${npc.background}"></textarea>

            <label>说话风格</label>
            <input type="text" name="speechStyle" th:value="${npc.speechStyle}">

            <label>所在地点</label>
            <input type="text" name="location" th:value="${npc.location}">

            <label>与玩家关系</label>
            <input type="text" name="relationWithPlayer" th:value="${npc.relationWithPlayer}">

            <button type="submit" class="btn btn-submit">保存修改</button>
            <a href="/npc/list" class="btn btn-back">返回</a>
        </form>
    </div>
</body>
</html>
```

### 3.6 测试 NPC 模块

1. 启动项目
2. 浏览器访问 `http://localhost:8080/npc/list`
3. 点击"新增NPC"，填写信息，保存
4. 应该能在列表中看到新增的 NPC
5. 测试编辑和删除功能

**本阶段完成标准**：能成功增删改查 NPC，页面正常显示。

---

## 第4阶段：世界观管理模块

### 目标
实现世界观的增删改查。和 NPC 模块几乎一样，只是字段不同。

### 4.1 创建实体类 WorldSetting

在 `entity` 包下新建 `WorldSetting.java`：

```java
package com.example.aigamenpc.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class WorldSetting {
    @TableId(type = IdType.AUTO)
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

### 4.2 创建 Mapper

在 `mapper` 包下新建 `WorldSettingMapper.java`：

```java
package com.example.aigamenpc.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.aigamenpc.entity.WorldSetting;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface WorldSettingMapper extends BaseMapper<WorldSetting> {
}
```

### 4.3 创建 Service

在 `service` 包下新建 `WorldSettingService.java`：

```java
package com.example.aigamenpc.service;

import com.example.aigamenpc.entity.WorldSetting;
import java.util.List;

public interface WorldSettingService {
    List<WorldSetting> listAll();
    WorldSetting getById(Long id);
    void add(WorldSetting worldSetting);
    void update(WorldSetting worldSetting);
    void deleteById(Long id);
}
```

在 `service/impl` 包下新建 `WorldSettingServiceImpl.java`：

```java
package com.example.aigamenpc.service.impl;

import com.example.aigamenpc.entity.WorldSetting;
import com.example.aigamenpc.mapper.WorldSettingMapper;
import com.example.aigamenpc.service.WorldSettingService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class WorldSettingServiceImpl implements WorldSettingService {

    private final WorldSettingMapper worldSettingMapper;

    public WorldSettingServiceImpl(WorldSettingMapper worldSettingMapper) {
        this.worldSettingMapper = worldSettingMapper;
    }

    @Override
    public List<WorldSetting> listAll() {
        return worldSettingMapper.selectList(null);
    }

    @Override
    public WorldSetting getById(Long id) {
        return worldSettingMapper.selectById(id);
    }

    @Override
    public void add(WorldSetting worldSetting) {
        worldSettingMapper.insert(worldSetting);
    }

    @Override
    public void update(WorldSetting worldSetting) {
        worldSettingMapper.updateById(worldSetting);
    }

    @Override
    public void deleteById(Long id) {
        worldSettingMapper.deleteById(id);
    }
}
```

### 4.4 创建 Controller

在 `controller` 包下新建 `WorldSettingController.java`：

```java
package com.example.aigamenpc.controller;

import com.example.aigamenpc.entity.WorldSetting;
import com.example.aigamenpc.service.WorldSettingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/world")
public class WorldSettingController {

    private final WorldSettingService worldSettingService;

    public WorldSettingController(WorldSettingService worldSettingService) {
        this.worldSettingService = worldSettingService;
    }

    @GetMapping("/list")
    public String list(Model model) {
        List<WorldSetting> list = worldSettingService.listAll();
        model.addAttribute("worldList", list);
        return "world/list";
    }

    @GetMapping("/add")
    public String addPage() {
        return "world/add";
    }

    @PostMapping("/add")
    public String add(WorldSetting worldSetting) {
        worldSettingService.add(worldSetting);
        return "redirect:/world/list";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        WorldSetting worldSetting = worldSettingService.getById(id);
        model.addAttribute("world", worldSetting);
        return "world/edit";
    }

    @PostMapping("/update")
    public String update(WorldSetting worldSetting) {
        worldSettingService.update(worldSetting);
        return "redirect:/world/list";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        worldSettingService.deleteById(id);
        return "redirect:/world/list";
    }
}
```

### 4.5 创建页面

在 `templates` 下新建文件夹 `world`。

#### world/list.html

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>世界观管理</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background: #f5f5f5; }
        h1 { color: #333; }
        table { width: 100%; border-collapse: collapse; background: white; }
        th, td { padding: 12px; text-align: left; border-bottom: 1px solid #ddd; }
        th { background: #673AB7; color: white; }
        tr:hover { background: #f1f1f1; }
        .btn { padding: 8px 16px; text-decoration: none; color: white; border-radius: 4px; margin-right: 5px; display: inline-block; }
        .btn-add { background: #673AB7; }
        .btn-edit { background: #2196F3; }
        .btn-delete { background: #f44336; }
        .mb-20 { margin-bottom: 20px; }
    </style>
</head>
<body>
    <h1>世界观管理</h1>
    <div class="mb-20">
        <a href="/world/add" class="btn btn-add">新增世界观</a>
        <a href="/" class="btn btn-edit" style="background:#666;">返回首页</a>
    </div>
    <table>
        <tr>
            <th>ID</th>
            <th>世界名称</th>
            <th>核心冲突</th>
            <th>整体风格</th>
            <th>操作</th>
        </tr>
        <tr th:each="w : ${worldList}">
            <td th:text="${w.id}"></td>
            <td th:text="${w.name}"></td>
            <td th:text="${w.coreConflict}"></td>
            <td th:text="${w.style}"></td>
            <td>
                <a th:href="@{/world/edit/{id}(id=${w.id})}" class="btn btn-edit">编辑</a>
                <form th:action="@{/world/delete/{id}(id=${w.id})}" method="post" style="display:inline;">
                    <button type="submit" class="btn btn-delete" onclick="return confirm('确定删除吗？')">删除</button>
                </form>
            </td>
        </tr>
    </table>
</body>
</html>
```

#### world/add.html

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>新增世界观</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background: #f5f5f5; }
        .form-container { max-width: 600px; background: white; padding: 30px; border-radius: 8px; }
        label { display: block; margin-top: 15px; font-weight: bold; }
        input, textarea { width: 100%; padding: 10px; margin-top: 5px; border: 1px solid #ddd; border-radius: 4px; box-sizing: border-box; }
        textarea { height: 80px; resize: vertical; }
        .btn { padding: 12px 24px; border: none; border-radius: 4px; cursor: pointer; margin-top: 20px; }
        .btn-submit { background: #673AB7; color: white; }
        .btn-back { background: #ccc; color: #333; text-decoration: none; display: inline-block; margin-left: 10px; }
    </style>
</head>
<body>
    <div class="form-container">
        <h1>新增世界观</h1>
        <form action="/world/add" method="post">
            <label>世界名称</label>
            <input type="text" name="name" required>

            <label>时代背景</label>
            <textarea name="eraBackground"></textarea>

            <label>主要势力</label>
            <textarea name="mainFactions"></textarea>

            <label>核心冲突</label>
            <textarea name="coreConflict"></textarea>

            <label>重要地点</label>
            <textarea name="importantLocations"></textarea>

            <label>历史事件</label>
            <textarea name="historyEvents"></textarea>

            <label>禁忌设定</label>
            <textarea name="forbiddenRules"></textarea>

            <label>整体风格</label>
            <input type="text" name="style">

            <button type="submit" class="btn btn-submit">保存</button>
            <a href="/world/list" class="btn btn-back">返回</a>
        </form>
    </div>
</body>
</html>
```

#### world/edit.html

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>编辑世界观</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background: #f5f5f5; }
        .form-container { max-width: 600px; background: white; padding: 30px; border-radius: 8px; }
        label { display: block; margin-top: 15px; font-weight: bold; }
        input, textarea { width: 100%; padding: 10px; margin-top: 5px; border: 1px solid #ddd; border-radius: 4px; box-sizing: border-box; }
        textarea { height: 80px; resize: vertical; }
        .btn { padding: 12px 24px; border: none; border-radius: 4px; cursor: pointer; margin-top: 20px; }
        .btn-submit { background: #2196F3; color: white; }
        .btn-back { background: #ccc; color: #333; text-decoration: none; display: inline-block; margin-left: 10px; }
    </style>
</head>
<body>
    <div class="form-container">
        <h1>编辑世界观</h1>
        <form action="/world/update" method="post">
            <input type="hidden" name="id" th:value="${world.id}">

            <label>世界名称</label>
            <input type="text" name="name" th:value="${world.name}" required>

            <label>时代背景</label>
            <textarea name="eraBackground" th:text="${world.eraBackground}"></textarea>

            <label>主要势力</label>
            <textarea name="mainFactions" th:text="${world.mainFactions}"></textarea>

            <label>核心冲突</label>
            <textarea name="coreConflict" th:text="${world.coreConflict}"></textarea>

            <label>重要地点</label>
            <textarea name="importantLocations" th:text="${world.importantLocations}"></textarea>

            <label>历史事件</label>
            <textarea name="historyEvents" th:text="${world.historyEvents}"></textarea>

            <label>禁忌设定</label>
            <textarea name="forbiddenRules" th:text="${world.forbiddenRules}"></textarea>

            <label>整体风格</label>
            <input type="text" name="style" th:value="${world.style}">

            <button type="submit" class="btn btn-submit">保存修改</button>
            <a href="/world/list" class="btn btn-back">返回</a>
        </form>
    </div>
</body>
</html>
```

### 4.6 测试世界观模块

启动项目，访问 `http://localhost:8080/world/list`，测试增删改查。

**本阶段完成标准**：世界观模块能正常增删改查。

---

## 第5阶段：任务管理模块

### 目标
实现任务的增删改查。任务需要关联 NPC 和世界观。

### 5.1 创建实体类 Quest

在 `entity` 包下新建 `Quest.java`：

```java
package com.example.aigamenpc.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Quest {
    @TableId(type = IdType.AUTO)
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

### 5.2 创建 Mapper

在 `mapper` 包下新建 `QuestMapper.java`：

```java
package com.example.aigamenpc.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.aigamenpc.entity.Quest;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface QuestMapper extends BaseMapper<Quest> {
}
```

### 5.3 创建 Service

在 `service` 包下新建 `QuestService.java`：

```java
package com.example.aigamenpc.service;

import com.example.aigamenpc.entity.Quest;
import java.util.List;

public interface QuestService {
    List<Quest> listAll();
    Quest getById(Long id);
    void add(Quest quest);
    void update(Quest quest);
    void deleteById(Long id);
}
```

在 `service/impl` 包下新建 `QuestServiceImpl.java`：

```java
package com.example.aigamenpc.service.impl;

import com.example.aigamenpc.entity.Quest;
import com.example.aigamenpc.mapper.QuestMapper;
import com.example.aigamenpc.service.QuestService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class QuestServiceImpl implements QuestService {

    private final QuestMapper questMapper;

    public QuestServiceImpl(QuestMapper questMapper) {
        this.questMapper = questMapper;
    }

    @Override
    public List<Quest> listAll() {
        return questMapper.selectList(null);
    }

    @Override
    public Quest getById(Long id) {
        return questMapper.selectById(id);
    }

    @Override
    public void add(Quest quest) {
        if (quest.getStatus() == null || quest.getStatus().isEmpty()) {
            quest.setStatus("NOT_STARTED");
        }
        questMapper.insert(quest);
    }

    @Override
    public void update(Quest quest) {
        questMapper.updateById(quest);
    }

    @Override
    public void deleteById(Long id) {
        questMapper.deleteById(id);
    }
}
```

### 5.4 创建 Controller

在 `controller` 包下新建 `QuestController.java`：

```java
package com.example.aigamenpc.controller;

import com.example.aigamenpc.entity.Npc;
import com.example.aigamenpc.entity.Quest;
import com.example.aigamenpc.entity.WorldSetting;
import com.example.aigamenpc.service.NpcService;
import com.example.aigamenpc.service.QuestService;
import com.example.aigamenpc.service.WorldSettingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/quest")
public class QuestController {

    private final QuestService questService;
    private final NpcService npcService;
    private final WorldSettingService worldSettingService;

    public QuestController(QuestService questService, NpcService npcService, WorldSettingService worldSettingService) {
        this.questService = questService;
        this.npcService = npcService;
        this.worldSettingService = worldSettingService;
    }

    @GetMapping("/list")
    public String list(Model model) {
        List<Quest> questList = questService.listAll();
        model.addAttribute("questList", questList);
        return "quest/list";
    }

    @GetMapping("/add")
    public String addPage(Model model) {
        List<Npc> npcList = npcService.listAll();
        List<WorldSetting> worldList = worldSettingService.listAll();
        model.addAttribute("npcList", npcList);
        model.addAttribute("worldList", worldList);
        return "quest/add";
    }

    @PostMapping("/add")
    public String add(Quest quest) {
        questService.add(quest);
        return "redirect:/quest/list";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        Quest quest = questService.getById(id);
        List<Npc> npcList = npcService.listAll();
        List<WorldSetting> worldList = worldSettingService.listAll();
        model.addAttribute("quest", quest);
        model.addAttribute("npcList", npcList);
        model.addAttribute("worldList", worldList);
        return "quest/edit";
    }

    @PostMapping("/update")
    public String update(Quest quest) {
        questService.update(quest);
        return "redirect:/quest/list";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        questService.deleteById(id);
        return "redirect:/quest/list";
    }
}
```

### 5.5 创建页面

在 `templates` 下新建文件夹 `quest`。

#### quest/list.html

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>任务管理</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background: #f5f5f5; }
        h1 { color: #333; }
        table { width: 100%; border-collapse: collapse; background: white; }
        th, td { padding: 12px; text-align: left; border-bottom: 1px solid #ddd; }
        th { background: #FF9800; color: white; }
        tr:hover { background: #f1f1f1; }
        .btn { padding: 8px 16px; text-decoration: none; color: white; border-radius: 4px; margin-right: 5px; display: inline-block; }
        .btn-add { background: #FF9800; }
        .btn-edit { background: #2196F3; }
        .btn-delete { background: #f44336; }
        .status { padding: 4px 8px; border-radius: 4px; font-size: 12px; }
        .status-notstarted { background: #9e9e9e; color: white; }
        .status-triggered { background: #2196F3; color: white; }
        .status-inprogress { background: #FF9800; color: white; }
        .status-ready { background: #9C27B0; color: white; }
        .status-completed { background: #4CAF50; color: white; }
        .status-failed { background: #f44336; color: white; }
        .mb-20 { margin-bottom: 20px; }
    </style>
</head>
<body>
    <h1>任务管理</h1>
    <div class="mb-20">
        <a href="/quest/add" class="btn btn-add">新增任务</a>
        <a href="/" class="btn btn-edit" style="background:#666;">返回首页</a>
    </div>
    <table>
        <tr>
            <th>ID</th>
            <th>任务名称</th>
            <th>类型</th>
            <th>状态</th>
            <th>操作</th>
        </tr>
        <tr th:each="q : ${questList}">
            <td th:text="${q.id}"></td>
            <td th:text="${q.title}"></td>
            <td th:text="${q.questType}"></td>
            <td>
                <span class="status" th:classappend="${q.status == 'NOT_STARTED'} ? 'status-notstarted' :
                    (${q.status == 'TRIGGERED'} ? 'status-triggered' :
                    (${q.status == 'IN_PROGRESS'} ? 'status-inprogress' :
                    (${q.status == 'READY_SUBMIT'} ? 'status-ready' :
                    (${q.status == 'COMPLETED'} ? 'status-completed' : 'status-failed'))))"
                    th:text="${q.status}"></span>
            </td>
            <td>
                <a th:href="@{/quest/edit/{id}(id=${q.id})}" class="btn btn-edit">编辑</a>
                <form th:action="@{/quest/delete/{id}(id=${q.id})}" method="post" style="display:inline;">
                    <button type="submit" class="btn btn-delete" onclick="return confirm('确定删除吗？')">删除</button>
                </form>
            </td>
        </tr>
    </table>
</body>
</html>
```

#### quest/add.html

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>新增任务</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background: #f5f5f5; }
        .form-container { max-width: 600px; background: white; padding: 30px; border-radius: 8px; }
        label { display: block; margin-top: 15px; font-weight: bold; }
        input, textarea, select { width: 100%; padding: 10px; margin-top: 5px; border: 1px solid #ddd; border-radius: 4px; box-sizing: border-box; }
        textarea { height: 80px; resize: vertical; }
        .btn { padding: 12px 24px; border: none; border-radius: 4px; cursor: pointer; margin-top: 20px; }
        .btn-submit { background: #FF9800; color: white; }
        .btn-back { background: #ccc; color: #333; text-decoration: none; display: inline-block; margin-left: 10px; }
    </style>
</head>
<body>
    <div class="form-container">
        <h1>新增任务</h1>
        <form action="/quest/add" method="post">
            <label>任务名称</label>
            <input type="text" name="title" required>

            <label>任务类型</label>
            <select name="questType">
                <option value="主线任务">主线任务</option>
                <option value="支线任务">支线任务</option>
                <option value="探索任务">探索任务</option>
                <option value="收集任务">收集任务</option>
                <option value="对话任务">对话任务</option>
                <option value="战斗任务">战斗任务</option>
            </select>

            <label>任务背景</label>
            <textarea name="background"></textarea>

            <label>任务目标</label>
            <textarea name="objective"></textarea>

            <label>前置条件</label>
            <textarea name="preconditionText"></textarea>

            <label>完成条件</label>
            <textarea name="completionCondition"></textarea>

            <label>失败条件</label>
            <textarea name="failureCondition"></textarea>

            <label>任务奖励</label>
            <textarea name="reward"></textarea>

            <label>关联NPC</label>
            <select name="npcId">
                <option value="">请选择</option>
                <option th:each="npc : ${npcList}" th:value="${npc.id}" th:text="${npc.name}"></option>
            </select>

            <label>关联世界观</label>
            <select name="worldId">
                <option value="">请选择</option>
                <option th:each="w : ${worldList}" th:value="${w.id}" th:text="${w.name}"></option>
            </select>

            <button type="submit" class="btn btn-submit">保存</button>
            <a href="/quest/list" class="btn btn-back">返回</a>
        </form>
    </div>
</body>
</html>
```

#### quest/edit.html

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>编辑任务</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background: #f5f5f5; }
        .form-container { max-width: 600px; background: white; padding: 30px; border-radius: 8px; }
        label { display: block; margin-top: 15px; font-weight: bold; }
        input, textarea, select { width: 100%; padding: 10px; margin-top: 5px; border: 1px solid #ddd; border-radius: 4px; box-sizing: border-box; }
        textarea { height: 80px; resize: vertical; }
        .btn { padding: 12px 24px; border: none; border-radius: 4px; cursor: pointer; margin-top: 20px; }
        .btn-submit { background: #2196F3; color: white; }
        .btn-back { background: #ccc; color: #333; text-decoration: none; display: inline-block; margin-left: 10px; }
    </style>
</head>
<body>
    <div class="form-container">
        <h1>编辑任务</h1>
        <form action="/quest/update" method="post">
            <input type="hidden" name="id" th:value="${quest.id}">

            <label>任务名称</label>
            <input type="text" name="title" th:value="${quest.title}" required>

            <label>任务类型</label>
            <select name="questType">
                <option value="主线任务" th:selected="${quest.questType == '主线任务'}">主线任务</option>
                <option value="支线任务" th:selected="${quest.questType == '支线任务'}">支线任务</option>
                <option value="探索任务" th:selected="${quest.questType == '探索任务'}">探索任务</option>
                <option value="收集任务" th:selected="${quest.questType == '收集任务'}">收集任务</option>
                <option value="对话任务" th:selected="${quest.questType == '对话任务'}">对话任务</option>
                <option value="战斗任务" th:selected="${quest.questType == '战斗任务'}">战斗任务</option>
            </select>

            <label>任务背景</label>
            <textarea name="background" th:text="${quest.background}"></textarea>

            <label>任务目标</label>
            <textarea name="objective" th:text="${quest.objective}"></textarea>

            <label>前置条件</label>
            <textarea name="preconditionText" th:text="${quest.preconditionText}"></textarea>

            <label>完成条件</label>
            <textarea name="completionCondition" th:text="${quest.completionCondition}"></textarea>

            <label>失败条件</label>
            <textarea name="failureCondition" th:text="${quest.failureCondition}"></textarea>

            <label>任务奖励</label>
            <textarea name="reward" th:text="${quest.reward}"></textarea>

            <label>关联NPC</label>
            <select name="npcId">
                <option value="">请选择</option>
                <option th:each="npc : ${npcList}" th:value="${npc.id}" th:text="${npc.name}" th:selected="${npc.id == quest.npcId}"></option>
            </select>

            <label>关联世界观</label>
            <select name="worldId">
                <option value="">请选择</option>
                <option th:each="w : ${worldList}" th:value="${w.id}" th:text="${w.name}" th:selected="${w.id == quest.worldId}"></option>
            </select>

            <button type="submit" class="btn btn-submit">保存修改</button>
            <a href="/quest/list" class="btn btn-back">返回</a>
        </form>
    </div>
</body>
</html>
```

### 5.6 测试任务模块

先确保你已经在 NPC 管理和世界观管理中添加了一些数据，然后访问 `http://localhost:8080/quest/list`，测试新增任务时能否选择 NPC 和世界观。

**本阶段完成标准**：任务能正常增删改查，可以关联 NPC 和世界观。

---

## 第6阶段：任务状态机

### 目标
让任务状态可以按规则流转，比如从未触发 → 已触发 → 进行中 → 已完成。

### 6.1 创建状态枚举

在 `src/main/java/com/example/aigamenpc/enums` 包下，新建 `QuestStatus.java`：

```java
package com.example.aigamenpc.enums;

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

### 6.2 修改 QuestService

在 `QuestService.java` 中添加一个方法：

```java
void changeStatus(Long questId, String targetStatus);
```

修改后的 `QuestService.java`：

```java
package com.example.aigamenpc.service;

import com.example.aigamenpc.entity.Quest;
import java.util.List;

public interface QuestService {
    List<Quest> listAll();
    Quest getById(Long id);
    void add(Quest quest);
    void update(Quest quest);
    void deleteById(Long id);
    void changeStatus(Long questId, String targetStatus);
}
```

在 `QuestServiceImpl.java` 中实现这个方法：

```java
package com.example.aigamenpc.service.impl;

import com.example.aigamenpc.entity.Quest;
import com.example.aigamenpc.enums.QuestStatus;
import com.example.aigamenpc.mapper.QuestMapper;
import com.example.aigamenpc.service.QuestService;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class QuestServiceImpl implements QuestService {

    private final QuestMapper questMapper;

    public QuestServiceImpl(QuestMapper questMapper) {
        this.questMapper = questMapper;
    }

    @Override
    public List<Quest> listAll() {
        return questMapper.selectList(null);
    }

    @Override
    public Quest getById(Long id) {
        return questMapper.selectById(id);
    }

    @Override
    public void add(Quest quest) {
        if (quest.getStatus() == null || quest.getStatus().isEmpty()) {
            quest.setStatus("NOT_STARTED");
        }
        questMapper.insert(quest);
    }

    @Override
    public void update(Quest quest) {
        questMapper.updateById(quest);
    }

    @Override
    public void deleteById(Long id) {
        questMapper.deleteById(id);
    }

    @Override
    public void changeStatus(Long questId, String targetStatus) {
        Quest quest = questMapper.selectById(questId);
        if (quest == null) {
            throw new RuntimeException("任务不存在");
        }

        String currentStatus = quest.getStatus();

        // 状态流转规则校验
        boolean canChange = canTransition(currentStatus, targetStatus);
        if (!canChange) {
            throw new RuntimeException("非法的状态流转: " + currentStatus + " -> " + targetStatus);
        }

        quest.setStatus(targetStatus);
        quest.setUpdateTime(LocalDateTime.now());
        questMapper.updateById(quest);
    }

    private boolean canTransition(String current, String target) {
        if ("NOT_STARTED".equals(current) && "TRIGGERED".equals(target)) return true;
        if ("TRIGGERED".equals(current) && "IN_PROGRESS".equals(target)) return true;
        if ("IN_PROGRESS".equals(current) && "READY_SUBMIT".equals(target)) return true;
        if ("READY_SUBMIT".equals(current) && "COMPLETED".equals(target)) return true;
        if ("IN_PROGRESS".equals(current) && "FAILED".equals(target)) return true;
        return false;
    }
}
```

### 6.3 在 QuestController 中添加状态流转接口

在 `QuestController.java` 中添加以下方法：

```java
// 在类中添加
@PostMapping("/{id}/trigger")
public String trigger(@PathVariable Long id) {
    questService.changeStatus(id, "TRIGGERED");
    return "redirect:/quest/list";
}

@PostMapping("/{id}/start")
public String start(@PathVariable Long id) {
    questService.changeStatus(id, "IN_PROGRESS");
    return "redirect:/quest/list";
}

@PostMapping("/{id}/ready")
public String ready(@PathVariable Long id) {
    questService.changeStatus(id, "READY_SUBMIT");
    return "redirect:/quest/list";
}

@PostMapping("/{id}/complete")
public String complete(@PathVariable Long id) {
    questService.changeStatus(id, "COMPLETED");
    return "redirect:/quest/list";
}

@PostMapping("/{id}/fail")
public String fail(@PathVariable Long id) {
    questService.changeStatus(id, "FAILED");
    return "redirect:/quest/list";
}
```

### 6.4 修改任务列表页面，添加状态操作按钮

把 `quest/list.html` 中`<td>`操作列替换为以下内容：

```html
<td>
    <a th:href="@{/quest/edit/{id}(id=${q.id})}" class="btn btn-edit">编辑</a>
    <form th:action="@{/quest/{id}/trigger(id=${q.id})}" method="post" style="display:inline;" th:if="${q.status == 'NOT_STARTED'}">
        <button type="submit" class="btn" style="background:#2196F3;">触发</button>
    </form>
    <form th:action="@{/quest/{id}/start(id=${q.id})}" method="post" style="display:inline;" th:if="${q.status == 'TRIGGERED'}">
        <button type="submit" class="btn" style="background:#FF9800;">开始</button>
    </form>
    <form th:action="@{/quest/{id}/ready(id=${q.id})}" method="post" style="display:inline;" th:if="${q.status == 'IN_PROGRESS'}">
        <button type="submit" class="btn" style="background:#9C27B0;">可提交</button>
    </form>
    <form th:action="@{/quest/{id}/complete(id=${q.id})}" method="post" style="display:inline;" th:if="${q.status == 'READY_SUBMIT'}">
        <button type="submit" class="btn" style="background:#4CAF50;">完成</button>
    </form>
    <form th:action="@{/quest/{id}/fail(id=${q.id})}" method="post" style="display:inline;" th:if="${q.status == 'IN_PROGRESS'}">
        <button type="submit" class="btn" style="background:#f44336;">失败</button>
    </form>
    <form th:action="@{/quest/delete/{id}(id=${q.id})}" method="post" style="display:inline;">
        <button type="submit" class="btn btn-delete" onclick="return confirm('确定删除吗？')">删除</button>
    </form>
</td>
```

### 6.5 测试状态机

1. 新增一个任务，默认状态是"未触发"
2. 点击"触发"按钮，状态变成"已触发"
3. 点击"开始"按钮，状态变成"进行中"
4. 点击"可提交"按钮，状态变成"可提交"
5. 点击"完成"按钮，状态变成"已完成"

注意：状态必须按顺序流转，不能跳过。比如未触发不能直接点"开始"。

**本阶段完成标准**：任务状态能按规则正常流转，非法流转会被阻止。

---

## 第7阶段：AI 生成任务剧情

### 目标
选择 NPC 和世界观，调用 AI 生成任务，保存到数据库。

> 本阶段先用**固定 JSON 模拟 AI 返回**，确保整个流程跑通，下一节再接入真实 AI。

### 7.1 创建 DTO（数据传输对象）

在 `src/main/java/com/example/aigamenpc/dto` 包下：

#### QuestGenerateRequest.java

```java
package com.example.aigamenpc.dto;

import lombok.Data;

@Data
public class QuestGenerateRequest {
    private Long npcId;
    private Long worldId;
}
```

#### QuestGenerateResultDTO.java

```java
package com.example.aigamenpc.dto;

import lombok.Data;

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

### 7.2 创建 AI 客户端（先返回固定 JSON）

在 `src/main/java/com/example/aigamenpc/client` 包下，新建 `AiClient.java`：

```java
package com.example.aigamenpc.client;

import org.springframework.stereotype.Service;

@Service
public class AiClient {

    public String chat(String prompt) {
        // 第一阶段：先返回固定 JSON，测试流程
        return """
        {
          "title": "失落的碑文",
          "questType": "探索任务",
          "background": "玩家从守夜人林照口中得知，西城墙附近可能隐藏着记录旧日事件的破损碑文。",
          "objective": "前往西城墙附近寻找破损碑文，并带回碑文拓片。",
          "precondition": "与林照完成第一次对话。",
          "completionCondition": "获得碑文拓片并交给林照。",
          "failureCondition": "无",
          "reward": "古城密钥碎片、林照信任度提升。"
        }
        """;
    }
}
```

### 7.3 创建 Service 接口和实现

#### AiGenerateService.java

在 `service` 包下新建：

```java
package com.example.aigamenpc.service;

import com.example.aigamenpc.dto.DialogueGenerateRequest;
import com.example.aigamenpc.dto.DialogueTreeDTO;
import com.example.aigamenpc.dto.QuestGenerateRequest;
import com.example.aigamenpc.dto.QuestGenerateResultDTO;

public interface AiGenerateService {
    QuestGenerateResultDTO generateQuest(QuestGenerateRequest request);
    DialogueTreeDTO generateDialogueTree(DialogueGenerateRequest request);
}
```

#### AiGenerateServiceImpl.java

在 `service/impl` 包下新建：

```java
package com.example.aigamenpc.service.impl;

import com.example.aigamenpc.client.AiClient;
import com.example.aigamenpc.dto.QuestGenerateRequest;
import com.example.aigamenpc.dto.QuestGenerateResultDTO;
import com.example.aigamenpc.dto.DialogueGenerateRequest;
import com.example.aigamenpc.dto.DialogueTreeDTO;
import com.example.aigamenpc.entity.AiGenerateRecord;
import com.example.aigamenpc.entity.Npc;
import com.example.aigamenpc.entity.Quest;
import com.example.aigamenpc.entity.WorldSetting;
import com.example.aigamenpc.mapper.AiGenerateRecordMapper;
import com.example.aigamenpc.mapper.NpcMapper;
import com.example.aigamenpc.mapper.QuestMapper;
import com.example.aigamenpc.mapper.WorldSettingMapper;
import com.example.aigamenpc.service.AiGenerateService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

@Service
public class AiGenerateServiceImpl implements AiGenerateService {

    private final AiClient aiClient;
    private final NpcMapper npcMapper;
    private final WorldSettingMapper worldSettingMapper;
    private final QuestMapper questMapper;
    private final AiGenerateRecordMapper aiGenerateRecordMapper;
    private final ObjectMapper objectMapper;

    public AiGenerateServiceImpl(AiClient aiClient, NpcMapper npcMapper,
                                  WorldSettingMapper worldSettingMapper, QuestMapper questMapper,
                                  AiGenerateRecordMapper aiGenerateRecordMapper) {
        this.aiClient = aiClient;
        this.npcMapper = npcMapper;
        this.worldSettingMapper = worldSettingMapper;
        this.questMapper = questMapper;
        this.aiGenerateRecordMapper = aiGenerateRecordMapper;
        this.objectMapper = new ObjectMapper();
    }

    @Override
    public QuestGenerateResultDTO generateQuest(QuestGenerateRequest request) {
        // 1. 查询 NPC 和世界观
        Npc npc = npcMapper.selectById(request.getNpcId());
        WorldSetting world = worldSettingMapper.selectById(request.getWorldId());

        // 2. 拼接 Prompt
        String prompt = buildQuestPrompt(npc, world);

        // 3. 调用 AI
        String aiResponse = aiClient.chat(prompt);

        // 4. 解析 JSON
        QuestGenerateResultDTO result;
        try {
            result = objectMapper.readValue(aiResponse, QuestGenerateResultDTO.class);
        } catch (Exception e) {
            throw new RuntimeException("AI 返回格式错误: " + e.getMessage());
        }

        // 5. 保存任务到数据库
        Quest quest = new Quest();
        quest.setTitle(result.getTitle());
        quest.setQuestType(result.getQuestType());
        quest.setBackground(result.getBackground());
        quest.setObjective(result.getObjective());
        quest.setPreconditionText(result.getPrecondition());
        quest.setCompletionCondition(result.getCompletionCondition());
        quest.setFailureCondition(result.getFailureCondition());
        quest.setReward(result.getReward());
        quest.setNpcId(request.getNpcId());
        quest.setWorldId(request.getWorldId());
        quest.setStatus("NOT_STARTED");
        questMapper.insert(quest);

        // 6. 保存 AI 生成记录
        AiGenerateRecord record = new AiGenerateRecord();
        record.setGenerateType("QUEST_STORY");
        record.setInputText("NPC:" + npc.getName() + ", 世界观:" + world.getName());
        record.setPromptText(prompt);
        record.setResultText(aiResponse);
        record.setAdopted(1);
        aiGenerateRecordMapper.insert(record);

        return result;
    }

    private String buildQuestPrompt(Npc npc, WorldSetting world) {
        return """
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
            """ + world.getName() + " - " + world.getEraBackground() + "\n" + world.getCoreConflict() + """

            NPC 设定：
            """ + npc.getName() + " - " + npc.getIdentity() + "\n" + npc.getBackground() + """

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
            """;
    }

    @Override
    public DialogueTreeDTO generateDialogueTree(DialogueGenerateRequest request) {
        // 下一节实现
        return null;
    }
}
```

### 7.4 创建 AI 生成记录相关类

#### 实体类 AiGenerateRecord

在 `entity` 包下新建 `AiGenerateRecord.java`：

```java
package com.example.aigamenpc.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AiGenerateRecord {
    @TableId(type = IdType.AUTO)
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

#### Mapper

在 `mapper` 包下新建 `AiGenerateRecordMapper.java`：

```java
package com.example.aigamenpc.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.aigamenpc.entity.AiGenerateRecord;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AiGenerateRecordMapper extends BaseMapper<AiGenerateRecord> {
}
```

### 7.5 创建 Controller

在 `controller` 包下新建 `AiGenerateController.java`：

```java
package com.example.aigamenpc.controller;

import com.example.aigamenpc.dto.QuestGenerateRequest;
import com.example.aigamenpc.dto.QuestGenerateResultDTO;
import com.example.aigamenpc.entity.Npc;
import com.example.aigamenpc.entity.WorldSetting;
import com.example.aigamenpc.service.AiGenerateService;
import com.example.aigamenpc.service.NpcService;
import com.example.aigamenpc.service.WorldSettingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/ai")
public class AiGenerateController {

    private final AiGenerateService aiGenerateService;
    private final NpcService npcService;
    private final WorldSettingService worldSettingService;

    public AiGenerateController(AiGenerateService aiGenerateService,
                                 NpcService npcService,
                                 WorldSettingService worldSettingService) {
        this.aiGenerateService = aiGenerateService;
        this.npcService = npcService;
        this.worldSettingService = worldSettingService;
    }

    // 任务生成页面
    @GetMapping("/quest-generate")
    public String questGeneratePage(Model model) {
        List<Npc> npcList = npcService.listAll();
        List<WorldSetting> worldList = worldSettingService.listAll();
        model.addAttribute("npcList", npcList);
        model.addAttribute("worldList", worldList);
        return "ai/quest-generate";
    }

    // 生成任务
    @PostMapping("/generate-quest")
    public String generateQuest(@RequestParam Long npcId,
                                 @RequestParam Long worldId,
                                 Model model) {
        QuestGenerateRequest request = new QuestGenerateRequest();
        request.setNpcId(npcId);
        request.setWorldId(worldId);

        QuestGenerateResultDTO result = aiGenerateService.generateQuest(request);
        model.addAttribute("result", result);
        return "ai/quest-result";
    }
}
```

### 7.6 创建页面

在 `templates` 下新建文件夹 `ai`。

#### ai/quest-generate.html

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>AI生成任务</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background: #f5f5f5; }
        .form-container { max-width: 600px; background: white; padding: 30px; border-radius: 8px; }
        label { display: block; margin-top: 15px; font-weight: bold; }
        select { width: 100%; padding: 10px; margin-top: 5px; border: 1px solid #ddd; border-radius: 4px; }
        .btn { padding: 12px 24px; border: none; border-radius: 4px; cursor: pointer; margin-top: 20px; }
        .btn-submit { background: #E91E63; color: white; }
        .btn-back { background: #ccc; color: #333; text-decoration: none; display: inline-block; margin-left: 10px; }
    </style>
</head>
<body>
    <div class="form-container">
        <h1>🤖 AI 生成任务剧情</h1>
        <form action="/ai/generate-quest" method="post">
            <label>选择 NPC</label>
            <select name="npcId" required>
                <option value="">请选择 NPC</option>
                <option th:each="npc : ${npcList}" th:value="${npc.id}" th:text="${npc.name + ' - ' + npc.identity}"></option>
            </select>

            <label>选择世界观</label>
            <select name="worldId" required>
                <option value="">请选择世界观</option>
                <option th:each="w : ${worldList}" th:value="${w.id}" th:text="${w.name}"></option>
            </select>

            <button type="submit" class="btn btn-submit">✨ 生成任务</button>
            <a href="/" class="btn btn-back">返回</a>
        </form>
    </div>
</body>
</html>
```

#### ai/quest-result.html

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>生成结果</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background: #f5f5f5; }
        .result-container { max-width: 700px; background: white; padding: 30px; border-radius: 8px; }
        h1 { color: #E91E63; }
        .field { margin: 15px 0; }
        .field label { font-weight: bold; color: #555; display: block; margin-bottom: 5px; }
        .field .value { background: #f8f9fa; padding: 10px; border-radius: 4px; border-left: 4px solid #E91E63; }
        .btn { padding: 12px 24px; text-decoration: none; color: white; border-radius: 4px; display: inline-block; margin-top: 20px; }
        .btn-primary { background: #E91E63; }
        .btn-back { background: #666; }
    </style>
</head>
<body>
    <div class="result-container">
        <h1>✅ 任务生成成功</h1>
        <p style="color: #666;">任务已自动保存到数据库，你可以在任务管理中查看。</p>

        <div class="field">
            <label>任务名称</label>
            <div class="value" th:text="${result.title}"></div>
        </div>

        <div class="field">
            <label>任务类型</label>
            <div class="value" th:text="${result.questType}"></div>
        </div>

        <div class="field">
            <label>任务背景</label>
            <div class="value" th:text="${result.background}"></div>
        </div>

        <div class="field">
            <label>任务目标</label>
            <div class="value" th:text="${result.objective}"></div>
        </div>

        <div class="field">
            <label>前置条件</label>
            <div class="value" th:text="${result.precondition}"></div>
        </div>

        <div class="field">
            <label>完成条件</label>
            <div class="value" th:text="${result.completionCondition}"></div>
        </div>

        <div class="field">
            <label>失败条件</label>
            <div class="value" th:text="${result.failureCondition}"></div>
        </div>

        <div class="field">
            <label>任务奖励</label>
            <div class="value" th:text="${result.reward}"></div>
        </div>

        <a href="/ai/quest-generate" class="btn btn-primary">再生成一个</a>
        <a href="/quest/list" class="btn btn-back">查看任务列表</a>
    </div>
</body>
</html>
```

### 7.7 测试 AI 任务生成

1. 确保你已经有 NPC 和世界观数据
2. 访问 `http://localhost:8080/ai/quest-generate`
3. 选择 NPC 和世界观，点击"生成任务"
4. 看到生成的任务结果
5. 去任务列表页查看，新生成的任务应该已经在里面了

**本阶段完成标准**：选择 NPC 和世界观后能生成任务并保存到数据库，任务列表中能看到新任务。

---

## 第8阶段：AI 生成对话树

### 目标
选择 NPC、世界观和任务，生成对话树结构。

### 8.1 创建对话树相关 DTO

在 `dto` 包下：

#### DialogueGenerateRequest.java

```java
package com.example.aigamenpc.dto;

import lombok.Data;

@Data
public class DialogueGenerateRequest {
    private Long npcId;
    private Long worldId;
    private Long questId;
}
```

#### DialogueTreeDTO.java

```java
package com.example.aigamenpc.dto;

import lombok.Data;
import java.util.List;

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

### 8.2 创建对话树实体类和 Mapper

#### DialogueNode.java

在 `entity` 包下新建：

```java
package com.example.aigamenpc.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class DialogueNode {
    @TableId(type = IdType.AUTO)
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

#### DialogueChoice.java

在 `entity` 包下新建：

```java
package com.example.aigamenpc.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class DialogueChoice {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long nodeId;
    private String choiceText;
    private String npcResponse;
    private Long nextNodeId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
```

#### Mapper

`DialogueNodeMapper.java`：

```java
package com.example.aigamenpc.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.aigamenpc.entity.DialogueNode;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DialogueNodeMapper extends BaseMapper<DialogueNode> {
}
```

`DialogueChoiceMapper.java`：

```java
package com.example.aigamenpc.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.aigamenpc.entity.DialogueChoice;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DialogueChoiceMapper extends BaseMapper<DialogueChoice> {
}
```

### 8.3 修改 AiClient 添加对话树模拟数据

修改 `AiClient.java`，添加一个区分方法：

```java
package com.example.aigamenpc.client;

import org.springframework.stereotype.Service;

@Service
public class AiClient {

    public String chat(String prompt) {
        // 根据 prompt 内容判断返回什么
        if (prompt.contains("对话树")) {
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

        // 默认返回任务生成 JSON
        return """
        {
          "title": "失落的碑文",
          "questType": "探索任务",
          "background": "玩家从守夜人林照口中得知，西城墙附近可能隐藏着记录旧日事件的破损碑文。",
          "objective": "前往西城墙附近寻找破损碑文，并带回碑文拓片。",
          "precondition": "与林照完成第一次对话。",
          "completionCondition": "获得碑文拓片并交给林照。",
          "failureCondition": "无",
          "reward": "古城密钥碎片、林照信任度提升。"
        }
        """;
    }
}
```

### 8.4 修改 AiGenerateServiceImpl 实现对话树生成

在 `AiGenerateServiceImpl.java` 中修改 `generateDialogueTree` 方法：

```java
@Override
public DialogueTreeDTO generateDialogueTree(DialogueGenerateRequest request) {
    // 1. 查询数据
    Npc npc = npcMapper.selectById(request.getNpcId());
    WorldSetting world = worldSettingMapper.selectById(request.getWorldId());
    Quest quest = questMapper.selectById(request.getQuestId());

    // 2. 拼接 Prompt
    String prompt = buildDialoguePrompt(npc, world, quest);

    // 3. 调用 AI
    String aiResponse = aiClient.chat(prompt);

    // 4. 解析 JSON
    DialogueTreeDTO result;
    try {
        result = objectMapper.readValue(aiResponse, DialogueTreeDTO.class);
    } catch (Exception e) {
        throw new RuntimeException("AI 返回格式错误: " + e.getMessage());
    }

    // 5. 保存对话节点
    DialogueNode node = new DialogueNode();
    node.setNpcId(request.getNpcId());
    node.setQuestId(request.getQuestId());
    node.setNodeTitle("开场对话");
    node.setNpcLine(result.getNpcLine());
    node.setIsStart(1);
    dialogueNodeMapper.insert(node);

    // 6. 保存玩家选项
    for (DialogueTreeDTO.ChoiceDTO choiceDTO : result.getChoices()) {
        DialogueChoice choice = new DialogueChoice();
        choice.setNodeId(node.getId());
        choice.setChoiceText(choiceDTO.getChoiceText());
        choice.setNpcResponse(choiceDTO.getNpcResponse());
        dialogueChoiceMapper.insert(choice);
    }

    // 7. 保存 AI 生成记录
    AiGenerateRecord record = new AiGenerateRecord();
    record.setGenerateType("DIALOGUE_TREE");
    record.setInputText("NPC:" + npc.getName() + ", 任务:" + quest.getTitle());
    record.setPromptText(prompt);
    record.setResultText(aiResponse);
    record.setAdopted(1);
    aiGenerateRecordMapper.insert(record);

    return result;
}

private String buildDialoguePrompt(Npc npc, WorldSetting world, Quest quest) {
    return """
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
        """ + world.getName() + " - " + world.getStyle() + """

        NPC 设定：
        """ + npc.getName() + " - " + npc.getSpeechStyle() + "\n" + npc.getPersonality() + """

        任务信息：
        """ + quest.getTitle() + " - " + quest.getBackground() + """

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
        """;
}
```

注意需要在类中添加：

```java
private final DialogueNodeMapper dialogueNodeMapper;
private final DialogueChoiceMapper dialogueChoiceMapper;
```

以及修改构造函数：

```java
public AiGenerateServiceImpl(AiClient aiClient, NpcMapper npcMapper,
                              WorldSettingMapper worldSettingMapper, QuestMapper questMapper,
                              AiGenerateRecordMapper aiGenerateRecordMapper,
                              DialogueNodeMapper dialogueNodeMapper,
                              DialogueChoiceMapper dialogueChoiceMapper) {
    this.aiClient = aiClient;
    this.npcMapper = npcMapper;
    this.worldSettingMapper = worldSettingMapper;
    this.questMapper = questMapper;
    this.aiGenerateRecordMapper = aiGenerateRecordMapper;
    this.dialogueNodeMapper = dialogueNodeMapper;
    this.dialogueChoiceMapper = dialogueChoiceMapper;
    this.objectMapper = new ObjectMapper();
}
```

### 8.5 修改 Controller 添加对话树接口

在 `AiGenerateController.java` 中添加：

```java
@Autowired
private QuestService questService;

// 对话树生成页面
@GetMapping("/dialogue-generate")
public String dialogueGeneratePage(Model model) {
    List<Npc> npcList = npcService.listAll();
    List<WorldSetting> worldList = worldSettingService.listAll();
    List<Quest> questList = questService.listAll();
    model.addAttribute("npcList", npcList);
    model.addAttribute("worldList", worldList);
    model.addAttribute("questList", questList);
    return "ai/dialogue-generate";
}

// 生成对话树
@PostMapping("/generate-dialogue")
public String generateDialogue(@RequestParam Long npcId,
                                @RequestParam Long worldId,
                                @RequestParam Long questId,
                                Model model) {
    DialogueGenerateRequest request = new DialogueGenerateRequest();
    request.setNpcId(npcId);
    request.setWorldId(worldId);
    request.setQuestId(questId);

    DialogueTreeDTO result = aiGenerateService.generateDialogueTree(request);
    model.addAttribute("result", result);
    return "ai/dialogue-result";
}
```

需要导入：
```java
import com.example.aigamenpc.dto.DialogueGenerateRequest;
import com.example.aigamenpc.dto.DialogueTreeDTO;
import com.example.aigamenpc.entity.Quest;
import com.example.aigamenpc.service.QuestService;
import org.springframework.beans.factory.annotation.Autowired;
```

### 8.6 创建对话树页面

#### ai/dialogue-generate.html

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>AI生成对话树</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background: #f5f5f5; }
        .form-container { max-width: 600px; background: white; padding: 30px; border-radius: 8px; }
        label { display: block; margin-top: 15px; font-weight: bold; }
        select { width: 100%; padding: 10px; margin-top: 5px; border: 1px solid #ddd; border-radius: 4px; }
        .btn { padding: 12px 24px; border: none; border-radius: 4px; cursor: pointer; margin-top: 20px; }
        .btn-submit { background: #9C27B0; color: white; }
        .btn-back { background: #ccc; color: #333; text-decoration: none; display: inline-block; margin-left: 10px; }
    </style>
</head>
<body>
    <div class="form-container">
        <h1>🗣️ AI 生成 NPC 对话树</h1>
        <form action="/ai/generate-dialogue" method="post">
            <label>选择 NPC</label>
            <select name="npcId" required>
                <option value="">请选择 NPC</option>
                <option th:each="npc : ${npcList}" th:value="${npc.id}" th:text="${npc.name + ' - ' + npc.identity}"></option>
            </select>

            <label>选择世界观</label>
            <select name="worldId" required>
                <option value="">请选择世界观</option>
                <option th:each="w : ${worldList}" th:value="${w.id}" th:text="${w.name}"></option>
            </select>

            <label>选择任务</label>
            <select name="questId" required>
                <option value="">请选择任务</option>
                <option th:each="q : ${questList}" th:value="${q.id}" th:text="${q.title}"></option>
            </select>

            <button type="submit" class="btn btn-submit">✨ 生成对话树</button>
            <a href="/" class="btn btn-back">返回</a>
        </form>
    </div>
</body>
</html>
```

#### ai/dialogue-result.html

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>对话树生成结果</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background: #f5f5f5; }
        .result-container { max-width: 700px; background: white; padding: 30px; border-radius: 8px; }
        h1 { color: #9C27B0; }
        .npc-line { background: #f3e5f5; padding: 20px; border-radius: 8px; margin: 20px 0; border-left: 5px solid #9C27B0; }
        .choice { background: #e8f5e9; padding: 15px; margin: 10px 0; border-radius: 8px; }
        .response { background: #fff3e0; padding: 10px; margin: 5px 0 15px 20px; border-radius: 4px; }
        .btn { padding: 12px 24px; text-decoration: none; color: white; border-radius: 4px; display: inline-block; margin-top: 20px; }
        .btn-primary { background: #9C27B0; }
        .btn-back { background: #666; }
    </style>
</head>
<body>
    <div class="result-container">
        <h1>✅ 对话树生成成功</h1>
        <p style="color: #666;">对话树已自动保存到数据库。</p>

        <div class="npc-line">
            <strong>🎭 NPC 说：</strong>
            <p th:text="${result.npcLine}" style="font-size: 18px; margin: 10px 0;"></p>
        </div>

        <h3>💬 玩家选项与回应：</h3>
        <div th:each="choice, iter : ${result.choices}">
            <div class="choice">
                <strong>选项 <span th:text="${iter.index + 1}"></span>：</strong>
                <span th:text="${choice.choiceText}"></span>
            </div>
            <div class="response">
                <strong>🗨️ NPC 回应：</strong>
                <span th:text="${choice.npcResponse}"></span>
            </div>
        </div>

        <a href="/ai/dialogue-generate" class="btn btn-primary">再生成一个</a>
        <a href="/" class="btn btn-back">返回首页</a>
    </div>
</body>
</html>
```

### 8.7 测试对话树生成

1. 确保有 NPC、世界观和任务数据
2. 访问 `http://localhost:8080/ai/dialogue-generate`
3. 选择 NPC、世界观和任务，点击生成
4. 查看生成的对话树

**本阶段完成标准**：能生成对话树并保存到数据库，页面能展示 NPC 台词和玩家选项。

---

## 第9阶段：AI 生成记录

### 目标
查看所有 AI 生成记录，包括 Prompt 和结果。

### 9.1 创建 Service

在 `service` 包下新建 `AiGenerateRecordService.java`：

```java
package com.example.aigamenpc.service;

import com.example.aigamenpc.entity.AiGenerateRecord;
import java.util.List;

public interface AiGenerateRecordService {
    List<AiGenerateRecord> listAll();
    AiGenerateRecord getById(Long id);
}
```

在 `service/impl` 包下新建 `AiGenerateRecordServiceImpl.java`：

```java
package com.example.aigamenpc.service.impl;

import com.example.aigamenpc.entity.AiGenerateRecord;
import com.example.aigamenpc.mapper.AiGenerateRecordMapper;
import com.example.aigamenpc.service.AiGenerateRecordService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AiGenerateRecordServiceImpl implements AiGenerateRecordService {

    private final AiGenerateRecordMapper aiGenerateRecordMapper;

    public AiGenerateRecordServiceImpl(AiGenerateRecordMapper aiGenerateRecordMapper) {
        this.aiGenerateRecordMapper = aiGenerateRecordMapper;
    }

    @Override
    public List<AiGenerateRecord> listAll() {
        return aiGenerateRecordMapper.selectList(null);
    }

    @Override
    public AiGenerateRecord getById(Long id) {
        return aiGenerateRecordMapper.selectById(id);
    }
}
```

### 9.2 修改 Controller

在 `AiGenerateController.java` 中添加：

```java
private final AiGenerateRecordService aiGenerateRecordService;

// 修改构造函数，添加 aiGenerateRecordService 参数

// 生成记录列表
@GetMapping("/record/list")
public String recordList(Model model) {
    List<AiGenerateRecord> records = aiGenerateRecordService.listAll();
    model.addAttribute("records", records);
    return "ai/record-list";
}

// 生成记录详情
@GetMapping("/record/{id}")
public String recordDetail(@PathVariable Long id, Model model) {
    AiGenerateRecord record = aiGenerateRecordService.getById(id);
    model.addAttribute("record", record);
    return "ai/record-detail";
}
```

### 9.3 创建页面

#### ai/record-list.html

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>AI生成记录</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background: #f5f5f5; }
        h1 { color: #333; }
        table { width: 100%; border-collapse: collapse; background: white; }
        th, td { padding: 12px; text-align: left; border-bottom: 1px solid #ddd; }
        th { background: #607D8B; color: white; }
        tr:hover { background: #f1f1f1; }
        .btn { padding: 8px 16px; text-decoration: none; color: white; border-radius: 4px; margin-right: 5px; display: inline-block; }
        .btn-view { background: #607D8B; }
        .type-quest { color: #E91E63; font-weight: bold; }
        .type-dialogue { color: #9C27B0; font-weight: bold; }
        .adopted-yes { color: #4CAF50; }
        .adopted-no { color: #f44336; }
        .mb-20 { margin-bottom: 20px; }
    </style>
</head>
<body>
    <h1>📝 AI 生成记录</h1>
    <div class="mb-20">
        <a href="/" class="btn btn-view" style="background:#666;">返回首页</a>
    </div>
    <table>
        <tr>
            <th>ID</th>
            <th>生成类型</th>
            <th>输入内容</th>
            <th>是否采纳</th>
            <th>生成时间</th>
            <th>操作</th>
        </tr>
        <tr th:each="r : ${records}">
            <td th:text="${r.id}"></td>
            <td>
                <span th:class="${r.generateType == 'QUEST_STORY'} ? 'type-quest' : 'type-dialogue'"
                      th:text="${r.generateType == 'QUEST_STORY'} ? '任务剧情' : '对话树'"></span>
            </td>
            <td th:text="${r.inputText}"></td>
            <td>
                <span th:class="${r.adopted == 1} ? 'adopted-yes' : 'adopted-no'"
                      th:text="${r.adopted == 1} ? '✓ 已采纳' : '✗ 未采纳'"></span>
            </td>
            <td th:text="${r.createTime}"></td>
            <td>
                <a th:href="@{/ai/record/{id}(id=${r.id})}" class="btn btn-view">查看详情</a>
            </td>
        </tr>
    </table>
</body>
</html>
```

#### ai/record-detail.html

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>生成记录详情</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background: #f5f5f5; }
        .detail-container { max-width: 900px; background: white; padding: 30px; border-radius: 8px; }
        h1 { color: #607D8B; }
        .section { margin: 20px 0; }
        .section label { font-weight: bold; color: #555; display: block; margin-bottom: 8px; }
        .section pre { background: #f8f9fa; padding: 15px; border-radius: 4px; border-left: 4px solid #607D8B; white-space: pre-wrap; word-wrap: break-word; }
        .btn { padding: 12px 24px; text-decoration: none; color: white; border-radius: 4px; display: inline-block; margin-top: 20px; }
        .btn-back { background: #607D8B; }
    </style>
</head>
<body>
    <div class="detail-container">
        <h1>📋 生成记录详情</h1>

        <div class="section">
            <label>生成类型</label>
            <pre th:text="${record.generateType}"></pre>
        </div>

        <div class="section">
            <label>输入内容</label>
            <pre th:text="${record.inputText}"></pre>
        </div>

        <div class="section">
            <label>Prompt（发给 AI 的指令）</label>
            <pre th:text="${record.promptText}"></pre>
        </div>

        <div class="section">
            <label>AI 原始输出</label>
            <pre th:text="${record.resultText}"></pre>
        </div>

        <div class="section">
            <label>是否采纳</label>
            <pre th:text="${record.adopted == 1} ? '已采纳' : '未采纳'"></pre>
        </div>

        <div class="section">
            <label>生成时间</label>
            <pre th:text="${record.createTime}"></pre>
        </div>

        <a href="/ai/record/list" class="btn btn-back">返回列表</a>
    </div>
</body>
</html>
```

### 9.4 测试生成记录

先多生成几次任务和对话树，然后访问 `http://localhost:8080/ai/record/list` 查看记录。

**本阶段完成标准**：能看到所有 AI 生成记录，能查看每次生成的 Prompt 和 AI 输出。

---

## 第10阶段：首页统计与系统完善

### 目标
做一个首页，展示数据统计和各个模块的入口。

### 10.1 创建首页 Controller

在 `controller` 包下新建 `IndexController.java`：

```java
package com.example.aigamenpc.controller;

import com.example.aigamenpc.service.AiGenerateRecordService;
import com.example.aigamenpc.service.NpcService;
import com.example.aigamenpc.service.QuestService;
import com.example.aigamenpc.service.WorldSettingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {

    private final NpcService npcService;
    private final WorldSettingService worldSettingService;
    private final QuestService questService;
    private final AiGenerateRecordService aiGenerateRecordService;

    public IndexController(NpcService npcService, WorldSettingService worldSettingService,
                           QuestService questService, AiGenerateRecordService aiGenerateRecordService) {
        this.npcService = npcService;
        this.worldSettingService = worldSettingService;
        this.questService = questService;
        this.aiGenerateRecordService = aiGenerateRecordService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("npcCount", npcService.listAll().size());
        model.addAttribute("worldCount", worldSettingService.listAll().size());
        model.addAttribute("questCount", questService.listAll().size());
        model.addAttribute("aiCount", aiGenerateRecordService.listAll().size());
        return "index";
    }
}
```

### 10.2 创建首页页面

在 `templates` 下新建 `index.html`：

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>游戏NPC对话树与任务剧情智能生成系统</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Microsoft YaHei', Arial, sans-serif; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); min-height: 100vh; }
        .container { max-width: 1200px; margin: 0 auto; padding: 40px 20px; }
        .header { text-align: center; color: white; margin-bottom: 40px; }
        .header h1 { font-size: 36px; margin-bottom: 10px; }
        .header p { font-size: 18px; opacity: 0.9; }

        .stats { display: grid; grid-template-columns: repeat(4, 1fr); gap: 20px; margin-bottom: 40px; }
        .stat-card { background: white; padding: 30px; border-radius: 12px; text-align: center; box-shadow: 0 4px 20px rgba(0,0,0,0.1); }
        .stat-card .number { font-size: 36px; font-weight: bold; color: #667eea; }
        .stat-card .label { color: #666; margin-top: 8px; }

        .modules { display: grid; grid-template-columns: repeat(3, 1fr); gap: 20px; }
        .module-card { background: white; padding: 30px; border-radius: 12px; text-decoration: none; color: #333; transition: transform 0.2s, box-shadow 0.2s; }
        .module-card:hover { transform: translateY(-5px); box-shadow: 0 8px 30px rgba(0,0,0,0.15); }
        .module-card .icon { font-size: 40px; margin-bottom: 15px; }
        .module-card h3 { font-size: 20px; margin-bottom: 8px; }
        .module-card p { color: #666; font-size: 14px; }

        .npc { border-top: 4px solid #4CAF50; }
        .world { border-top: 4px solid #673AB7; }
        .quest { border-top: 4px solid #FF9800; }
        .ai-quest { border-top: 4px solid #E91E63; }
        .ai-dialogue { border-top: 4px solid #9C27B0; }
        .record { border-top: 4px solid #607D8B; }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>🎮 游戏 NPC 对话树与任务剧情智能生成系统</h1>
            <p>基于 Spring Boot + MySQL + AI 大模型的游戏剧情内容生产平台</p>
        </div>

        <div class="stats">
            <div class="stat-card">
                <div class="number" th:text="${npcCount}">0</div>
                <div class="label">NPC 数量</div>
            </div>
            <div class="stat-card">
                <div class="number" th:text="${worldCount}">0</div>
                <div class="label">世界观数量</div>
            </div>
            <div class="stat-card">
                <div class="number" th:text="${questCount}">0</div>
                <div class="label">任务数量</div>
            </div>
            <div class="stat-card">
                <div class="number" th:text="${aiCount}">0</div>
                <div class="label">AI 生成次数</div>
            </div>
        </div>

        <div class="modules">
            <a href="/npc/list" class="module-card npc">
                <div class="icon">👤</div>
                <h3>NPC 管理</h3>
                <p>管理游戏中的 NPC 角色信息，包括性格、背景、说话风格等</p>
            </a>
            <a href="/world/list" class="module-card world">
                <div class="icon">🌍</div>
                <h3>世界观管理</h3>
                <p>管理游戏世界观设定，包括势力、冲突、地点等</p>
            </a>
            <a href="/quest/list" class="module-card quest">
                <div class="icon">📜</div>
                <h3>任务管理</h3>
                <p>管理游戏任务，支持任务状态机流转</p>
            </a>
            <a href="/ai/quest-generate" class="module-card ai-quest">
                <div class="icon">✨</div>
                <h3>AI 生成任务</h3>
                <p>根据 NPC 和世界观，使用 AI 自动生成任务剧情</p>
            </a>
            <a href="/ai/dialogue-generate" class="module-card ai-dialogue">
                <div class="icon">🗣️</div>
                <h3>AI 生成对话树</h3>
                <p>根据 NPC 和任务，使用 AI 自动生成对话分支</p>
            </a>
            <a href="/ai/record/list" class="module-card record">
                <div class="icon">📝</div>
                <h3>生成记录</h3>
                <p>查看所有 AI 生成记录，包括 Prompt 和输出结果</p>
            </a>
        </div>
    </div>
</body>
</html>
```

### 10.3 最终测试

启动项目，访问 `http://localhost:8080`，你应该看到一个漂亮的首页，包含：
- 数据统计卡片
- 6 个功能模块入口

逐个点击每个入口，测试所有功能是否正常。

**本阶段完成标准**：首页正常显示，所有模块入口可点击，数据统计正确。

---

## 🎉 恭喜！系统开发完成

你已经完成了一个完整的系统，包括：
- ✅ NPC 管理
- ✅ 世界观管理
- ✅ 任务管理（含状态机）
- ✅ AI 生成任务剧情
- ✅ AI 生成 NPC 对话树
- ✅ AI 生成记录
- ✅ 首页统计

---

## 🔧 进阶：接入真实 AI API（可选）

目前 `AiClient` 返回的是固定 JSON。如果你想接入真实的大模型（比如 OpenAI、通义千问、文心一言等），修改 `AiClient.java`：

```java
package com.example.aigamenpc.client;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AiClient {

    private final RestTemplate restTemplate = new RestTemplate();

    // 用你的真实 API Key
    private static final String API_KEY = "your-api-key-here";
    private static final String API_URL = "https://api.openai.com/v1/chat/completions";

    public String chat(String prompt) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(API_KEY);

        Map<String, Object> message = new HashMap<>();
        message.put("role", "user");
        message.put("content", prompt);

        Map<String, Object> body = new HashMap<>();
        body.put("model", "gpt-3.5-turbo");
        body.put("messages", List.of(message));

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(API_URL, request, Map.class);
        Map result = response.getBody();
        List choices = (List) result.get("choices");
        Map firstChoice = (Map) choices.get(0);
        Map messageMap = (Map) firstChoice.get("message");
        return (String) messageMap.get("content");
    }
}
```

> 注意：需要引入 `spring-boot-starter-web`（已引入）

---

## 📝 课设报告写作建议

按照以下目录写报告：

```
第一章 绪论
  1.1 项目背景
  1.2 项目意义

第二章 系统需求分析
  2.1 功能需求（列出所有功能）
  2.2 非功能需求（性能、安全性等）

第三章 系统总体设计
  3.1 系统架构（画三层架构图）
  3.2 数据库设计（画 ER 图）
  3.3 功能模块设计

第四章 系统详细设计与实现
  4.1 NPC 管理模块
  4.2 世界观管理模块
  4.3 任务管理模块
  4.4 AI 生成模块
  4.5 生成记录模块

第五章 系统测试
  5.1 测试环境
  5.2 功能测试（截图）
  5.3 AI 生成测试（截图）

第六章 总结与展望
```

---

## 🎯 答辩要点

答辩时重点讲这些，不要只讲"我调用了 AI 接口"：

1. **NPC 建模**：怎么设计 NPC 的属性，为什么这样设计
2. **世界观约束**：世界观如何约束 AI 生成内容的一致性
3. **任务状态机**：状态有哪些，流转规则是什么
4. **对话树结构**：怎么把分支对话保存到数据库（dialogue_node + dialogue_choice）
5. **AI 结构化输出**：怎么通过 Prompt 让 AI 输出 JSON，后端怎么解析
6. **生成记录追溯**：为什么要保存生成记录，有什么作用

---

## ❓ 常见问题

**Q: 项目启动报错怎么办？**
- 检查 MySQL 是否启动
- 检查 `application.properties` 中的密码是否正确
- 检查数据库和表是否创建成功

**Q: 页面显示 404？**
- 检查 Controller 的 `@RequestMapping` 路径
- 检查 HTML 文件是否在 `templates` 目录下

**Q: 中文乱码？**
- 数据库字符集设为 `utf8mb4`
- IDEA 右下角编码设为 UTF-8
- `application.properties` 中加了 `useUnicode=true&characterEncoding=utf-8`

**Q: 不会写前端页面怎么办？**
- 直接用本教程提供的 HTML 代码
- 不需要学太多前端，先保证功能跑通

---

## 📚 附录：测试数据

### NPC 测试数据

| 字段 | 内容 |
|------|------|
| 名称 | 林照 |
| 身份 | 古城守夜人 |
| 性格 | 沉默、谨慎、有秘密 |
| 阵营 | 守城者 |
| 背景故事 | 林照年轻时曾参与西城门守卫战，是少数幸存者之一。他知道西城门失守的部分真相，但一直不愿主动提起。 |
| 说话风格 | 短句、含蓄、带有警告意味 |
| 所在地点 | 西城门 |
| 与玩家关系 | 初次见面，对玩家保持警惕 |

### 世界观测试数据

| 字段 | 内容 |
|------|------|
| 世界名称 | 云麓古城 |
| 时代背景 | 架空古代，一座被群山和迷雾包围的古城。古城曾经是旧王朝的边防重镇，如今只剩下守城者、商旅和寻找遗迹的旅人。 |
| 主要势力 | 守城者、商旅会、旧王族残部、碑文研究者 |
| 核心冲突 | 古城地下封印逐渐松动，不同势力都在寻找记载封印真相的古老碑文 |
| 重要地点 | 西城门、旧王陵、碑文塔、地下水道、雾隐街 |
| 历史事件 | 三十年前，西城门曾经失守，许多守城者在那场事件中死亡。事件真相被记录在破碎碑文中。 |
| 整体风格 | 悬疑、古风、克制、带有宿命感 |

---

**祝你课程设计顺利！有问题随时问。🎉**
