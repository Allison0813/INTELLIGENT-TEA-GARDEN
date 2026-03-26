/*
 Navicat Premium Data Transfer

 Source Server         : localhost_3306
 Source Server Type    : MySQL
 Source Server Version : 80028
 Source Host           : localhost:3306
 Source Schema         : tea_garden

 Target Server Type    : MySQL
 Target Server Version : 80028
 File Encoding         : 65001

 Date: 26/03/2026 15:24:49
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for ai_assistant
-- ----------------------------
DROP TABLE IF EXISTS `ai_assistant`;
CREATE TABLE `ai_assistant`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'id',
  `questionName` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '问题名称',
  `questionGoal` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '问题概述',
  `questionResult` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '问答结果',
  `questionType` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '问题类型',
  `questionStatus` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT 'wait' COMMENT 'wait-等待,running-生成中,succeed-成功生成,failed-生成失败',
  `execMessage` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '执行信息',
  `userId` bigint NULL DEFAULT NULL COMMENT '创建用户 id',
  `createTime` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updateTime` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `isDelete` tinyint NOT NULL DEFAULT 0 COMMENT '是否删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = 'AI 问答助手信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ai_assistant
-- ----------------------------

-- ----------------------------
-- Table structure for alarm_record
-- ----------------------------
DROP TABLE IF EXISTS `alarm_record`;
CREATE TABLE `alarm_record`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `garden_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `device_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `device_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL,
  `message` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL,
  `level` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT 'warn',
  `is_handled` tinyint(1) NULL DEFAULT 0,
  `alarm_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_garden`(`garden_id` ASC) USING BTREE,
  INDEX `idx_time`(`alarm_time` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of alarm_record
-- ----------------------------
INSERT INTO `alarm_record` VALUES (1, 'G001', 'DEV001', '土壤湿度传感器A', '土壤湿度低于阈值60%，当前60.1%', 'warn', 1, '2026-03-25 02:59:52');
INSERT INTO `alarm_record` VALUES (2, 'G001', 'DEV002', '土壤温度传感器B', '土壤温度超过阈值28℃，当前28.5℃', 'alert', 0, '2026-03-25 02:59:52');
INSERT INTO `alarm_record` VALUES (3, 'G001', 'DEV004', '灌溉阀门-1号区', '灌溉阀门异常关闭', 'warn', 0, '2026-03-25 12:59:52');
INSERT INTO `alarm_record` VALUES (4, 'G003', 'DEV006', '水泵-3号区', '水泵故障停机，请检查电路', 'critical', 0, '2026-03-25 13:59:52');
INSERT INTO `alarm_record` VALUES (5, 'G002', 'DEV003', '土壤养分传感器C', '传感器数据传输超时', 'warn', 1, '2026-03-24 14:59:52');
INSERT INTO `alarm_record` VALUES (6, 'G001', 'DEV007', '空气湿度传感器A', '空气湿度偏低，当前45%，低于阈值50%', 'warn', 0, '2026-03-25 20:12:16');
INSERT INTO `alarm_record` VALUES (7, 'G001', 'DEV010', '施肥控制器-1号区', '施肥泵电流异常，建议检修', 'error', 0, '2026-03-25 18:12:16');
INSERT INTO `alarm_record` VALUES (8, 'G002', 'DEV013', '温湿度一体机-2号', '环境温度过高，当前38.2°C', 'warn', 1, '2026-03-25 16:12:16');
INSERT INTO `alarm_record` VALUES (9, 'G002', 'DEV011', '灌溉阀门-2号区', '灌溉完成，本次用水量320L', 'info', 0, '2026-03-25 21:12:16');
INSERT INTO `alarm_record` VALUES (10, 'G003', 'DEV015', '土壤pH传感器', '土壤pH值低于阈值，当前5.2', 'error', 0, '2026-03-25 19:12:16');
INSERT INTO `alarm_record` VALUES (11, 'G003', 'DEV006', '水泵-3号区', '水泵运行异常，已自动停机', 'error', 0, '2026-03-25 17:12:16');
INSERT INTO `alarm_record` VALUES (12, 'G004', 'DEV017', '土壤湿度传感器E', '土壤湿度过低，当前35%', 'warn', 0, '2026-03-25 21:42:16');
INSERT INTO `alarm_record` VALUES (13, 'G004', 'DEV019', '虫情测报灯', '虫害数量激增，每小时捕获35只', 'error', 0, '2026-03-25 21:12:16');
INSERT INTO `alarm_record` VALUES (14, 'G005', 'DEV021', '滴灌控制器-5号', '滴灌管路堵塞，流量异常', 'error', 0, '2026-03-25 20:12:16');
INSERT INTO `alarm_record` VALUES (15, 'G005', 'DEV020', '土壤温度传感器F', '土壤温度偏高，当前32°C', 'warn', 0, '2026-03-25 21:27:16');
INSERT INTO `alarm_record` VALUES (16, 'G001', 'DEV002', '土壤温度传感器B', '传感器电池电量低于20%', 'warn', 0, '2026-03-25 14:12:16');
INSERT INTO `alarm_record` VALUES (17, 'G002', 'DEV005', '碧螺春湿度传感器', '数据采集间隔异常，已恢复', 'info', 1, '2026-03-25 10:12:16');

-- ----------------------------
-- Table structure for device
-- ----------------------------
DROP TABLE IF EXISTS `device`;
CREATE TABLE `device`  (
  `id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `garden_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `icon` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL,
  `type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `type_label` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL,
  `view_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `pos_x` int NULL DEFAULT NULL,
  `pos_y` int NULL DEFAULT NULL,
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT 'online',
  `current_value` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL,
  `update_time` datetime NULL DEFAULT NULL,
  `created_at` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of device
-- ----------------------------
INSERT INTO `device` VALUES ('DEV001', 'G001', '土壤湿度传感器A', '?', 'soil_humidity', '土壤湿度', 'sensor', 250, 300, 'online', '65.2%', '2026-03-25 14:59:24', '2026-03-25 14:59:24');
INSERT INTO `device` VALUES ('DEV002', 'G001', '土壤温度传感器B', '?', 'soil_temperature', '土壤温度', 'sensor', 400, 280, 'online', '22.5', '2026-03-25 14:59:24', '2026-03-25 14:59:24');
INSERT INTO `device` VALUES ('DEV003', 'G001', '灌溉阀门-1号区', '?', 'irrigation_valve', '灌溉阀门', 'actuator', 350, 400, 'online', 'closed', '2026-03-25 14:59:24', '2026-03-25 14:59:24');
INSERT INTO `device` VALUES ('DEV004', 'G002', '土壤养分传感器C', '?', 'soil_nutrient', '土壤养分', 'sensor', 600, 260, 'offline', '45.8mg/kg', '2026-03-25 12:59:24', '2026-03-25 14:59:24');
INSERT INTO `device` VALUES ('DEV005', 'G002', '环境温湿度传感器', '?', 'env_temp_hum', '环境监测', 'sensor', 750, 300, 'online', '25.3, 60.1%', '2026-03-25 14:59:24', '2026-03-25 14:59:24');
INSERT INTO `device` VALUES ('DEV006', 'G003', '水泵-3号区', '⚙', 'irrigation_pump', '灌溉水泵', 'actuator', 500, 450, 'fault', 'stop', '2026-03-25 13:59:24', '2026-03-25 14:59:24');
INSERT INTO `device` VALUES ('DEV007', 'G001', '环境温湿度传感器A', '?', 'env_temp_hum', '环境监测', 'sensor', 180, 200, 'online', '24.8℃ 62%', '2026-03-25 21:03:33', '2026-03-25 21:03:33');
INSERT INTO `device` VALUES ('DEV008', 'G001', '土壤养分传感器A', '?', 'soil_nutrient', '土壤养分', 'sensor', 500, 350, 'online', '52.3mg/kg', '2026-03-25 21:03:33', '2026-03-25 21:03:33');
INSERT INTO `device` VALUES ('DEV009', 'G001', '水泵-1号区', '⚙', 'irrigation_pump', '灌溉水泵', 'actuator', 200, 300, 'online', '运行中', '2026-03-25 21:03:33', '2026-03-25 21:03:33');
INSERT INTO `device` VALUES ('DEV010', 'G001', '施肥控制器-1号区', '?', 'fertilizer', '施肥设备', 'actuator', 600, 400, 'online', '自动模式', '2026-03-25 21:03:33', '2026-03-25 21:03:33');
INSERT INTO `device` VALUES ('DEV011', 'G002', '灌溉阀门-2号区', '?', 'irrigation_valve', '灌溉阀门', 'actuator', 700, 280, 'online', 'open', '2026-03-25 21:03:33', '2026-03-25 21:03:33');
INSERT INTO `device` VALUES ('DEV012', 'G003', '土壤湿度传感器D', '?', 'soil_humidity', '土壤湿度', 'sensor', 480, 460, 'online', '58.7%', '2026-03-25 21:03:33', '2026-03-25 21:03:33');

-- ----------------------------
-- Table structure for device_stats
-- ----------------------------
DROP TABLE IF EXISTS `device_stats`;
CREATE TABLE `device_stats`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `device_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `label` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL,
  `value` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL,
  `is_alarm` tinyint(1) NULL DEFAULT 0,
  `recorded_at` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_device`(`device_id` ASC) USING BTREE,
  INDEX `idx_time`(`recorded_at` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 19 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of device_stats
-- ----------------------------
INSERT INTO `device_stats` VALUES (1, 'DEV001', '湿度', '65.2%', 0, '2026-03-25 14:59:45');
INSERT INTO `device_stats` VALUES (2, 'DEV001', '湿度', '64.8%', 0, '2026-03-25 10:59:45');
INSERT INTO `device_stats` VALUES (3, 'DEV001', '湿度', '63.5%', 0, '2026-03-25 06:59:45');
INSERT INTO `device_stats` VALUES (4, 'DEV001', '湿度', '60.1%', 1, '2026-03-25 02:59:45');
INSERT INTO `device_stats` VALUES (5, 'DEV001', '湿度', '62.3%', 0, '2026-03-24 22:59:45');
INSERT INTO `device_stats` VALUES (6, 'DEV001', '湿度', '64.0%', 0, '2026-03-24 18:59:45');
INSERT INTO `device_stats` VALUES (7, 'DEV002', '温度', '22.5', 0, '2026-03-25 14:59:45');
INSERT INTO `device_stats` VALUES (8, 'DEV002', '温度', '22.3', 0, '2026-03-25 10:59:45');
INSERT INTO `device_stats` VALUES (9, 'DEV002', '温度', '22.1', 0, '2026-03-25 06:59:45');
INSERT INTO `device_stats` VALUES (10, 'DEV002', '温度', '28.5', 1, '2026-03-25 02:59:45');
INSERT INTO `device_stats` VALUES (11, 'DEV002', '温度', '25.2', 0, '2026-03-24 22:59:45');
INSERT INTO `device_stats` VALUES (12, 'DEV002', '温度', '23.0', 0, '2026-03-24 18:59:45');
INSERT INTO `device_stats` VALUES (13, 'DEV003', '阀门状态', 'closed', 0, '2026-03-25 14:59:45');
INSERT INTO `device_stats` VALUES (14, 'DEV003', '阀门状态', 'open', 0, '2026-03-25 10:59:45');
INSERT INTO `device_stats` VALUES (15, 'DEV003', '阀门状态', 'open', 0, '2026-03-25 06:59:45');
INSERT INTO `device_stats` VALUES (16, 'DEV003', '阀门状态', 'closed', 0, '2026-03-25 02:59:45');
INSERT INTO `device_stats` VALUES (17, 'DEV006', '泵状态', 'stop', 1, '2026-03-25 14:59:45');
INSERT INTO `device_stats` VALUES (18, 'DEV006', '泵状态', 'error', 1, '2026-03-25 10:59:45');
INSERT INTO `device_stats` VALUES (19, 'DEV007', '温度', '24.8℃', 0, '2026-03-25 21:03:35');
INSERT INTO `device_stats` VALUES (20, 'DEV007', '湿度', '62%', 0, '2026-03-25 21:03:35');
INSERT INTO `device_stats` VALUES (21, 'DEV008', '养分', '52.3mg/kg', 0, '2026-03-25 21:03:35');
INSERT INTO `device_stats` VALUES (22, 'DEV008', '养分', '50.1mg/kg', 0, '2026-03-25 21:03:35');
INSERT INTO `device_stats` VALUES (23, 'DEV009', '转速', '1200rpm', 0, '2026-03-25 21:03:35');
INSERT INTO `device_stats` VALUES (24, 'DEV009', '流量', '12L/min', 0, '2026-03-25 21:03:35');
INSERT INTO `device_stats` VALUES (25, 'DEV010', '模式', '自动', 0, '2026-03-25 21:03:35');
INSERT INTO `device_stats` VALUES (26, 'DEV011', '阀门状态', 'open', 0, '2026-03-25 21:03:35');
INSERT INTO `device_stats` VALUES (27, 'DEV012', '湿度', '58.7%', 0, '2026-03-25 21:03:35');
INSERT INTO `device_stats` VALUES (28, 'DEV012', '湿度', '57.2%', 0, '2026-03-25 21:03:35');
INSERT INTO `device_stats` VALUES (29, 'DEV013', '温度', '26.3°C', 0, '2026-03-25 22:12:16');
INSERT INTO `device_stats` VALUES (30, 'DEV013', '湿度', '72%', 0, '2026-03-25 22:12:16');
INSERT INTO `device_stats` VALUES (31, 'DEV013', '温度', '27.1°C', 0, '2026-03-25 21:12:16');
INSERT INTO `device_stats` VALUES (32, 'DEV013', '湿度', '68%', 0, '2026-03-25 21:12:16');
INSERT INTO `device_stats` VALUES (33, 'DEV014', '光照', '35000lux', 0, '2026-03-25 22:12:16');
INSERT INTO `device_stats` VALUES (34, 'DEV014', '光照', '42000lux', 0, '2026-03-25 21:12:16');
INSERT INTO `device_stats` VALUES (35, 'DEV014', '光照', '28000lux', 0, '2026-03-25 20:12:16');
INSERT INTO `device_stats` VALUES (36, 'DEV015', 'pH值', '5.8', 0, '2026-03-25 22:12:16');
INSERT INTO `device_stats` VALUES (37, 'DEV015', 'pH值', '5.6', 1, '2026-03-25 20:12:16');
INSERT INTO `device_stats` VALUES (38, 'DEV015', 'pH值', '6.0', 0, '2026-03-25 18:12:16');
INSERT INTO `device_stats` VALUES (39, 'DEV016', '温度', '28°C', 0, '2026-03-25 22:12:16');
INSERT INTO `device_stats` VALUES (40, 'DEV016', '风速', '3.2m/s', 0, '2026-03-25 22:12:16');
INSERT INTO `device_stats` VALUES (41, 'DEV016', '降雨量', '0mm', 0, '2026-03-25 22:12:16');
INSERT INTO `device_stats` VALUES (42, 'DEV017', '湿度', '58.5%', 0, '2026-03-25 22:12:16');
INSERT INTO `device_stats` VALUES (43, 'DEV017', '湿度', '55.2%', 1, '2026-03-25 19:12:16');
INSERT INTO `device_stats` VALUES (44, 'DEV018', '喷灌状态', 'running', 0, '2026-03-25 22:12:16');
INSERT INTO `device_stats` VALUES (45, 'DEV018', '流量', '18L/min', 0, '2026-03-25 22:12:16');
INSERT INTO `device_stats` VALUES (46, 'DEV019', '捕获数', '12只/小时', 0, '2026-03-25 22:12:16');
INSERT INTO `device_stats` VALUES (47, 'DEV019', '捕获数', '8只/小时', 0, '2026-03-25 20:12:16');
INSERT INTO `device_stats` VALUES (48, 'DEV020', '温度', '21.5°C', 0, '2026-03-25 22:12:16');
INSERT INTO `device_stats` VALUES (49, 'DEV020', '温度', '20.8°C', 0, '2026-03-25 21:12:16');
INSERT INTO `device_stats` VALUES (50, 'DEV021', '滴灌状态', 'stopped', 1, '2026-03-25 22:12:16');
INSERT INTO `device_stats` VALUES (51, 'DEV022', '录制状态', '正常录制', 0, '2026-03-25 22:12:16');

-- ----------------------------
-- Table structure for insect
-- ----------------------------
DROP TABLE IF EXISTS `insect`;
CREATE TABLE `insect`  (
  `insect_no` bigint NOT NULL AUTO_INCREMENT,
  `insect_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `quantity` bigint NOT NULL,
  `isDelete` tinyint NOT NULL DEFAULT 0,
  PRIMARY KEY (`insect_no`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '害虫表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of insect
-- ----------------------------
INSERT INTO `insect` VALUES (1, '茶小绿叶蝉', 1200, 0);
INSERT INTO `insect` VALUES (2, '茶尺蠖', 450, 0);
INSERT INTO `insect` VALUES (3, '茶毛虫', 320, 0);
INSERT INTO `insect` VALUES (4, '茶蚜虫', 780, 0);
INSERT INTO `insect` VALUES (5, '茶白星病菌', 150, 0);
INSERT INTO `insect` VALUES (6, '茶蓑蛾', 210, 0);
INSERT INTO `insect` VALUES (7, '茶蚕', 95, 0);
INSERT INTO `insect` VALUES (8, '茶细蛾', 380, 0);
INSERT INTO `insect` VALUES (9, '茶叶螨', 620, 0);
INSERT INTO `insect` VALUES (10, '茶枝镰蛾', 170, 0);
INSERT INTO `insect` VALUES (11, '黑刺粉虱', 530, 0);
INSERT INTO `insect` VALUES (12, '茶丽纹象甲', 145, 0);
INSERT INTO `insect` VALUES (13, '茶梢蛾', 260, 0);

-- ----------------------------
-- Table structure for iotdata
-- ----------------------------
DROP TABLE IF EXISTS `iotdata`;
CREATE TABLE `iotdata`  (
  `tea_garden_no` bigint NOT NULL,
  `moisture` float NOT NULL,
  `temperature` float NOT NULL,
  `isDelete` tinyint NOT NULL DEFAULT 0,
  PRIMARY KEY (`tea_garden_no`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '土壤温湿度表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of iotdata
-- ----------------------------

-- ----------------------------
-- Table structure for irrigation_history
-- ----------------------------
DROP TABLE IF EXISTS `irrigation_history`;
CREATE TABLE `irrigation_history`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `garden_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `flow_rate` decimal(8, 2) NULL DEFAULT NULL,
  `pipe_pressure` decimal(5, 2) NULL DEFAULT NULL,
  `area` decimal(8, 2) NULL DEFAULT NULL,
  `is_abnormal` tinyint(1) NULL DEFAULT 0,
  `recorded_at` date NOT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_garden_date`(`garden_id` ASC, `recorded_at` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of irrigation_history
-- ----------------------------
INSERT INTO `irrigation_history` VALUES (1, '12345', 12.50, 1.80, 500.00, 0, '2026-03-25');
INSERT INTO `irrigation_history` VALUES (2, '12345', 11.80, 1.75, 500.00, 0, '2026-03-24');
INSERT INTO `irrigation_history` VALUES (3, '12345', 8.20, 1.20, 500.00, 1, '2026-03-23');
INSERT INTO `irrigation_history` VALUES (4, '12346', 15.30, 2.00, 800.00, 0, '2026-03-25');
INSERT INTO `irrigation_history` VALUES (5, '12346', 14.80, 1.95, 800.00, 0, '2026-03-24');
INSERT INTO `irrigation_history` VALUES (6, '12347', 0.00, 0.00, 600.00, 1, '2026-03-25');
INSERT INTO `irrigation_history` VALUES (7, '12347', 13.20, 1.85, 600.00, 0, '2026-03-24');
INSERT INTO `irrigation_history` VALUES (8, '12345', 11.50, 2.80, 100.00, 0, '2026-03-18');
INSERT INTO `irrigation_history` VALUES (9, '12345', 12.30, 3.10, 120.00, 0, '2026-03-19');
INSERT INTO `irrigation_history` VALUES (10, '12345', 13.00, 3.20, 115.00, 0, '2026-03-20');
INSERT INTO `irrigation_history` VALUES (11, '12345', 10.80, 2.50, 95.00, 0, '2026-03-21');
INSERT INTO `irrigation_history` VALUES (12, '12345', 14.20, 3.50, 130.00, 0, '2026-03-22');
INSERT INTO `irrigation_history` VALUES (13, '12345', 12.00, 3.00, 110.00, 0, '2026-03-23');
INSERT INTO `irrigation_history` VALUES (14, '12345', 11.80, 2.90, 105.00, 0, '2026-03-24');
INSERT INTO `irrigation_history` VALUES (15, '12346', 8.50, 2.20, 75.00, 0, '2026-03-18');
INSERT INTO `irrigation_history` VALUES (16, '12346', 9.00, 2.40, 80.00, 0, '2026-03-19');
INSERT INTO `irrigation_history` VALUES (17, '12346', 8.20, 2.10, 70.00, 0, '2026-03-20');
INSERT INTO `irrigation_history` VALUES (18, '12346', 7.80, 2.00, 65.00, 0, '2026-03-21');
INSERT INTO `irrigation_history` VALUES (19, '12346', 9.50, 2.50, 85.00, 0, '2026-03-22');
INSERT INTO `irrigation_history` VALUES (20, '12346', 8.80, 2.30, 78.00, 0, '2026-03-23');
INSERT INTO `irrigation_history` VALUES (21, '12346', 9.20, 2.40, 82.00, 0, '2026-03-24');
INSERT INTO `irrigation_history` VALUES (22, '12345', 10.50, 2.60, 120.00, 0, '2026-03-17');
INSERT INTO `irrigation_history` VALUES (23, '12345', 11.80, 2.90, 120.00, 0, '2026-03-16');
INSERT INTO `irrigation_history` VALUES (24, '12345', 9.20, 2.30, 120.00, 0, '2026-03-15');
INSERT INTO `irrigation_history` VALUES (25, '12345', 13.50, 3.60, 120.00, 1, '2026-03-14');
INSERT INTO `irrigation_history` VALUES (26, '12347', 9.80, 2.50, 180.00, 0, '2026-03-24');
INSERT INTO `irrigation_history` VALUES (27, '12347', 10.20, 2.60, 180.00, 0, '2026-03-23');
INSERT INTO `irrigation_history` VALUES (28, '12347', 11.50, 3.00, 180.00, 0, '2026-03-22');
INSERT INTO `irrigation_history` VALUES (29, '12347', 8.50, 2.10, 180.00, 0, '2026-03-21');
INSERT INTO `irrigation_history` VALUES (30, '12347', 12.80, 3.30, 180.00, 0, '2026-03-20');
INSERT INTO `irrigation_history` VALUES (31, '12347', 7.20, 1.80, 180.00, 1, '2026-03-19');
INSERT INTO `irrigation_history` VALUES (32, '12347', 10.00, 2.50, 180.00, 0, '2026-03-18');
INSERT INTO `irrigation_history` VALUES (33, '12348', 14.00, 3.50, 160.00, 0, '2026-03-24');
INSERT INTO `irrigation_history` VALUES (34, '12348', 13.20, 3.30, 160.00, 0, '2026-03-23');
INSERT INTO `irrigation_history` VALUES (35, '12348', 15.50, 4.00, 160.00, 0, '2026-03-22');
INSERT INTO `irrigation_history` VALUES (36, '12348', 12.00, 2.80, 160.00, 0, '2026-03-21');
INSERT INTO `irrigation_history` VALUES (37, '12348', 16.20, 4.20, 160.00, 1, '2026-03-20');
INSERT INTO `irrigation_history` VALUES (38, '12348', 14.80, 3.70, 160.00, 0, '2026-03-19');
INSERT INTO `irrigation_history` VALUES (39, '12348', 13.50, 3.40, 160.00, 0, '2026-03-18');
INSERT INTO `irrigation_history` VALUES (40, '12349', 7.50, 2.00, 90.00, 0, '2026-03-24');
INSERT INTO `irrigation_history` VALUES (41, '12349', 8.20, 2.20, 90.00, 0, '2026-03-23');
INSERT INTO `irrigation_history` VALUES (42, '12349', 6.80, 1.70, 90.00, 1, '2026-03-22');
INSERT INTO `irrigation_history` VALUES (43, '12349', 9.00, 2.40, 90.00, 0, '2026-03-21');
INSERT INTO `irrigation_history` VALUES (44, '12349', 7.80, 2.10, 90.00, 0, '2026-03-20');
INSERT INTO `irrigation_history` VALUES (45, '12349', 8.50, 2.30, 90.00, 0, '2026-03-19');
INSERT INTO `irrigation_history` VALUES (46, '12349', 7.00, 1.90, 90.00, 0, '2026-03-18');
INSERT INTO `irrigation_history` VALUES (47, '12349', 7.39, 4.39, 155.00, 0, '2026-03-26');
INSERT INTO `irrigation_history` VALUES (48, '12348', 7.24, 2.25, 247.00, 0, '2026-03-26');
INSERT INTO `irrigation_history` VALUES (49, '12347', 28.41, 1.94, 233.00, 0, '2026-03-26');
INSERT INTO `irrigation_history` VALUES (50, '12346', 29.52, 2.90, 128.00, 0, '2026-03-26');
INSERT INTO `irrigation_history` VALUES (51, '12345', 18.73, 1.85, 239.00, 0, '2026-03-26');
INSERT INTO `irrigation_history` VALUES (52, '12349', 29.38, 3.88, 58.00, 0, '2026-03-25');
INSERT INTO `irrigation_history` VALUES (53, '12348', 29.09, 2.61, 242.00, 0, '2026-03-25');
INSERT INTO `irrigation_history` VALUES (54, '12349', 19.42, 3.93, 112.00, 0, '2026-03-17');
INSERT INTO `irrigation_history` VALUES (55, '12348', 23.46, 2.36, 94.00, 0, '2026-03-17');
INSERT INTO `irrigation_history` VALUES (56, '12347', 18.87, 1.63, 160.00, 0, '2026-03-17');
INSERT INTO `irrigation_history` VALUES (57, '12346', 17.39, 3.26, 139.00, 0, '2026-03-17');
INSERT INTO `irrigation_history` VALUES (58, '12349', 6.05, 3.84, 205.00, 0, '2026-03-16');
INSERT INTO `irrigation_history` VALUES (59, '12348', 13.26, 1.68, 111.00, 0, '2026-03-16');
INSERT INTO `irrigation_history` VALUES (60, '12347', 26.56, 2.22, 174.00, 0, '2026-03-16');
INSERT INTO `irrigation_history` VALUES (61, '12346', 5.63, 4.48, 229.00, 0, '2026-03-16');
INSERT INTO `irrigation_history` VALUES (62, '12349', 25.35, 3.20, 128.00, 0, '2026-03-15');
INSERT INTO `irrigation_history` VALUES (63, '12348', 7.48, 3.70, 123.00, 0, '2026-03-15');
INSERT INTO `irrigation_history` VALUES (64, '12347', 6.20, 2.56, 175.00, 1, '2026-03-15');
INSERT INTO `irrigation_history` VALUES (65, '12346', 15.98, 1.53, 195.00, 0, '2026-03-15');
INSERT INTO `irrigation_history` VALUES (66, '12349', 25.27, 2.29, 228.00, 0, '2026-03-14');
INSERT INTO `irrigation_history` VALUES (67, '12348', 19.21, 4.21, 212.00, 0, '2026-03-14');
INSERT INTO `irrigation_history` VALUES (68, '12347', 12.67, 2.97, 154.00, 0, '2026-03-14');
INSERT INTO `irrigation_history` VALUES (69, '12346', 9.10, 2.65, 134.00, 0, '2026-03-14');
INSERT INTO `irrigation_history` VALUES (70, '12349', 16.77, 3.06, 86.00, 0, '2026-03-13');
INSERT INTO `irrigation_history` VALUES (71, '12348', 10.53, 1.64, 163.00, 0, '2026-03-13');
INSERT INTO `irrigation_history` VALUES (72, '12347', 23.10, 3.21, 187.00, 0, '2026-03-13');
INSERT INTO `irrigation_history` VALUES (73, '12346', 16.39, 2.03, 153.00, 1, '2026-03-13');
INSERT INTO `irrigation_history` VALUES (74, '12345', 21.35, 1.96, 210.00, 0, '2026-03-13');
INSERT INTO `irrigation_history` VALUES (75, '12349', 13.69, 1.76, 128.00, 0, '2026-03-12');
INSERT INTO `irrigation_history` VALUES (76, '12348', 13.16, 3.09, 184.00, 0, '2026-03-12');
INSERT INTO `irrigation_history` VALUES (77, '12347', 25.35, 3.82, 135.00, 0, '2026-03-12');
INSERT INTO `irrigation_history` VALUES (78, '12346', 23.40, 2.33, 84.00, 1, '2026-03-12');
INSERT INTO `irrigation_history` VALUES (79, '12345', 19.40, 4.00, 136.00, 0, '2026-03-12');
INSERT INTO `irrigation_history` VALUES (80, '12349', 29.60, 4.36, 215.00, 0, '2026-03-11');
INSERT INTO `irrigation_history` VALUES (81, '12348', 24.64, 2.03, 154.00, 1, '2026-03-11');
INSERT INTO `irrigation_history` VALUES (82, '12347', 25.27, 4.00, 196.00, 0, '2026-03-11');
INSERT INTO `irrigation_history` VALUES (83, '12346', 18.21, 2.14, 147.00, 0, '2026-03-11');
INSERT INTO `irrigation_history` VALUES (84, '12345', 17.39, 1.81, 56.00, 0, '2026-03-11');
INSERT INTO `irrigation_history` VALUES (85, '12349', 8.85, 2.16, 177.00, 0, '2026-03-10');
INSERT INTO `irrigation_history` VALUES (86, '12348', 22.74, 4.43, 201.00, 0, '2026-03-10');
INSERT INTO `irrigation_history` VALUES (87, '12347', 28.19, 1.88, 219.00, 0, '2026-03-10');
INSERT INTO `irrigation_history` VALUES (88, '12346', 22.39, 4.32, 174.00, 0, '2026-03-10');
INSERT INTO `irrigation_history` VALUES (89, '12345', 17.43, 3.52, 226.00, 0, '2026-03-10');
INSERT INTO `irrigation_history` VALUES (90, '12349', 10.58, 1.50, 116.00, 0, '2026-03-09');
INSERT INTO `irrigation_history` VALUES (91, '12348', 11.82, 2.71, 91.00, 0, '2026-03-09');
INSERT INTO `irrigation_history` VALUES (92, '12347', 16.03, 3.81, 157.00, 0, '2026-03-09');
INSERT INTO `irrigation_history` VALUES (93, '12346', 9.70, 4.10, 203.00, 0, '2026-03-09');
INSERT INTO `irrigation_history` VALUES (94, '12345', 24.88, 2.48, 99.00, 0, '2026-03-09');
INSERT INTO `irrigation_history` VALUES (95, '12349', 18.26, 4.17, 222.00, 0, '2026-03-08');
INSERT INTO `irrigation_history` VALUES (96, '12348', 19.32, 4.42, 78.00, 0, '2026-03-08');
INSERT INTO `irrigation_history` VALUES (97, '12347', 18.11, 2.26, 189.00, 0, '2026-03-08');
INSERT INTO `irrigation_history` VALUES (98, '12346', 16.87, 2.22, 204.00, 0, '2026-03-08');
INSERT INTO `irrigation_history` VALUES (99, '12345', 14.37, 2.88, 86.00, 0, '2026-03-08');
INSERT INTO `irrigation_history` VALUES (100, '12349', 6.38, 3.65, 134.00, 0, '2026-03-07');
INSERT INTO `irrigation_history` VALUES (101, '12348', 18.14, 3.76, 88.00, 0, '2026-03-07');
INSERT INTO `irrigation_history` VALUES (102, '12347', 26.09, 2.02, 118.00, 0, '2026-03-07');
INSERT INTO `irrigation_history` VALUES (103, '12346', 26.02, 3.57, 236.00, 0, '2026-03-07');
INSERT INTO `irrigation_history` VALUES (104, '12345', 6.84, 3.46, 58.00, 0, '2026-03-07');
INSERT INTO `irrigation_history` VALUES (105, '12349', 7.80, 3.96, 203.00, 0, '2026-03-06');
INSERT INTO `irrigation_history` VALUES (106, '12348', 17.70, 2.88, 204.00, 0, '2026-03-06');
INSERT INTO `irrigation_history` VALUES (107, '12347', 7.33, 1.56, 215.00, 1, '2026-03-06');
INSERT INTO `irrigation_history` VALUES (108, '12346', 25.41, 4.23, 70.00, 0, '2026-03-06');
INSERT INTO `irrigation_history` VALUES (109, '12345', 18.03, 2.45, 54.00, 0, '2026-03-06');
INSERT INTO `irrigation_history` VALUES (110, '12349', 22.16, 4.45, 223.00, 0, '2026-03-05');
INSERT INTO `irrigation_history` VALUES (111, '12348', 10.31, 4.44, 104.00, 0, '2026-03-05');
INSERT INTO `irrigation_history` VALUES (112, '12347', 10.64, 4.22, 221.00, 0, '2026-03-05');
INSERT INTO `irrigation_history` VALUES (113, '12346', 9.85, 2.45, 50.00, 1, '2026-03-05');
INSERT INTO `irrigation_history` VALUES (114, '12345', 11.48, 1.92, 235.00, 0, '2026-03-05');
INSERT INTO `irrigation_history` VALUES (115, '12349', 10.34, 2.93, 199.00, 0, '2026-03-04');
INSERT INTO `irrigation_history` VALUES (116, '12348', 10.93, 2.41, 210.00, 0, '2026-03-04');
INSERT INTO `irrigation_history` VALUES (117, '12347', 6.41, 1.53, 225.00, 0, '2026-03-04');
INSERT INTO `irrigation_history` VALUES (118, '12346', 8.47, 3.40, 200.00, 0, '2026-03-04');
INSERT INTO `irrigation_history` VALUES (119, '12345', 5.56, 3.14, 183.00, 0, '2026-03-04');
INSERT INTO `irrigation_history` VALUES (120, '12349', 15.22, 1.51, 209.00, 0, '2026-03-03');
INSERT INTO `irrigation_history` VALUES (121, '12348', 16.03, 2.43, 94.00, 0, '2026-03-03');
INSERT INTO `irrigation_history` VALUES (122, '12347', 10.12, 3.02, 233.00, 1, '2026-03-03');
INSERT INTO `irrigation_history` VALUES (123, '12346', 18.35, 3.01, 232.00, 1, '2026-03-03');
INSERT INTO `irrigation_history` VALUES (124, '12345', 17.85, 2.76, 162.00, 0, '2026-03-03');
INSERT INTO `irrigation_history` VALUES (125, '12349', 6.06, 3.23, 201.00, 1, '2026-03-02');
INSERT INTO `irrigation_history` VALUES (126, '12348', 29.50, 3.76, 214.00, 0, '2026-03-02');
INSERT INTO `irrigation_history` VALUES (127, '12347', 23.47, 2.03, 184.00, 0, '2026-03-02');
INSERT INTO `irrigation_history` VALUES (128, '12346', 5.89, 3.76, 183.00, 1, '2026-03-02');
INSERT INTO `irrigation_history` VALUES (129, '12345', 13.41, 2.94, 129.00, 0, '2026-03-02');
INSERT INTO `irrigation_history` VALUES (130, '12349', 18.03, 4.43, 115.00, 0, '2026-03-01');
INSERT INTO `irrigation_history` VALUES (131, '12348', 16.82, 2.39, 63.00, 0, '2026-03-01');
INSERT INTO `irrigation_history` VALUES (132, '12347', 28.40, 2.72, 94.00, 0, '2026-03-01');
INSERT INTO `irrigation_history` VALUES (133, '12346', 23.37, 1.62, 249.00, 0, '2026-03-01');
INSERT INTO `irrigation_history` VALUES (134, '12345', 11.91, 3.98, 110.00, 1, '2026-03-01');
INSERT INTO `irrigation_history` VALUES (135, '12349', 11.17, 1.93, 244.00, 0, '2026-02-28');
INSERT INTO `irrigation_history` VALUES (136, '12348', 10.72, 4.08, 172.00, 0, '2026-02-28');
INSERT INTO `irrigation_history` VALUES (137, '12347', 17.38, 1.75, 237.00, 0, '2026-02-28');
INSERT INTO `irrigation_history` VALUES (138, '12346', 12.07, 1.99, 245.00, 0, '2026-02-28');
INSERT INTO `irrigation_history` VALUES (139, '12345', 28.72, 3.37, 103.00, 0, '2026-02-28');
INSERT INTO `irrigation_history` VALUES (140, '12349', 16.74, 4.48, 161.00, 0, '2026-02-27');
INSERT INTO `irrigation_history` VALUES (141, '12348', 12.16, 1.69, 142.00, 0, '2026-02-27');
INSERT INTO `irrigation_history` VALUES (142, '12347', 10.06, 3.48, 187.00, 0, '2026-02-27');
INSERT INTO `irrigation_history` VALUES (143, '12346', 10.97, 3.94, 121.00, 0, '2026-02-27');
INSERT INTO `irrigation_history` VALUES (144, '12345', 19.14, 4.06, 163.00, 0, '2026-02-27');
INSERT INTO `irrigation_history` VALUES (145, '12349', 20.49, 2.43, 189.00, 0, '2026-02-26');
INSERT INTO `irrigation_history` VALUES (146, '12348', 21.19, 3.29, 58.00, 0, '2026-02-26');
INSERT INTO `irrigation_history` VALUES (147, '12347', 28.99, 3.14, 221.00, 0, '2026-02-26');
INSERT INTO `irrigation_history` VALUES (148, '12346', 20.63, 2.13, 86.00, 0, '2026-02-26');
INSERT INTO `irrigation_history` VALUES (149, '12345', 23.67, 4.40, 168.00, 1, '2026-02-26');
INSERT INTO `irrigation_history` VALUES (150, '12349', 17.67, 2.60, 112.00, 0, '2026-02-25');
INSERT INTO `irrigation_history` VALUES (151, '12348', 12.76, 2.13, 73.00, 0, '2026-02-25');
INSERT INTO `irrigation_history` VALUES (152, '12347', 15.14, 2.03, 183.00, 0, '2026-02-25');
INSERT INTO `irrigation_history` VALUES (153, '12346', 29.10, 2.84, 118.00, 0, '2026-02-25');
INSERT INTO `irrigation_history` VALUES (154, '12345', 23.89, 3.65, 113.00, 0, '2026-02-25');

-- ----------------------------
-- Table structure for irrigationdata
-- ----------------------------
DROP TABLE IF EXISTS `irrigationdata`;
CREATE TABLE `irrigationdata`  (
  `area_no` bigint NOT NULL,
  `irrigation_status` tinyint(1) NOT NULL,
  `irrigation_area` int NOT NULL,
  `flow_rate` int NOT NULL,
  `pipe_pressure` int NOT NULL,
  `irrigation_duration` int NOT NULL,
  `isDelete` tinyint NOT NULL DEFAULT 0,
  PRIMARY KEY (`area_no`) USING BTREE,
  CONSTRAINT `irrigationdata_ibfk_1` FOREIGN KEY (`area_no`) REFERENCES `plantingarea` (`area_no`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '灌溉数据表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of irrigationdata
-- ----------------------------
INSERT INTO `irrigationdata` VALUES (1, 1, 120, 12, 3, 45, 0);
INSERT INTO `irrigationdata` VALUES (2, 0, 80, 8, 2, 0, 0);
INSERT INTO `irrigationdata` VALUES (3, 1, 180, 15, 4, 60, 0);
INSERT INTO `irrigationdata` VALUES (4, 0, 160, 0, 0, 0, 0);
INSERT INTO `irrigationdata` VALUES (5, 1, 250, 15, 4, 60, 0);
INSERT INTO `irrigationdata` VALUES (6, 1, 90, 8, 2, 30, 0);

-- ----------------------------
-- Table structure for plantingarea
-- ----------------------------
DROP TABLE IF EXISTS `plantingarea`;
CREATE TABLE `plantingarea`  (
  `area_no` bigint NOT NULL AUTO_INCREMENT,
  `area_size` int NOT NULL,
  `status` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `days_to_pick` int NOT NULL,
  `isDelete` tinyint NOT NULL DEFAULT 0,
  PRIMARY KEY (`area_no`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '种植区信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of plantingarea
-- ----------------------------
INSERT INTO `plantingarea` VALUES (1, 120, '生长期', 35, 0);
INSERT INTO `plantingarea` VALUES (2, 200, '采摘期', 5, 0);
INSERT INTO `plantingarea` VALUES (3, 180, '休眠期', 90, 0);
INSERT INTO `plantingarea` VALUES (4, 160, '幼苗期', 120, 0);
INSERT INTO `plantingarea` VALUES (5, 250, '生长期', 45, 0);
INSERT INTO `plantingarea` VALUES (6, 90, '采摘期', 3, 0);

-- ----------------------------
-- Table structure for soil_history
-- ----------------------------
DROP TABLE IF EXISTS `soil_history`;
CREATE TABLE `soil_history`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `garden_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `moisture` decimal(5, 2) NULL DEFAULT NULL,
  `temperature` decimal(5, 2) NULL DEFAULT NULL,
  `nutrient` decimal(5, 2) NULL DEFAULT NULL,
  `is_abnormal` tinyint(1) NULL DEFAULT 0,
  `recorded_at` date NOT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_garden_date`(`garden_id` ASC, `recorded_at` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of soil_history
-- ----------------------------
INSERT INTO `soil_history` VALUES (1, '12345', 65.20, 22.50, 48.50, 0, '2026-03-25');
INSERT INTO `soil_history` VALUES (2, '12345', 60.10, 28.50, 47.80, 1, '2026-03-24');
INSERT INTO `soil_history` VALUES (3, '12345', 62.30, 23.10, 48.20, 0, '2026-03-23');
INSERT INTO `soil_history` VALUES (4, '12346', 58.50, 24.20, 45.80, 0, '2026-03-25');
INSERT INTO `soil_history` VALUES (5, '12346', 55.10, 25.00, 44.50, 1, '2026-03-24');
INSERT INTO `soil_history` VALUES (6, '12346', 57.80, 24.50, 45.20, 0, '2026-03-23');
INSERT INTO `soil_history` VALUES (7, '12347', 68.90, 21.80, 49.00, 0, '2026-03-25');
INSERT INTO `soil_history` VALUES (8, '12345', 42.50, 22.10, 68.00, 0, '2026-03-18');
INSERT INTO `soil_history` VALUES (9, '12345', 43.20, 22.50, 67.50, 0, '2026-03-19');
INSERT INTO `soil_history` VALUES (10, '12345', 41.80, 23.10, 69.20, 0, '2026-03-20');
INSERT INTO `soil_history` VALUES (11, '12345', 40.30, 24.50, 66.80, 0, '2026-03-21');
INSERT INTO `soil_history` VALUES (12, '12345', 38.90, 28.20, 65.10, 1, '2026-03-22');
INSERT INTO `soil_history` VALUES (13, '12345', 44.10, 21.80, 70.30, 0, '2026-03-23');
INSERT INTO `soil_history` VALUES (14, '12345', 45.60, 22.00, 71.50, 0, '2026-03-24');
INSERT INTO `soil_history` VALUES (15, '12346', 55.30, 21.50, 72.10, 0, '2026-03-18');
INSERT INTO `soil_history` VALUES (16, '12346', 54.80, 22.00, 71.80, 0, '2026-03-19');
INSERT INTO `soil_history` VALUES (17, '12346', 56.10, 22.30, 73.50, 0, '2026-03-20');
INSERT INTO `soil_history` VALUES (18, '12346', 53.20, 23.80, 70.20, 0, '2026-03-21');
INSERT INTO `soil_history` VALUES (19, '12346', 51.50, 25.10, 68.90, 0, '2026-03-22');
INSERT INTO `soil_history` VALUES (20, '12346', 57.40, 21.20, 74.00, 0, '2026-03-23');
INSERT INTO `soil_history` VALUES (21, '12346', 58.20, 21.00, 75.20, 0, '2026-03-24');
INSERT INTO `soil_history` VALUES (22, '12345', 62.80, 21.00, 50.00, 0, '2026-03-17');
INSERT INTO `soil_history` VALUES (23, '12345', 60.50, 20.50, 48.00, 0, '2026-03-16');
INSERT INTO `soil_history` VALUES (24, '12345', 58.30, 19.80, 47.00, 0, '2026-03-15');
INSERT INTO `soil_history` VALUES (25, '12345', 55.90, 19.20, 46.00, 1, '2026-03-14');
INSERT INTO `soil_history` VALUES (26, '12345', 67.10, 23.80, 52.00, 0, '2026-03-13');
INSERT INTO `soil_history` VALUES (27, '12345', 70.20, 24.50, 55.00, 0, '2026-03-12');
INSERT INTO `soil_history` VALUES (28, '12345', 68.00, 23.00, 53.00, 0, '2026-03-11');
INSERT INTO `soil_history` VALUES (29, '12346', 52.00, 26.80, 58.00, 0, '2026-03-17');
INSERT INTO `soil_history` VALUES (30, '12346', 49.50, 27.50, 56.00, 1, '2026-03-16');
INSERT INTO `soil_history` VALUES (31, '12346', 54.30, 25.60, 60.00, 0, '2026-03-15');
INSERT INTO `soil_history` VALUES (32, '12346', 56.80, 24.20, 62.00, 0, '2026-03-14');
INSERT INTO `soil_history` VALUES (33, '12346', 48.10, 28.30, 54.00, 1, '2026-03-13');
INSERT INTO `soil_history` VALUES (34, '12347', 45.00, 22.00, 65.00, 0, '2026-03-24');
INSERT INTO `soil_history` VALUES (35, '12347', 43.50, 21.50, 63.00, 0, '2026-03-23');
INSERT INTO `soil_history` VALUES (36, '12347', 47.80, 23.20, 67.00, 0, '2026-03-22');
INSERT INTO `soil_history` VALUES (37, '12347', 41.20, 20.80, 61.00, 1, '2026-03-21');
INSERT INTO `soil_history` VALUES (38, '12347', 50.10, 24.00, 70.00, 0, '2026-03-20');
INSERT INTO `soil_history` VALUES (39, '12347', 48.60, 23.50, 68.00, 0, '2026-03-19');
INSERT INTO `soil_history` VALUES (40, '12347', 46.30, 22.80, 66.00, 0, '2026-03-18');
INSERT INTO `soil_history` VALUES (41, '12348', 58.50, 21.50, 55.00, 0, '2026-03-24');
INSERT INTO `soil_history` VALUES (42, '12348', 56.20, 20.80, 53.00, 0, '2026-03-23');
INSERT INTO `soil_history` VALUES (43, '12348', 60.10, 22.30, 57.00, 0, '2026-03-22');
INSERT INTO `soil_history` VALUES (44, '12348', 53.80, 19.50, 50.00, 1, '2026-03-21');
INSERT INTO `soil_history` VALUES (45, '12348', 62.40, 23.00, 59.00, 0, '2026-03-20');
INSERT INTO `soil_history` VALUES (46, '12348', 61.00, 22.50, 58.00, 0, '2026-03-19');
INSERT INTO `soil_history` VALUES (47, '12348', 57.60, 21.00, 54.00, 0, '2026-03-18');
INSERT INTO `soil_history` VALUES (48, '12349', 42.00, 20.00, 72.00, 0, '2026-03-24');
INSERT INTO `soil_history` VALUES (49, '12349', 39.50, 19.50, 70.00, 1, '2026-03-23');
INSERT INTO `soil_history` VALUES (50, '12349', 44.80, 20.80, 74.00, 0, '2026-03-22');
INSERT INTO `soil_history` VALUES (51, '12349', 38.20, 18.80, 68.00, 1, '2026-03-21');
INSERT INTO `soil_history` VALUES (52, '12349', 46.10, 21.50, 76.00, 0, '2026-03-20');
INSERT INTO `soil_history` VALUES (53, '12349', 45.00, 21.00, 75.00, 0, '2026-03-19');
INSERT INTO `soil_history` VALUES (54, '12349', 43.30, 20.30, 73.00, 0, '2026-03-18');
INSERT INTO `soil_history` VALUES (55, '12349', 71.80, 19.80, 69.50, 0, '2026-03-26');
INSERT INTO `soil_history` VALUES (56, '12348', 74.80, 19.20, 49.50, 0, '2026-03-26');
INSERT INTO `soil_history` VALUES (57, '12347', 63.70, 24.60, 66.60, 0, '2026-03-26');
INSERT INTO `soil_history` VALUES (58, '12346', 62.60, 15.10, 38.70, 0, '2026-03-26');
INSERT INTO `soil_history` VALUES (59, '12345', 47.90, 29.30, 40.70, 0, '2026-03-26');
INSERT INTO `soil_history` VALUES (60, '12349', 51.90, 28.50, 65.10, 0, '2026-03-25');
INSERT INTO `soil_history` VALUES (61, '12348', 67.00, 13.90, 55.60, 0, '2026-03-25');
INSERT INTO `soil_history` VALUES (62, '12349', 65.40, 20.60, 54.00, 0, '2026-03-17');
INSERT INTO `soil_history` VALUES (63, '12348', 55.80, 13.40, 39.90, 0, '2026-03-17');
INSERT INTO `soil_history` VALUES (64, '12347', 48.30, 25.70, 38.70, 0, '2026-03-17');
INSERT INTO `soil_history` VALUES (65, '12349', 57.10, 18.70, 58.70, 0, '2026-03-16');
INSERT INTO `soil_history` VALUES (66, '12348', 42.70, 13.10, 35.50, 0, '2026-03-16');
INSERT INTO `soil_history` VALUES (67, '12347', 59.80, 18.80, 49.80, 0, '2026-03-16');
INSERT INTO `soil_history` VALUES (68, '12349', 43.30, 27.20, 79.40, 0, '2026-03-15');
INSERT INTO `soil_history` VALUES (69, '12348', 41.90, 12.50, 30.40, 0, '2026-03-15');
INSERT INTO `soil_history` VALUES (70, '12347', 69.30, 26.40, 71.00, 0, '2026-03-15');
INSERT INTO `soil_history` VALUES (71, '12349', 79.20, 27.10, 42.60, 0, '2026-03-14');
INSERT INTO `soil_history` VALUES (72, '12348', 77.90, 21.40, 68.30, 0, '2026-03-14');
INSERT INTO `soil_history` VALUES (73, '12347', 40.50, 17.10, 48.20, 0, '2026-03-14');
INSERT INTO `soil_history` VALUES (74, '12349', 71.60, 12.40, 66.60, 0, '2026-03-13');
INSERT INTO `soil_history` VALUES (75, '12348', 72.50, 16.70, 72.80, 0, '2026-03-13');
INSERT INTO `soil_history` VALUES (76, '12347', 78.10, 16.50, 49.40, 0, '2026-03-13');
INSERT INTO `soil_history` VALUES (77, '12349', 71.40, 18.40, 50.70, 1, '2026-03-12');
INSERT INTO `soil_history` VALUES (78, '12348', 72.30, 12.20, 61.50, 0, '2026-03-12');
INSERT INTO `soil_history` VALUES (79, '12347', 68.00, 14.60, 61.70, 0, '2026-03-12');
INSERT INTO `soil_history` VALUES (80, '12346', 69.80, 21.70, 53.50, 0, '2026-03-12');
INSERT INTO `soil_history` VALUES (81, '12349', 48.00, 27.10, 59.60, 0, '2026-03-11');
INSERT INTO `soil_history` VALUES (82, '12348', 57.30, 27.10, 75.00, 0, '2026-03-11');
INSERT INTO `soil_history` VALUES (83, '12347', 48.00, 13.10, 65.70, 0, '2026-03-11');
INSERT INTO `soil_history` VALUES (84, '12346', 70.80, 24.60, 39.50, 0, '2026-03-11');
INSERT INTO `soil_history` VALUES (85, '12349', 66.70, 26.30, 78.20, 0, '2026-03-10');
INSERT INTO `soil_history` VALUES (86, '12348', 52.00, 15.30, 30.90, 0, '2026-03-10');
INSERT INTO `soil_history` VALUES (87, '12347', 65.40, 22.20, 76.10, 0, '2026-03-10');
INSERT INTO `soil_history` VALUES (88, '12346', 71.70, 16.10, 68.40, 0, '2026-03-10');
INSERT INTO `soil_history` VALUES (89, '12345', 57.60, 25.60, 52.90, 1, '2026-03-10');
INSERT INTO `soil_history` VALUES (90, '12349', 70.20, 24.60, 41.30, 1, '2026-03-09');
INSERT INTO `soil_history` VALUES (91, '12348', 60.40, 19.90, 62.90, 0, '2026-03-09');
INSERT INTO `soil_history` VALUES (92, '12347', 76.70, 23.70, 54.40, 0, '2026-03-09');
INSERT INTO `soil_history` VALUES (93, '12346', 40.60, 22.60, 74.60, 0, '2026-03-09');
INSERT INTO `soil_history` VALUES (94, '12345', 73.20, 12.80, 66.10, 0, '2026-03-09');
INSERT INTO `soil_history` VALUES (95, '12349', 50.90, 28.10, 62.50, 0, '2026-03-08');
INSERT INTO `soil_history` VALUES (96, '12348', 76.70, 27.50, 58.30, 0, '2026-03-08');
INSERT INTO `soil_history` VALUES (97, '12347', 60.50, 27.00, 61.50, 0, '2026-03-08');
INSERT INTO `soil_history` VALUES (98, '12346', 54.80, 28.00, 47.30, 1, '2026-03-08');
INSERT INTO `soil_history` VALUES (99, '12345', 49.70, 12.80, 55.00, 0, '2026-03-08');
INSERT INTO `soil_history` VALUES (100, '12349', 52.60, 20.80, 54.60, 0, '2026-03-07');
INSERT INTO `soil_history` VALUES (101, '12348', 59.90, 21.10, 32.00, 0, '2026-03-07');
INSERT INTO `soil_history` VALUES (102, '12347', 51.20, 18.50, 78.00, 0, '2026-03-07');
INSERT INTO `soil_history` VALUES (103, '12346', 68.50, 19.40, 75.60, 0, '2026-03-07');
INSERT INTO `soil_history` VALUES (104, '12345', 76.90, 23.10, 46.10, 0, '2026-03-07');
INSERT INTO `soil_history` VALUES (105, '12349', 71.80, 25.00, 41.20, 0, '2026-03-06');
INSERT INTO `soil_history` VALUES (106, '12348', 43.80, 23.00, 68.70, 1, '2026-03-06');
INSERT INTO `soil_history` VALUES (107, '12347', 73.90, 14.50, 37.50, 0, '2026-03-06');
INSERT INTO `soil_history` VALUES (108, '12346', 48.70, 13.60, 69.60, 0, '2026-03-06');
INSERT INTO `soil_history` VALUES (109, '12345', 43.60, 18.60, 58.20, 0, '2026-03-06');
INSERT INTO `soil_history` VALUES (110, '12349', 75.90, 18.10, 30.00, 0, '2026-03-05');
INSERT INTO `soil_history` VALUES (111, '12348', 76.80, 23.70, 53.80, 0, '2026-03-05');
INSERT INTO `soil_history` VALUES (112, '12347', 70.90, 21.70, 48.40, 0, '2026-03-05');
INSERT INTO `soil_history` VALUES (113, '12346', 41.30, 20.70, 45.50, 0, '2026-03-05');
INSERT INTO `soil_history` VALUES (114, '12345', 64.20, 24.80, 66.20, 0, '2026-03-05');
INSERT INTO `soil_history` VALUES (115, '12349', 51.80, 29.90, 33.90, 0, '2026-03-04');
INSERT INTO `soil_history` VALUES (116, '12348', 73.50, 29.00, 39.90, 0, '2026-03-04');
INSERT INTO `soil_history` VALUES (117, '12347', 49.80, 25.00, 74.00, 0, '2026-03-04');
INSERT INTO `soil_history` VALUES (118, '12346', 59.90, 26.50, 56.30, 0, '2026-03-04');
INSERT INTO `soil_history` VALUES (119, '12345', 60.40, 28.10, 77.10, 1, '2026-03-04');
INSERT INTO `soil_history` VALUES (120, '12349', 52.80, 21.10, 59.00, 0, '2026-03-03');
INSERT INTO `soil_history` VALUES (121, '12348', 46.40, 23.80, 69.90, 1, '2026-03-03');
INSERT INTO `soil_history` VALUES (122, '12347', 68.90, 21.80, 57.90, 0, '2026-03-03');
INSERT INTO `soil_history` VALUES (123, '12346', 44.50, 13.60, 35.70, 0, '2026-03-03');
INSERT INTO `soil_history` VALUES (124, '12345', 45.30, 26.10, 55.30, 0, '2026-03-03');
INSERT INTO `soil_history` VALUES (125, '12349', 56.80, 21.70, 51.20, 0, '2026-03-02');
INSERT INTO `soil_history` VALUES (126, '12348', 50.40, 26.10, 36.50, 0, '2026-03-02');
INSERT INTO `soil_history` VALUES (127, '12347', 45.70, 26.30, 57.00, 0, '2026-03-02');
INSERT INTO `soil_history` VALUES (128, '12346', 78.40, 27.30, 48.40, 0, '2026-03-02');
INSERT INTO `soil_history` VALUES (129, '12345', 54.90, 29.60, 68.80, 0, '2026-03-02');
INSERT INTO `soil_history` VALUES (130, '12349', 55.20, 13.40, 42.00, 0, '2026-03-01');
INSERT INTO `soil_history` VALUES (131, '12348', 44.90, 24.80, 39.20, 0, '2026-03-01');
INSERT INTO `soil_history` VALUES (132, '12347', 56.20, 23.80, 32.60, 0, '2026-03-01');
INSERT INTO `soil_history` VALUES (133, '12346', 52.60, 24.50, 56.90, 0, '2026-03-01');
INSERT INTO `soil_history` VALUES (134, '12345', 55.80, 15.00, 62.60, 0, '2026-03-01');
INSERT INTO `soil_history` VALUES (135, '12349', 73.90, 29.30, 42.50, 0, '2026-02-28');
INSERT INTO `soil_history` VALUES (136, '12348', 44.20, 19.50, 68.50, 0, '2026-02-28');
INSERT INTO `soil_history` VALUES (137, '12347', 67.10, 22.70, 76.80, 0, '2026-02-28');
INSERT INTO `soil_history` VALUES (138, '12346', 68.20, 26.70, 78.00, 0, '2026-02-28');
INSERT INTO `soil_history` VALUES (139, '12345', 75.50, 18.90, 42.10, 1, '2026-02-28');
INSERT INTO `soil_history` VALUES (140, '12349', 64.40, 27.20, 49.70, 0, '2026-02-27');
INSERT INTO `soil_history` VALUES (141, '12348', 40.80, 25.90, 70.40, 0, '2026-02-27');
INSERT INTO `soil_history` VALUES (142, '12347', 46.80, 24.50, 77.60, 0, '2026-02-27');
INSERT INTO `soil_history` VALUES (143, '12346', 62.50, 25.70, 35.70, 0, '2026-02-27');
INSERT INTO `soil_history` VALUES (144, '12345', 44.90, 25.20, 45.30, 0, '2026-02-27');
INSERT INTO `soil_history` VALUES (145, '12349', 68.50, 22.40, 68.10, 1, '2026-02-26');
INSERT INTO `soil_history` VALUES (146, '12348', 42.30, 13.40, 41.00, 0, '2026-02-26');
INSERT INTO `soil_history` VALUES (147, '12347', 67.50, 26.80, 32.90, 0, '2026-02-26');
INSERT INTO `soil_history` VALUES (148, '12346', 77.30, 15.50, 39.00, 0, '2026-02-26');
INSERT INTO `soil_history` VALUES (149, '12345', 41.70, 16.60, 38.30, 1, '2026-02-26');
INSERT INTO `soil_history` VALUES (150, '12349', 71.00, 24.80, 41.50, 1, '2026-02-25');
INSERT INTO `soil_history` VALUES (151, '12348', 55.50, 28.10, 45.40, 0, '2026-02-25');
INSERT INTO `soil_history` VALUES (152, '12347', 54.20, 15.70, 78.00, 0, '2026-02-25');
INSERT INTO `soil_history` VALUES (153, '12346', 41.90, 24.30, 43.50, 0, '2026-02-25');
INSERT INTO `soil_history` VALUES (154, '12345', 67.70, 22.10, 66.00, 0, '2026-02-25');

-- ----------------------------
-- Table structure for soilcondition
-- ----------------------------
DROP TABLE IF EXISTS `soilcondition`;
CREATE TABLE `soilcondition`  (
  `tea_garden_no` bigint NOT NULL,
  `moisture` int NOT NULL,
  `nutrient` int NOT NULL,
  `isDelete` tinyint NOT NULL DEFAULT 0,
  PRIMARY KEY (`tea_garden_no`) USING BTREE,
  CONSTRAINT `soilcondition_ibfk_1` FOREIGN KEY (`tea_garden_no`) REFERENCES `teagarden` (`Tno`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '土壤情况表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of soilcondition
-- ----------------------------
INSERT INTO `soilcondition` VALUES (12345, 42, 68, 0);
INSERT INTO `soilcondition` VALUES (12346, 55, 72, 0);
INSERT INTO `soilcondition` VALUES (12347, 38, 61, 0);
INSERT INTO `soilcondition` VALUES (12348, 55, 72, 0);
INSERT INTO `soilcondition` VALUES (12349, 38, 81, 0);

-- ----------------------------
-- Table structure for teagarden
-- ----------------------------
DROP TABLE IF EXISTS `teagarden`;
CREATE TABLE `teagarden`  (
  `Tno` bigint NOT NULL AUTO_INCREMENT COMMENT '茶园编号',
  `Tname` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '茶园名称',
  `Devicecount` bigint NOT NULL DEFAULT 0 COMMENT '监测设备数量',
  `Tsize` bigint NOT NULL COMMENT '面积',
  `Tmanager` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '管理员',
  `Tlocation` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '位置（经纬度）',
  `Toutput` bigint NOT NULL COMMENT '年产量',
  `Twaterlevel` int NULL DEFAULT NULL COMMENT '茶园水位',
  `isDelete` tinyint NOT NULL DEFAULT 0,
  PRIMARY KEY (`Tno`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '茶园表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of teagarden
-- ----------------------------
INSERT INTO `teagarden` VALUES (12345, '龙井茶园', 6, 500, '张明', '104.06,30.57', 1250, 66, 0);
INSERT INTO `teagarden` VALUES (12346, '碧螺春茶园', 4, 800, '李芳', '104.07,30.58', 1850, 72, 0);
INSERT INTO `teagarden` VALUES (12347, '铁观音茶园', 3, 600, '王强', '104.06,30.57', 950, 58, 0);
INSERT INTO `teagarden` VALUES (12348, '大红袍茶园', 5, 720, '陈建国', '117.98,24.48', 1680, 71, 0);
INSERT INTO `teagarden` VALUES (12349, '白毫银针茶园', 3, 450, '林秀英', '119.30,26.08', 780, 55, 0);

-- ----------------------------
-- Table structure for teagardenincome
-- ----------------------------
DROP TABLE IF EXISTS `teagardenincome`;
CREATE TABLE `teagardenincome`  (
  `tea_garden_no` bigint NOT NULL,
  `income_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `profit` int NOT NULL,
  `isDelete` tinyint NOT NULL DEFAULT 0,
  PRIMARY KEY (`tea_garden_no`, `income_name`) USING BTREE,
  CONSTRAINT `teagardenincome_ibfk_1` FOREIGN KEY (`tea_garden_no`) REFERENCES `teagarden` (`Tno`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '茶园收益表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of teagardenincome
-- ----------------------------
INSERT INTO `teagardenincome` VALUES (12345, '夏茶销售', 42, 0);
INSERT INTO `teagardenincome` VALUES (12345, '春茶销售', 85, 0);
INSERT INTO `teagardenincome` VALUES (12345, '茶叶加工', 65, 0);
INSERT INTO `teagardenincome` VALUES (12345, '茶园旅游', 28, 0);
INSERT INTO `teagardenincome` VALUES (12345, '茶园采摘', 32, 0);
INSERT INTO `teagardenincome` VALUES (12345, '茶文化体验', 18, 0);
INSERT INTO `teagardenincome` VALUES (12346, '夏茶销售', 55, 0);
INSERT INTO `teagardenincome` VALUES (12346, '春茶销售', 92, 0);
INSERT INTO `teagardenincome` VALUES (12346, '秋茶销售', 38, 0);
INSERT INTO `teagardenincome` VALUES (12346, '茶叶深加工', 75, 0);
INSERT INTO `teagardenincome` VALUES (12346, '茶园旅游', 42, 0);
INSERT INTO `teagardenincome` VALUES (12347, '春茶销售', 70, 0);
INSERT INTO `teagardenincome` VALUES (12347, '秋茶销售', 48, 0);
INSERT INTO `teagardenincome` VALUES (12347, '茶文化体验', 15, 0);
INSERT INTO `teagardenincome` VALUES (12348, '夏茶销售', 72, 0);
INSERT INTO `teagardenincome` VALUES (12348, '岩茶加工', 95, 0);
INSERT INTO `teagardenincome` VALUES (12348, '春茶销售', 150, 0);
INSERT INTO `teagardenincome` VALUES (12348, '茶园旅游', 55, 0);
INSERT INTO `teagardenincome` VALUES (12349, '白茶加工', 88, 0);
INSERT INTO `teagardenincome` VALUES (12349, '茶叶出口', 130, 0);
INSERT INTO `teagardenincome` VALUES (12349, '银针销售', 200, 0);

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'id',
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户名',
  `password` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '密码',
  `user_role` int NOT NULL DEFAULT 0 COMMENT 'ç”¨æˆ·è§’è‰² 0-æ™®é€šç”¨æˆ· 1-ç®¡ç†å‘˜',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES (1, 'admin', '08c3ac0f75f3284514df3eb66def3e0c', 1);
INSERT INTO `user` VALUES (2, 'demo_user', '949dbcb9ed16d2959baf37898a991134', 1);

-- ----------------------------
-- Table structure for yield_history
-- ----------------------------
DROP TABLE IF EXISTS `yield_history`;
CREATE TABLE `yield_history`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `garden_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `output` decimal(10, 2) NULL DEFAULT NULL,
  `is_abnormal` tinyint(1) NULL DEFAULT 0,
  `recorded_at` date NOT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_garden_date`(`garden_id` ASC, `recorded_at` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of yield_history
-- ----------------------------
INSERT INTO `yield_history` VALUES (1, '12345', 1250.50, 0, '2026-03-01');
INSERT INTO `yield_history` VALUES (2, '12345', 1200.80, 0, '2026-02-01');
INSERT INTO `yield_history` VALUES (3, '12345', 1180.20, 1, '2026-01-01');
INSERT INTO `yield_history` VALUES (4, '12346', 1850.30, 0, '2026-03-01');
INSERT INTO `yield_history` VALUES (5, '12346', 1800.50, 0, '2026-02-01');
INSERT INTO `yield_history` VALUES (6, '12346', 1780.90, 0, '2026-01-01');
INSERT INTO `yield_history` VALUES (7, '12347', 950.70, 1, '2026-03-01');
INSERT INTO `yield_history` VALUES (8, '12347', 1050.20, 0, '2026-02-01');
INSERT INTO `yield_history` VALUES (9, '12347', 1080.50, 0, '2026-01-01');
INSERT INTO `yield_history` VALUES (10, '12345', 180.50, 0, '2026-03-18');
INSERT INTO `yield_history` VALUES (11, '12345', 195.20, 0, '2026-03-19');
INSERT INTO `yield_history` VALUES (12, '12345', 172.80, 0, '2026-03-20');
INSERT INTO `yield_history` VALUES (13, '12345', 210.30, 0, '2026-03-21');
INSERT INTO `yield_history` VALUES (14, '12345', 188.60, 0, '2026-03-22');
INSERT INTO `yield_history` VALUES (15, '12345', 201.40, 0, '2026-03-23');
INSERT INTO `yield_history` VALUES (16, '12345', 192.00, 0, '2026-03-24');
INSERT INTO `yield_history` VALUES (17, '12346', 250.00, 0, '2026-03-18');
INSERT INTO `yield_history` VALUES (18, '12346', 268.50, 0, '2026-03-19');
INSERT INTO `yield_history` VALUES (19, '12346', 242.30, 0, '2026-03-20');
INSERT INTO `yield_history` VALUES (20, '12346', 275.80, 0, '2026-03-21');
INSERT INTO `yield_history` VALUES (21, '12346', 260.10, 0, '2026-03-22');
INSERT INTO `yield_history` VALUES (22, '12346', 280.20, 0, '2026-03-23');
INSERT INTO `yield_history` VALUES (23, '12346', 270.50, 0, '2026-03-24');
INSERT INTO `yield_history` VALUES (24, '12345', 185.50, 0, '2026-03-17');
INSERT INTO `yield_history` VALUES (25, '12345', 178.20, 0, '2026-03-16');
INSERT INTO `yield_history` VALUES (26, '12345', 192.80, 0, '2026-03-15');
INSERT INTO `yield_history` VALUES (27, '12345', 165.00, 1, '2026-03-14');
INSERT INTO `yield_history` VALUES (28, '12345', 198.30, 0, '2026-03-13');
INSERT INTO `yield_history` VALUES (29, '12347', 135.00, 0, '2026-03-24');
INSERT INTO `yield_history` VALUES (30, '12347', 128.50, 0, '2026-03-23');
INSERT INTO `yield_history` VALUES (31, '12347', 142.30, 0, '2026-03-22');
INSERT INTO `yield_history` VALUES (32, '12347', 118.80, 1, '2026-03-21');
INSERT INTO `yield_history` VALUES (33, '12347', 150.20, 0, '2026-03-20');
INSERT INTO `yield_history` VALUES (34, '12347', 145.60, 0, '2026-03-19');
INSERT INTO `yield_history` VALUES (35, '12347', 138.90, 0, '2026-03-18');
INSERT INTO `yield_history` VALUES (36, '12348', 240.00, 0, '2026-03-24');
INSERT INTO `yield_history` VALUES (37, '12348', 232.50, 0, '2026-03-23');
INSERT INTO `yield_history` VALUES (38, '12348', 255.80, 0, '2026-03-22');
INSERT INTO `yield_history` VALUES (39, '12348', 210.20, 1, '2026-03-21');
INSERT INTO `yield_history` VALUES (40, '12348', 268.30, 0, '2026-03-20');
INSERT INTO `yield_history` VALUES (41, '12348', 260.10, 0, '2026-03-19');
INSERT INTO `yield_history` VALUES (42, '12348', 245.70, 0, '2026-03-18');
INSERT INTO `yield_history` VALUES (43, '12349', 110.00, 0, '2026-03-24');
INSERT INTO `yield_history` VALUES (44, '12349', 105.30, 0, '2026-03-23');
INSERT INTO `yield_history` VALUES (45, '12349', 118.50, 0, '2026-03-22');
INSERT INTO `yield_history` VALUES (46, '12349', 95.80, 1, '2026-03-21');
INSERT INTO `yield_history` VALUES (47, '12349', 125.20, 0, '2026-03-20');
INSERT INTO `yield_history` VALUES (48, '12349', 120.60, 0, '2026-03-19');
INSERT INTO `yield_history` VALUES (49, '12349', 112.40, 0, '2026-03-18');
INSERT INTO `yield_history` VALUES (50, '12349', 160.20, 0, '2026-03-26');
INSERT INTO `yield_history` VALUES (51, '12348', 116.90, 0, '2026-03-26');
INSERT INTO `yield_history` VALUES (52, '12347', 278.10, 0, '2026-03-26');
INSERT INTO `yield_history` VALUES (53, '12346', 133.00, 0, '2026-03-26');
INSERT INTO `yield_history` VALUES (54, '12345', 322.90, 0, '2026-03-26');
INSERT INTO `yield_history` VALUES (55, '12349', 438.60, 0, '2026-03-25');
INSERT INTO `yield_history` VALUES (56, '12348', 126.70, 0, '2026-03-25');
INSERT INTO `yield_history` VALUES (57, '12347', 360.00, 0, '2026-03-25');
INSERT INTO `yield_history` VALUES (58, '12346', 399.20, 0, '2026-03-25');
INSERT INTO `yield_history` VALUES (59, '12345', 244.20, 0, '2026-03-25');
INSERT INTO `yield_history` VALUES (60, '12349', 147.00, 0, '2026-03-17');
INSERT INTO `yield_history` VALUES (61, '12348', 494.80, 0, '2026-03-17');
INSERT INTO `yield_history` VALUES (62, '12347', 378.70, 0, '2026-03-17');
INSERT INTO `yield_history` VALUES (63, '12346', 242.90, 0, '2026-03-17');
INSERT INTO `yield_history` VALUES (64, '12349', 305.50, 0, '2026-03-16');
INSERT INTO `yield_history` VALUES (65, '12348', 318.80, 0, '2026-03-16');
INSERT INTO `yield_history` VALUES (66, '12347', 408.50, 1, '2026-03-16');
INSERT INTO `yield_history` VALUES (67, '12346', 392.60, 0, '2026-03-16');
INSERT INTO `yield_history` VALUES (68, '12349', 483.20, 0, '2026-03-15');
INSERT INTO `yield_history` VALUES (69, '12348', 346.20, 0, '2026-03-15');
INSERT INTO `yield_history` VALUES (70, '12347', 129.40, 0, '2026-03-15');
INSERT INTO `yield_history` VALUES (71, '12346', 442.60, 0, '2026-03-15');
INSERT INTO `yield_history` VALUES (72, '12349', 344.50, 0, '2026-03-14');
INSERT INTO `yield_history` VALUES (73, '12348', 462.70, 0, '2026-03-14');
INSERT INTO `yield_history` VALUES (74, '12347', 390.50, 0, '2026-03-14');
INSERT INTO `yield_history` VALUES (75, '12346', 356.00, 0, '2026-03-14');
INSERT INTO `yield_history` VALUES (76, '12349', 349.10, 0, '2026-03-13');
INSERT INTO `yield_history` VALUES (77, '12348', 129.10, 0, '2026-03-13');
INSERT INTO `yield_history` VALUES (78, '12347', 410.60, 0, '2026-03-13');
INSERT INTO `yield_history` VALUES (79, '12346', 140.20, 0, '2026-03-13');
INSERT INTO `yield_history` VALUES (80, '12349', 468.30, 0, '2026-03-12');
INSERT INTO `yield_history` VALUES (81, '12348', 335.00, 0, '2026-03-12');
INSERT INTO `yield_history` VALUES (82, '12347', 451.00, 0, '2026-03-12');
INSERT INTO `yield_history` VALUES (83, '12346', 254.20, 0, '2026-03-12');
INSERT INTO `yield_history` VALUES (84, '12345', 270.30, 0, '2026-03-12');
INSERT INTO `yield_history` VALUES (85, '12349', 348.80, 0, '2026-03-11');
INSERT INTO `yield_history` VALUES (86, '12348', 493.90, 0, '2026-03-11');
INSERT INTO `yield_history` VALUES (87, '12347', 144.30, 0, '2026-03-11');
INSERT INTO `yield_history` VALUES (88, '12346', 196.10, 0, '2026-03-11');
INSERT INTO `yield_history` VALUES (89, '12345', 328.30, 0, '2026-03-11');
INSERT INTO `yield_history` VALUES (90, '12349', 371.50, 0, '2026-03-10');
INSERT INTO `yield_history` VALUES (91, '12348', 405.00, 0, '2026-03-10');
INSERT INTO `yield_history` VALUES (92, '12347', 251.80, 0, '2026-03-10');
INSERT INTO `yield_history` VALUES (93, '12346', 239.70, 0, '2026-03-10');
INSERT INTO `yield_history` VALUES (94, '12345', 187.90, 0, '2026-03-10');
INSERT INTO `yield_history` VALUES (95, '12349', 112.20, 0, '2026-03-09');
INSERT INTO `yield_history` VALUES (96, '12348', 341.70, 0, '2026-03-09');
INSERT INTO `yield_history` VALUES (97, '12347', 182.90, 0, '2026-03-09');
INSERT INTO `yield_history` VALUES (98, '12346', 298.60, 0, '2026-03-09');
INSERT INTO `yield_history` VALUES (99, '12345', 327.20, 0, '2026-03-09');
INSERT INTO `yield_history` VALUES (100, '12349', 229.80, 1, '2026-03-08');
INSERT INTO `yield_history` VALUES (101, '12348', 122.10, 0, '2026-03-08');
INSERT INTO `yield_history` VALUES (102, '12347', 152.00, 0, '2026-03-08');
INSERT INTO `yield_history` VALUES (103, '12346', 489.60, 0, '2026-03-08');
INSERT INTO `yield_history` VALUES (104, '12345', 234.90, 0, '2026-03-08');
INSERT INTO `yield_history` VALUES (105, '12349', 356.00, 0, '2026-03-07');
INSERT INTO `yield_history` VALUES (106, '12348', 149.20, 0, '2026-03-07');
INSERT INTO `yield_history` VALUES (107, '12347', 331.50, 0, '2026-03-07');
INSERT INTO `yield_history` VALUES (108, '12346', 455.40, 0, '2026-03-07');
INSERT INTO `yield_history` VALUES (109, '12345', 369.40, 0, '2026-03-07');
INSERT INTO `yield_history` VALUES (110, '12349', 420.30, 0, '2026-03-06');
INSERT INTO `yield_history` VALUES (111, '12348', 161.10, 0, '2026-03-06');
INSERT INTO `yield_history` VALUES (112, '12347', 378.20, 0, '2026-03-06');
INSERT INTO `yield_history` VALUES (113, '12346', 435.20, 0, '2026-03-06');
INSERT INTO `yield_history` VALUES (114, '12345', 365.20, 0, '2026-03-06');
INSERT INTO `yield_history` VALUES (115, '12349', 121.60, 0, '2026-03-05');
INSERT INTO `yield_history` VALUES (116, '12348', 123.50, 0, '2026-03-05');
INSERT INTO `yield_history` VALUES (117, '12347', 352.40, 0, '2026-03-05');
INSERT INTO `yield_history` VALUES (118, '12346', 283.30, 0, '2026-03-05');
INSERT INTO `yield_history` VALUES (119, '12345', 111.10, 0, '2026-03-05');
INSERT INTO `yield_history` VALUES (120, '12349', 260.60, 0, '2026-03-04');
INSERT INTO `yield_history` VALUES (121, '12348', 252.30, 0, '2026-03-04');
INSERT INTO `yield_history` VALUES (122, '12347', 347.30, 0, '2026-03-04');
INSERT INTO `yield_history` VALUES (123, '12346', 227.60, 0, '2026-03-04');
INSERT INTO `yield_history` VALUES (124, '12345', 299.80, 0, '2026-03-04');
INSERT INTO `yield_history` VALUES (125, '12349', 347.30, 0, '2026-03-03');
INSERT INTO `yield_history` VALUES (126, '12348', 200.50, 0, '2026-03-03');
INSERT INTO `yield_history` VALUES (127, '12347', 183.10, 0, '2026-03-03');
INSERT INTO `yield_history` VALUES (128, '12346', 374.40, 0, '2026-03-03');
INSERT INTO `yield_history` VALUES (129, '12345', 165.50, 0, '2026-03-03');
INSERT INTO `yield_history` VALUES (130, '12349', 474.20, 0, '2026-03-02');
INSERT INTO `yield_history` VALUES (131, '12348', 220.50, 0, '2026-03-02');
INSERT INTO `yield_history` VALUES (132, '12347', 222.10, 1, '2026-03-02');
INSERT INTO `yield_history` VALUES (133, '12346', 134.50, 0, '2026-03-02');
INSERT INTO `yield_history` VALUES (134, '12345', 456.60, 0, '2026-03-02');
INSERT INTO `yield_history` VALUES (135, '12349', 164.90, 0, '2026-03-01');
INSERT INTO `yield_history` VALUES (136, '12348', 123.70, 0, '2026-03-01');
INSERT INTO `yield_history` VALUES (137, '12349', 367.00, 0, '2026-02-28');
INSERT INTO `yield_history` VALUES (138, '12348', 158.50, 1, '2026-02-28');
INSERT INTO `yield_history` VALUES (139, '12347', 409.40, 0, '2026-02-28');
INSERT INTO `yield_history` VALUES (140, '12346', 252.30, 0, '2026-02-28');
INSERT INTO `yield_history` VALUES (141, '12345', 208.10, 0, '2026-02-28');
INSERT INTO `yield_history` VALUES (142, '12349', 383.10, 0, '2026-02-27');
INSERT INTO `yield_history` VALUES (143, '12348', 106.10, 0, '2026-02-27');
INSERT INTO `yield_history` VALUES (144, '12347', 467.20, 1, '2026-02-27');
INSERT INTO `yield_history` VALUES (145, '12346', 222.00, 0, '2026-02-27');
INSERT INTO `yield_history` VALUES (146, '12345', 312.50, 0, '2026-02-27');
INSERT INTO `yield_history` VALUES (147, '12349', 240.20, 0, '2026-02-26');
INSERT INTO `yield_history` VALUES (148, '12348', 451.00, 0, '2026-02-26');
INSERT INTO `yield_history` VALUES (149, '12347', 306.50, 0, '2026-02-26');
INSERT INTO `yield_history` VALUES (150, '12346', 464.50, 0, '2026-02-26');
INSERT INTO `yield_history` VALUES (151, '12345', 367.40, 0, '2026-02-26');
INSERT INTO `yield_history` VALUES (152, '12349', 300.70, 1, '2026-02-25');
INSERT INTO `yield_history` VALUES (153, '12348', 306.10, 0, '2026-02-25');
INSERT INTO `yield_history` VALUES (154, '12347', 209.10, 0, '2026-02-25');
INSERT INTO `yield_history` VALUES (155, '12346', 317.90, 0, '2026-02-25');
INSERT INTO `yield_history` VALUES (156, '12345', 458.00, 0, '2026-02-25');

SET FOREIGN_KEY_CHECKS = 1;
