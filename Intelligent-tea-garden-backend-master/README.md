## GreenLeaf 智慧茶园后端

[![Java](https://img.shields.io/badge/Java-8+-red)](https://adoptium.net/) [![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.6.4-brightgreen)](https://spring.io/projects/spring-boot) [![MyBatis--Plus](https://img.shields.io/badge/MyBatis--Plus-3.5.1-blue)](https://baomidou.com/) [![Knife4j](https://img.shields.io/badge/Knife4j-2.0.9-orange)](https://doc.xiaominfo.com/)

GreenLeaf 智慧茶园后端服务，提供茶园物联网数据接入、土壤与灌溉监测、收益统计与 AI 助手能力，支持本地开发与 Docker 部署。

作者：黄浩森

---

### 目录

- **项目简介**
- **功能特性**
- **技术栈**
- **快速开始**
- **配置说明**
- **Docker 部署**
- **数据库初始化**
- **目录结构**
- **常用命令**
- **常见问题**
- **贡献**
- **许可与声明**

---

### 项目简介

本项目是“智能茶园”系统的后端，采用 Spring Boot + MyBatis-Plus 构建，融合物联网 MQTT 数据采集与 AI 问答助手能力，提供标准化 RESTful API 与在线接口文档。

接口文档默认地址（本地开发环境）：`http://localhost:8089/api/doc.html`

---

### 功能特性

- **物联网数据接入**：基于 MQTT（Eclipse Paho），对接阿里云物联网平台。
- **土壤与灌溉监测**：土壤温湿度、养分、灌溉状态与流量等数据管理。
- **茶园信息与收益**：茶园档案、产量、收益记录管理。
- **AI 助手**：面向茶园管理的问答与建议（基于文心相关 SDK，可替换为自有大模型）。
- **接口文档**：集成 Knife4j，开箱即用。
- **环境区分**：`application.yml`（本地）与 `application-prod.yml`（生产）。

---

### 技术栈

- **语言与框架**：Java 8+、Spring Boot 2.6.4、Spring MVC
- **数据访问**：MyBatis-Plus 3.5.1、MyBatis、MySQL 8+
- **物联网**：Eclipse Paho MQTT 1.2.1
- **API 文档**：Knife4j 2.0.9
- **其他**：Lombok、Gson、AspectJ

---

### 快速开始

1) 环境要求
- JDK 8+
- Maven 3.6+
- MySQL 8+

2) 克隆项目
```bash
git clone https://your.repo.url/intelligent-tea-garden-backend.git
cd intelligent-tea-garden-backend
```

3) 初始化数据库
```bash
mysql -u root -p < sql/database.sql
```

4) 配置应用
- 编辑 `src/main/resources/application.yml` 数据库与 MQTT/AI 信息，或使用环境变量覆盖（见“配置说明”）。

5) 启动服务（本地）
```bash
./mvnw spring-boot:run
# 或打包运行
./mvnw clean package -DskipTests
java -jar target/IntelligenceTeaGarden-backend-0.0.1-SNAPSHOT.jar
```

6) 访问接口文档
- 本地开发：`http://localhost:8089/api/doc.html`

---

### 配置说明

默认配置位于 `src/main/resources/application.yml`，生产配置位于 `src/main/resources/application-prod.yml`。

- **服务**：`server.port`、`server.servlet.context-path`（默认 `8089` 与 `/api`）
- **数据库**：`spring.datasource.url`、`username`、`password`
- **日志与 MyBatis-Plus**：逻辑删除、控制台日志输出
- **MQTT（阿里云物联网）**：`iot.broker`、`clientId`、`username`、`password`、`topicFilter`
- **AI 密钥**：`ai.wenxin.apiKey`、`ai.wenxin.secretKey`

强烈建议在生产环境通过环境变量覆盖敏感配置，避免将密钥写入仓库：

