# 智慧茶园平台 — 后端与数据库需求分析文档

> 版本：v1.0
> 日期：2026-03-23
> 范围：实时监控（/monitor）、数据分析（/data-analysis）两个模块
> 服务基地址：`http://47.113.217.195:8000`
> 统一响应格式：`{ "code": 0, "message": "...", "data": ... }`（code=0 为成功）

---

## 一、实时监控模块

### 1.1 功能概述

实时监控页面分为两个视角：

| 视角 | 说明 |
|------|------|
| 茶园全景视角（panorama） | 展示茶园内所有传感器/监测站的空间分布与实时状态 |
| 灌溉水肥视角（irrigation） | 展示灌溉管网设备（阀门、水泵、流量计、施肥器）的实时状态 |

页面支持：设备类型筛选、告警状态筛选、标签显隐、设备详情侧边面板、新告警 Toast 推送、数据导出（CSV）。

---

### 1.2 接口需求

#### 1.2.1 获取设备列表

```
GET /api/monitor/devices
```

**请求参数：**

| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| gardenId | string | 是 | 茶园编号，如 `12345` |
| view | string | 是 | 视角类型：`panorama` / `irrigation` |
| type | string | 否 | 设备类型筛选：`sensor` / `irrigation` / `station` |
| alarmStatus | string | 否 | 告警状态筛选：`alarm` / `offline` |

**响应 data 结构（数组）：**

```json
[
  {
    "id": "p1",
    "name": "田间气候站A",
    "icon": "气",
    "type": "station",
    "typeLabel": "气候站",
    "x": 310,
    "y": 220,
    "status": "online",
    "value": "26℃ / 68%",
    "updateTime": "2026-03-23 10:12",
    "stats": [
      { "label": "温度", "value": "26℃", "alarm": false },
      { "label": "湿度", "value": "68%", "alarm": false },
      { "label": "风速", "value": "2.1m/s", "alarm": false }
    ],
    "ops": ["查看历史", "设置告警", "重启设备"]
  }
]
```

**字段说明：**

| 字段 | 类型 | 说明 |
|------|------|------|
| id | string | 设备唯一标识 |
| name | string | 设备名称 |
| icon | string | 地图上显示的单字图标 |
| type | string | 设备类型：`sensor` / `irrigation` / `station` |
| typeLabel | string | 设备类型中文名 |
| x / y | number | 设备在地图画布上的坐标（像素，基于固定画布尺寸） |
| status | string | 设备状态：`online` / `offline` / `alarm` |
| value | string | 设备当前值的摘要文本（用于地图标签和 hover tooltip） |
| updateTime | string | 最后更新时间，格式 `YYYY-MM-DD HH:mm` |
| stats | array | 详情面板中展示的实时数据项，每项含 `label`、`value`、`alarm`（bool） |
| ops | array | 快捷操作按钮文本列表 |

---

#### 1.2.2 获取设备详情（单台）

```
GET /api/monitor/device/:id
```

**请求参数：**

| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| id | string | 是 | 设备 ID（路径参数） |

**响应 data：** 同上单个设备对象结构。

---

#### 1.2.3 获取状态统计

```
GET /api/monitor/stats
```

**请求参数：**

| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| gardenId | string | 是 | 茶园编号 |
| view | string | 是 | `panorama` / `irrigation` |

**响应 data：**

```json
{
  "online": 4,
  "offline": 1,
  "alarm": 1,
  "abnormal": 2
}
```

---

#### 1.2.4 告警推送（WebSocket 或轮询）

前端目前用定时器模拟新告警 Toast，后端需提供以下两种方案之一：

**方案 A（推荐）：WebSocket**

```
WS /ws/monitor/alarm?gardenId=12345
```

服务端主动推送消息格式：

```json
{
  "deviceId": "p3",
  "deviceName": "虫情测报站",
  "message": "虫害指数超标",
  "level": "warn",
  "time": "2026-03-23 10:15"
}
```

**方案 B：轮询接口**

```
GET /api/monitor/alarms/latest
```

| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| gardenId | string | 是 | 茶园编号 |
| since | string | 否 | 时间戳，只返回此时间之后的告警 |

---

#### 1.2.5 导出设备数据

```
GET /api/monitor/export
```

| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| gardenId | string | 是 | 茶园编号 |
| view | string | 是 | `panorama` / `irrigation` |
| type | string | 否 | 设备类型筛选 |
| alarmStatus | string | 否 | 告警状态筛选 |

**响应：** 返回 CSV 文件流（`Content-Type: text/csv`），含 BOM 头（`\uFEFF`）以支持 Excel 中文。

列顺序：设备名称、类型、状态、当前值、更新时间

---

### 1.3 设备快捷操作接口

设备详情面板中的快捷操作按钮需要对应的控制接口：

```
POST /api/monitor/device/:id/action
```

**请求体：**

```json
{
  "action": "restart"
}
```

**action 枚举值：**

| action | 说明 |
|--------|------|
| restart | 重启设备 |
| stop_irrigation | 停止灌溉 |
| start_irrigation | 手动灌溉 |
| stop_pump | 停止水泵 |
| stop_fertilize | 停止施肥 |
| set_alarm | 设置告警阈值（需额外参数） |

---

## 二、数据分析模块

### 2.1 功能概述

数据分析页面支持：

- 按茶园、时间范围（天/月/自定义）、指标类型（土壤/灌溉/产量）三维筛选
- 统计卡片：平均值、最大值、最小值、异常次数
- 趋势折线图：时序数据可视化，支持点击高亮
- 明细数据表格：分页、日期排序、正常/异常状态筛选
- 数据导出（CSV）

---

### 2.2 接口需求

所有数据分析接口共用以下基础参数：

| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| garden | string | 是 | 茶园编号，如 `12345` |
| timeMode | string | 是 | `day`（近7天）/ `month`（近30天）/ `custom` |
| metric | string | 是 | 指标类型：`soil` / `irrigation` / `yield` |
| startDate | string | 否 | 自定义开始日期，格式 `YYYY-MM-DD`，timeMode=custom 时必填 |
| endDate | string | 否 | 自定义结束日期，格式 `YYYY-MM-DD`，timeMode=custom 时必填 |

---

#### 2.2.1 获取统计指标

```
GET /analysis/stats
```

**响应 data：**

```json
{
  "avg": "58.3",
  "max": 76.1,
  "min": 41.2,
  "abnormal": 2
}
```

| 字段 | 类型 | 说明 |
|------|------|------|
| avg | string/number | 时段内平均值（保留1位小数） |
| max | number | 时段内最大值 |
| min | number | 时段内最小值 |
| abnormal | number | 时段内异常记录条数 |

---

#### 2.2.2 获取趋势图数据

```
GET /analysis/trend
```

**响应 data：**

```json
{
  "xData": ["3/17", "3/18", "3/19", "3/20", "3/21", "3/22", "3/23"],
  "yData": [52.1, 58.4, 61.0, 47.3, 70.2, 55.8, 63.1]
}
```

| 字段 | 类型 | 说明 |
|------|------|------|
| xData | string[] | X 轴标签，天模式格式 `M/D`，月模式格式 `M/D` 或 `YYYY-MM-DD` |
| yData | number[] | 对应时间点的指标数值，与 xData 等长 |

---

#### 2.2.3 获取明细数据

```
GET /analysis/detail
```

**响应 data（数组）：**

```json
[
  {
    "date": "2026-03-23",
    "value": 63.1,
    "status": "normal"
  },
  {
    "date": "2026-03-21",
    "value": 70.2,
    "status": "abnormal"
  }
]
```

| 字段 | 类型 | 说明 |
|------|------|------|
| date | string | 日期，格式 `YYYY-MM-DD` |
| value | number | 该日指标数值 |
| status | string | `normal`（正常）/ `abnormal`（异常） |

> 前端表格支持按 date 排序（升/降序），后端可直接返回降序排列，前端自行排序。

