-- 实时监控与数据分析模块表
USE tea_garden;

CREATE TABLE device (
  id           VARCHAR(50) PRIMARY KEY,
  garden_id    VARCHAR(20) NOT NULL,
  name         VARCHAR(100) NOT NULL,
  icon         VARCHAR(10),
  type         VARCHAR(30) NOT NULL,
  type_label   VARCHAR(50),
  view_type    VARCHAR(20) NOT NULL,
  pos_x        INT,
  pos_y        INT,
  status       VARCHAR(20) DEFAULT 'online',
  current_value VARCHAR(100),
  update_time  DATETIME,
  created_at   DATETIME DEFAULT NOW()
);

CREATE TABLE device_stats (
  id          BIGINT AUTO_INCREMENT PRIMARY KEY,
  device_id   VARCHAR(50) NOT NULL,
  label       VARCHAR(50),
  value       VARCHAR(50),
  is_alarm    TINYINT(1) DEFAULT 0,
  recorded_at DATETIME DEFAULT NOW(),
  INDEX idx_device (device_id),
  INDEX idx_time (recorded_at)
);

CREATE TABLE alarm_record (
  id          BIGINT AUTO_INCREMENT PRIMARY KEY,
  garden_id   VARCHAR(20) NOT NULL,
  device_id   VARCHAR(50) NOT NULL,
  device_name VARCHAR(100),
  message     VARCHAR(255),
  level       VARCHAR(20) DEFAULT 'warn',
  is_handled  TINYINT(1) DEFAULT 0,
  alarm_time  DATETIME DEFAULT NOW(),
  INDEX idx_garden (garden_id),
  INDEX idx_time (alarm_time)
);

CREATE TABLE soil_history (
  id           BIGINT AUTO_INCREMENT PRIMARY KEY,
  garden_id    VARCHAR(20) NOT NULL,
  moisture     DECIMAL(5,2),
  temperature  DECIMAL(5,2),
  nutrient     DECIMAL(5,2),
  is_abnormal  TINYINT(1) DEFAULT 0,
  recorded_at  DATE NOT NULL,
  INDEX idx_garden_date (garden_id, recorded_at)
);

CREATE TABLE irrigation_history (
  id           BIGINT AUTO_INCREMENT PRIMARY KEY,
  garden_id    VARCHAR(20) NOT NULL,
  flow_rate    DECIMAL(8,2),
  pipe_pressure DECIMAL(5,2),
  area         DECIMAL(8,2),
  is_abnormal  TINYINT(1) DEFAULT 0,
  recorded_at  DATE NOT NULL,
  INDEX idx_garden_date (garden_id, recorded_at)
);

CREATE TABLE yield_history (
  id           BIGINT AUTO_INCREMENT PRIMARY KEY,
  garden_id    VARCHAR(20) NOT NULL,
  output       DECIMAL(10,2),
  is_abnormal  TINYINT(1) DEFAULT 0,
  recorded_at  DATE NOT NULL,
  INDEX idx_garden_date (garden_id, recorded_at)
);