```bash
# 数据库
export SPRING_DATASOURCE_URL="jdbc:mysql://localhost:3306/teagarden?serverTimezone=GMT%2B8"
export SPRING_DATASOURCE_USERNAME="root"
export SPRING_DATASOURCE_PASSWORD="your_password"

# MQTT
export IOT_BROKER="ssl://<productKey>.iot-as-mqtt.cn-shanghai.aliyuncs.com:443"
export IOT_CLIENTID="<your_client_id>"
export IOT_USERNAME="<device>&<productKey>"
export IOT_PASSWORD="<signed_password>"
export IOT_TOPICFILTER="/sys/<productKey>/<device>/thing/event/property/post"

# AI
export AI_WENXIN_APIKEY="<your_api_key>"
export AI_WENXIN_SECRETKEY="<your_secret_key>"

# 以 prod 启动并启用环境覆盖
java -jar target/IntelligenceTeaGarden-backend-0.0.1-SNAPSHOT.jar \
  --spring.profiles.active=prod \
  --spring.datasource.url=$SPRING_DATASOURCE_URL \
  --spring.datasource.username=$SPRING_DATASOURCE_USERNAME \
  --spring.datasource.password=$SPRING_DATASOURCE_PASSWORD \
  --iot.broker=$IOT_BROKER \
  --iot.clientId=$IOT_CLIENTID \
  --iot.username=$IOT_USERNAME \
  --iot.password=$IOT_PASSWORD \
  --iot.topicFilter=$IOT_TOPICFILTER \
  --ai.wenxin.apiKey=$AI_WENXIN_APIKEY \
  --ai.wenxin.secretKey=$AI_WENXIN_SECRETKEY
```

---

### Docker 部署

项目已包含 `Dockerfile`，可直接构建镜像与运行：

```bash
# 1. 打包
./mvnw clean package -DskipTests

# 2. 构建镜像（示例）
docker build -t tea-garden-backend:latest .

# 3. 运行容器（按需映射端口与传参）
docker run -d --name tea-garden-backend \
  -p 8089:8089 \
  -e SPRING_PROFILES_ACTIVE=prod \
  -e SPRING_DATASOURCE_URL="jdbc:mysql://db:3306/teagarden?serverTimezone=GMT%2B8" \
  -e SPRING_DATASOURCE_USERNAME="root" \
  -e SPRING_DATASOURCE_PASSWORD="your_password" \
  -e IOT_BROKER="ssl://<productKey>.iot-as-mqtt.cn-shanghai.aliyuncs.com:443" \
  -e IOT_CLIENTID="<your_client_id>" \
  -e IOT_USERNAME="<device>&<productKey>" \
  -e IOT_PASSWORD="<signed_password>" \
  -e IOT_TOPICFILTER="/sys/<productKey>/<device>/thing/event/property/post" \
  -e AI_WENXIN_APIKEY="<your_api_key>" \
  -e AI_WENXIN_SECRETKEY="<your_secret_key>" \
  tea-garden-backend:latest
```

---

### 数据库初始化

- 初始化脚本：`sql/database.sql`
- 包含表：`teagarden`、`soilcondition`、`irrigationdata`、`IotData`、`teagardenincome`、`insect`、`ai_assistant`、`user` 等
- 结尾包含库字符集设置：`utf8mb4` 与 `utf8mb4_unicode_ci`

---

### 目录结构

```text
intelligent-tea-garden-backend/
├─ src/main/java/com/hhs/IntelligenceTeaGarden/
│  ├─ controller/           # REST 控制器（AI、物联网、灌溉、土壤、茶园、收益等）
│  ├─ service/              # 业务服务与实现
│  ├─ mapper/               # MyBatis Mapper 接口
│  ├─ model/                # 实体对象、VO、请求模型
│  ├─ IOT/                  # MQTT 客户端与配置
│  ├─ AI/                   # AI 管理与调用
│  ├─ config/               # Swagger、MyBatis-Plus、CORS 等配置
│  └─ common/exception/aop  # 通用响应、错误码、AOP 拦截等
├─ src/main/resources/
│  ├─ application.yml
│  ├─ application-prod.yml
│  └─ mapper/               # XML Mapper 映射
├─ sql/database.sql
├─ Dockerfile
├─ pom.xml
└─ mvnw / mvnw.cmd
```

---

### 常用命令

```bash
# 单元测试
./mvnw test

# 本地启动（热加载建议开启 devtools）
./mvnw spring-boot:run

# 打包
./mvnw clean package -DskipTests

# 生产启动（示例）
java -jar target/IntelligenceTeaGarden-backend-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
```

---

### 常见问题

- **端口冲突**：修改 `server.port` 或释放占用端口。
- **数据库连接失败**：校验 `spring.datasource.*`，确认库是否已初始化、网络是否可达、时区参数是否正确。
- **MQTT 无法连接**：检查 `iot.broker/clientId/username/password/topicFilter` 是否与物联网平台一致，时间戳签名是否过期。
- **接口文档无法访问**：确认已启动成功且访问路径为 `http://<host>:<port>/api/doc.html`。

---

### 贡献

欢迎提交 Issue 与 Pull Request。提交前请确保：
- 代码通过编译与基本测试
- 遵循现有代码风格与模块边界
- 不泄露任何密钥或私有信息

---

### 许可与声明

本仓库未附带开源许可证，默认保留所有权利。如需授权或合作，请联系作者。

— 作者：黄浩森


