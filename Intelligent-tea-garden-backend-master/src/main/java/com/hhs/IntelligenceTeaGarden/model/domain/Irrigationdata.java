package com.hhs.IntelligenceTeaGarden.model.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 灌溉数据表
 * @TableName irrigationdata
 */
@TableName(value ="irrigationdata")
@Data
public class Irrigationdata implements Serializable {
    /**
     * 种植区编号
     */
    @TableId
    private Long areaNo;

    /**
     * 当前灌溉状态（返回0/1，1为正在进行，0为空闲）
     */
    private Integer irrigationStatus;

    /**
     * 当前灌溉面积：返回数值
     */
    private Integer irrigationArea;

    /**
     * 当前流量：返回数值
     */
    private Integer flowRate;

    /**
     * 当前管道压力：返回数值
     */
    private Integer pipePressure;

    /**
     * 灌溉时长：返回数值
     */
    private Integer irrigationDuration;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}