package com.hhs.IntelligenceTeaGarden.model.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
 * 土壤情况表
 * @TableName soilcondition
 */
@TableName(value ="soilcondition")
@Data
public class Soilcondition implements Serializable {
    /**
     * 茶园编号
     */
    @TableId
    private Long teaGardenNo;

    /**
     * 水分（数值）
     */
    private Integer moisture;

    /**
     * 养分（数值）
     */
    private Integer nutrient;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}