---

#### 2.2.4 导出数据

```
GET /analysis/export
```

**响应：** 返回 CSV 文件流（`Content-Type: text/csv`，含 BOM 头）。

列顺序：日期、指标值、状态

---

## 三、数据库设计

### 3.1 茶园基础表（已有，确认字段）

```sql
-- 茶园表（已有）
CREATE TABLE teagarden (
  tno        VARCHAR(20) PRIMARY KEY,  -- 茶园编号
  tname      VARCHAR(100),             -- 茶园名称
  area_size  DECIMAL(10,2),            -- 面积（亩）
  status     VARCHAR(20),              -- 状态
  ...
);
```

---

### 3.2 设备表（新增）

```sql
CREATE TABLE device (
  id           VARCHAR(50) PRIMARY KEY,   -- 设备唯一ID，如 p1、i1
  garden_id    VARCHAR(20) NOT NULL,       -- 所属茶园编号，关联 teagarden.tno
  name         VARCHAR(100) NOT NULL,      -- 设备名称
  icon         VARCHAR(10),               -- 地图显示图标（单字）
  type         VARCHAR(30) NOT NULL,       -- 设备类型：sensor / irrigation / station
  type_label   VARCHAR(50),               -- 类型中文名
  view_type    VARCHAR(20) NOT NULL,       -- 所属视角：panorama / irrigation
  pos_x        INT,                        -- 地图 X 坐标
  pos_y        INT,                        -- 地图 Y 坐标
  status       VARCHAR(20) DEFAULT 'online', -- online / offline / alarm
  current_value VARCHAR(100),             -- 当前值摘要文本
  update_time  DATETIME,                  -- 最后更新时间
  created_at   DATETIME DEFAULT NOW()
);
```

---

### 3.3 设备实时数据表（新增）

```sql
CREATE TABLE device_stats (
  id          BIGINT AUTO_INCREMENT PRIMARY KEY,
  device_id   VARCHAR(50) NOT NULL,   -- 关联 device.id
  label       VARCHAR(50),            -- 数据项名称，如"温度"
  value       VARCHAR(50),            -- 数据值，如"26℃"
  is_alarm    TINYINT(1) DEFAULT 0,   -- 是否告警：0=否，1=是
  recorded_at DATETIME DEFAULT NOW(),
  INDEX idx_device (device_id),
  INDEX idx_time (recorded_at)
);
```

---

### 3.4 告警记录表（新增）

```sql
CREATE TABLE alarm_record (
  id          BIGINT AUTO_INCREMENT PRIMARY KEY,
  garden_id   VARCHAR(20) NOT NULL,
  device_id   VARCHAR(50) NOT NULL,
  device_name VARCHAR(100),
  message     VARCHAR(255),           -- 告警描述
  level       VARCHAR(20) DEFAULT 'warn', -- warn / critical
  is_handled  TINYINT(1) DEFAULT 0,   -- 是否已处理
  alarm_time  DATETIME DEFAULT NOW(),
  INDEX idx_garden (garden_id),
  INDEX idx_time (alarm_time)
);
```

---

### 3.5 土壤监测历史表（新增，用于数据分析-土壤指标）

```sql
CREATE TABLE soil_history (
  id           BIGINT AUTO_INCREMENT PRIMARY KEY,
  garden_id    VARCHAR(20) NOT NULL,
  moisture     DECIMAL(5,2),   -- 土壤湿度（%）
  temperature  DECIMAL(5,2),   -- 土壤温度（℃）
  nutrient     DECIMAL(5,2),   -- 土壤养分（%）
  is_abnormal  TINYINT(1) DEFAULT 0,
  recorded_at  DATE NOT NULL,  -- 按天聚合，一天一条
  INDEX idx_garden_date (garden_id, recorded_at)
);
```

---

### 3.6 灌溉历史表（新增，用于数据分析-灌溉指标）

