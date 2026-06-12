# 使用 Emacs 手动搭建项目（替代 IntelliJ IDEA 第一阶段）

> 本教程面向不使用 IntelliJ IDEA、偏好 Emacs 或其他文本编辑器的开发者。
> 内容与 `TUTORIAL.md` 第一阶段完全等价，仅改用命令行 + 手动编辑方式完成。

---

## 前置要求

与 `TUTORIAL.md` 第 0 阶段相同，确保以下工具已安装并可正常运行：

- **JDK 17+**
- **Maven 3.9+**
- **MySQL 8.0**
- **Emacs**（或其他你惯用的文本编辑器）

验证命令：

```bash
java -version
mvn -v
```

---

## 方案一：从 Spring Initializr 下载（推荐，最简单）

Spring Initializr 是 IDEA 中 "New → Project → Spring Initializr" 背后的官方 Web 服务，直接用它生成项目即可完全跳过 IDE。

### 1.1 下载项目骨架

访问 https://start.spring.io/ ，按下图填写：

| 字段 | 值 |
|------|-----|
| **Project** | Maven |
| **Language** | Java |
| **Spring Boot** | 3.4.x（选择最新的稳定版本） |
| **Group** | `com.example` |
| **Artifact** | `ai-game-npc-system` |
| **Name** | `ai-game-npc-system` |
| **Package name** | `com.example.aigamenpc` |
| **Packaging** | Jar |
| **Java** | 17 |

**右侧点击 "Add Dependencies"，勾选以下 5 项：**

- `Spring Web`
- `Thymeleaf`
- `Spring Boot DevTools`
- `MySQL Driver`
- `Lombok`

点击 **"GENERATE"**，浏览器会下载 `ai-game-npc-system.zip`。

### 1.2 解压到工作目录

```bash
# 假设下载文件在 ~/Downloads/
cd /Users/rytukim/Documents/code/AINPCGameSystem/
unzip ~/Downloads/ai-game-npc-system.zip
```

解压后你会得到如下目录结构：

```
ai-game-npc-system/
├── mvnw
├── mvnw.cmd
├── pom.xml
├── HELP.md
└── src/
    ├── main/
    │   ├── java/com/example/aigamenpc/
    │   │   └── AiGameNpcApplication.java
    │   └── resources/
    │       ├── application.properties
    │       ├── static/
    │       └── templates/
    └── test/
        └── java/
```

### 1.3 添加 MyBatis-Plus 依赖

Spring Initializr **没有** MyBatis-Plus，需要手动添加。用 Emacs 打开 `pom.xml`，在 `<dependencies>` 标签内追加：

```xml
<!-- MyBatis-Plus -->
<dependency>
    <groupId>com.baomidou</groupId>
    <artifactId>mybatis-plus-boot-starter</artifactId>
    <version>3.5.5</version>
</dependency>

<!-- Jackson JSR310（处理 JDK8 日期时间） -->
<dependency>
    <groupId>com.fasterxml.jackson.datatype</groupId>
    <artifactId>jackson-datatype-jsr310</artifactId>
</dependency>
```

保存后运行一次 Maven，让依赖下载完毕：

```bash
cd ai-game-npc-system
mvn dependency:resolve
```

---

## 方案二：纯手动 Maven 创建（完全从零搭建）

如果你不想用 Spring Initializr，可以手动创建每一个文件和目录。

### 2.1 创建 Maven 标准目录结构

```bash
cd /Users/rytukim/Documents/code/AINPCGameSystem/
mkdir -p ai-game-npc-system/src/main/java/com/example/aigamenpc
mkdir -p ai-game-npc-system/src/main/resources/static
mkdir -p ai-game-npc-system/src/main/resources/templates
mkdir -p ai-game-npc-system/src/test/java
mkdir -p ai-game-npc-system/src/test/resources
```

### 2.2 创建 `pom.xml`

在 `ai-game-npc-system/pom.xml` 中写入：

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
                             http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.4.0</version>
        <relativePath/>
    </parent>

    <groupId>com.example</groupId>
    <artifactId>ai-game-npc-system</artifactId>
    <version>1.0.0</version>
    <name>ai-game-npc-system</name>
    <description>基于 Spring Boot 的游戏 NPC 对话树与任务剧情智能生成系统</description>

    <properties>
        <java.version>17</java.version>
    </properties>

    <dependencies>
        <!-- Spring Web -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>

        <!-- Thymeleaf -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-thymeleaf</artifactId>
        </dependency>

        <!-- Spring Boot DevTools -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-devtools</artifactId>
            <scope>runtime</scope>
        </dependency>

        <!-- MySQL Driver -->
        <dependency>
            <groupId>com.mysql</groupId>
            <artifactId>mysql-connector-j</artifactId>
            <scope>runtime</scope>
        </dependency>

        <!-- Lombok -->
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
            <optional>true</optional>
        </dependency>

        <!-- MyBatis-Plus -->
        <dependency>
            <groupId>com.baomidou</groupId>
            <artifactId>mybatis-plus-boot-starter</artifactId>
            <version>3.5.5</version>
        </dependency>

        <!-- Jackson JSR310 -->
        <dependency>
            <groupId>com.fasterxml.jackson.datatype</groupId>
            <artifactId>jackson-datatype-jsr310</artifactId>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>
