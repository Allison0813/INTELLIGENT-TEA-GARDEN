package com.hhs.IntelligenceTeaGarden.model.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 土壤温湿度表
 * @TableName iotdata
 */
@TableName(value ="iotdata")
@Data
public class Iotdata implements Serializable {
    /**
     * 茶园编号
     */
    @TableId
    private Long teaGardenNo;

    /**
     * 湿度（数值）
     */
    private Double moisture;

    /**
     * 温度（数值）
     */
    private Double temperature;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}