package com.hhs.IntelligenceTeaGarden.model.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
 * 种植区信息表
 * @TableName plantingarea
 */
@TableName(value ="plantingarea")
@Data
public class Plantingarea implements Serializable {
    /**
     * 编号
     */
    @TableId(type = IdType.AUTO)
    private Long areaNo;

    /**
     * 面积
     */
    private Integer areaSize;

    /**
     * 状态
     */
    private String status;

    /**
     * 距离采摘天数
     */
    private Integer daysToPick;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}