```sql
CREATE TABLE irrigation_history (
  id           BIGINT AUTO_INCREMENT PRIMARY KEY,
  garden_id    VARCHAR(20) NOT NULL,
  flow_rate    DECIMAL(8,2),   -- 灌溉流量（m³/h）
  pipe_pressure DECIMAL(5,2), -- 管道压力（bar）
  area         DECIMAL(8,2),  -- 灌溉面积（亩）
  is_abnormal  TINYINT(1) DEFAULT 0,
  recorded_at  DATE NOT NULL,
  INDEX idx_garden_date (garden_id, recorded_at)
);
```

---

### 3.7 产量历史表（新增，用于数据分析-产量指标）

```sql
CREATE TABLE yield_history (
  id           BIGINT AUTO_INCREMENT PRIMARY KEY,
  garden_id    VARCHAR(20) NOT NULL,
  output       DECIMAL(10,2),  -- 产量（kg）
  is_abnormal  TINYINT(1) DEFAULT 0,
  recorded_at  DATE NOT NULL,
  INDEX idx_garden_date (garden_id, recorded_at)
);
```

---

## 四、接口汇总

### 实时监控

| 方法 | 路径 | 说明 |
|------|------|------|
| GET | /api/monitor/devices | 获取设备列表（含筛选） |
| GET | /api/monitor/device/:id | 获取单台设备详情 |
| GET | /api/monitor/stats | 获取在线/离线/告警统计 |
| GET | /api/monitor/alarms/latest | 获取最新告警（轮询方案） |
| WS  | /ws/monitor/alarm | 告警实时推送（WebSocket 方案） |
| GET | /api/monitor/export | 导出设备数据 CSV |
| POST | /api/monitor/device/:id/action | 设备快捷操作 |

### 数据分析

| 方法 | 路径 | 说明 |
|------|------|------|
| GET | /analysis/stats | 获取统计指标（均值/最大/最小/异常次数） |
| GET | /analysis/trend | 获取趋势图时序数据 |
| GET | /analysis/detail | 获取明细数据列表 |
| GET | /analysis/export | 导出明细数据 CSV |

---

## 五、补充说明

### 5.1 指标类型与数据表映射

| metric 值 | 对应数据表 | 主要字段 |
|-----------|-----------|---------|
| `soil` | soil_history | moisture（土壤湿度 %） |
| `irrigation` | irrigation_history | flow_rate（灌溉流量 m³/h） |
| `yield` | yield_history | output（产量 kg） |

### 5.2 timeMode 与查询范围映射

| timeMode | 查询范围 |
|----------|---------|
| `day` | 最近 7 天（含今天） |
| `month` | 最近 30 天（含今天） |
| `custom` | startDate ～ endDate（含两端） |

### 5.3 异常判定建议阈值（可配置）

| 指标 | 异常条件（建议） |
|------|----------------|
| 土壤湿度 | > 80% 或 < 20% |
| 灌溉流量 | > 20 m³/h 或 < 0.5 m³/h |
| 产量 | 偏离历史均值 ±30% |

### 5.4 坐标系说明

设备地图坐标（pos_x / pos_y）基于前端 SVG 画布固定尺寸（约 1000×600 像素），后端存储原始像素坐标，前端直接使用，无需换算。

### 5.5 现有接口（已实现，无需重复开发）

以下接口已在 `src/api/data.js` 中调用，后端已有实现：

| 路径 | 说明 |
|------|------|
| GET /api/soil/information | 土壤水分和养分 |
| GET /api/iot/SoilMoisture | 土壤湿度 |
| GET /api/iot/SoilTemperature | 土壤温度 |
| GET /api/income/list | 收益占比 |
| GET /api/insect/information | 害虫信息 |
| GET /api/insect/sum | 害虫总数 |
| GET /api/irrigation/data | 灌溉数据 |
| GET /api/plantarea/information | 种植区信息 |
| GET /api/teagarden/devicecount | 茶园设备数量 |
| GET /api/teagarden/output | 茶园产量 |
| GET /api/teagarden/sum | 茶园总数 |
| GET /api/teagarden/waterlevel | 茶园水位 |