```

### 2.3 下载依赖

```bash
cd ai-game-npc-system
mvn dependency:resolve
```

---

## 后续配置（两种方案都需完成）

无论你用方案一还是方案二，都需要继续创建/修改以下两个核心文件。

### 3.1 修改启动类

用 Emacs 打开或创建 `src/main/java/com/example/aigamenpc/AiGameNpcApplication.java`，写入：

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

> `@MapperScan` 告诉 Spring 去 `com.example.aigamenpc.mapper` 包下扫描所有的 MyBatis Mapper 接口，后续写 Mapper 时不需要在每个类上加 `@Mapper`。

### 3.2 配置数据库连接

用 Emacs 打开或创建 `src/main/resources/application.properties`，写入：

```properties
# =============================================
# 数据源配置
# =============================================
spring.datasource.url=jdbc:mysql://localhost:3306/ai_game_npc_system?useUnicode=true&characterEncoding=utf-8&serverTimezone=Asia/Shanghai
spring.datasource.username=root
spring.datasource.password=123456

# =============================================
# MyBatis-Plus 配置
# =============================================
# 开启 SQL 日志（开发阶段方便调试）
mybatis-plus.configuration.log-impl=org.apache.ibatis.logging.stdout.StdOutImpl
# 逻辑删除字段配置
mybatis-plus.global-config.db-config.logic-delete-field=deleted
mybatis-plus.global-config.db-config.logic-delete-value=1
mybatis-plus.global-config.db-config.logic-not-delete-value=0

# =============================================
# Thymeleaf 配置
# =============================================
# 开发时关闭缓存，修改页面后刷新浏览器即可看到效果
spring.thymeleaf.cache=false

# =============================================
# 服务器端口
# =============================================
server.port=8080
```

> **注意**：请把 `spring.datasource.password` 改为你本地 MySQL 的 root 密码。

---

## 启动测试

### 4.1 先创建数据库

在 MySQL 中执行（可用命令行 `mysql -u root -p` 进入）：

```sql
CREATE DATABASE ai_game_npc_system
    DEFAULT CHARACTER SET utf8mb4
    COLLATE utf8mb4_general_ci;
```

### 4.2 编译并运行项目

```bash
cd ai-game-npc-system
mvn spring-boot:run
```

如果看到类似以下的日志，说明启动成功：

```
Tomcat started on port 8080 (http)
Started AiGameNpcApplication in x.xxx seconds
```

打开浏览器访问 http://localhost:8080 ，此时应该看到 Whitelabel Error Page（因为还没有写页面和接口，这是正常的）。

### 4.3 停止服务

在 Emacs 的 `*compilation*` 缓冲区按 `C-c C-c`，或在终端中按 `Ctrl+C`。

---

## Emacs 开发建议

| 功能 | 推荐方案 |
|------|---------|
| **代码补全 / 跳转** | `lsp-java` + `eglot`（后端使用 Eclipse JDT Language Server） |
| **项目导航** | `projectile` 或 Emacs 29+ 内置的 `project.el` |
| **编译 / 运行** | `M-x compile` → 输入 `mvn spring-boot:run` |
| **测试运行** | `M-x compile` → 输入 `mvn test` |
| **Maven 依赖树** | 终端运行 `mvn dependency:tree` |
| **调试** | `dap-java`（通过 Debug Adapter Protocol 连接 JVM） |
| **Thymeleaf 模板编辑** | `web-mode` 或 `html-mode` 即可 |

---

## 与 TUTORIAL.md 的对应关系

| TUTORIAL.md 第 1 阶段步骤 | 本文档替代方式 |
|--------------------------|---------------|
| 1.1 使用 IDEA 的 Spring Initializr 创建项目 | 方案一：直接在浏览器访问 start.spring.io 下载；或方案二：纯手动创建 |
| 1.2 在 IDEA 图形界面勾选依赖 | 在 Spring Initializr 网页勾选；或手动编辑 `pom.xml` |
| 1.3 配置 `pom.xml` 添加 MyBatis-Plus | 用 Emacs 编辑 `pom.xml`，追加依赖后 `mvn dependency:resolve` |
| 1.4 写启动类、配置数据库 | 用 Emacs 编辑 `.java` 和 `.properties` 文件 |
| 1.5 点击 IDEA 的 "Run" 按钮 | 终端运行 `mvn spring-boot:run` |

---

## 下一步

完成以上步骤后，你的项目就已经和 `TUTORIAL.md` 第一阶段结束时的状态完全一致。接下来请继续阅读 `TUTORIAL.md` 的 **第 2 阶段：数据库搭建**，后续所有代码编写均可在 Emacs 中完成。
