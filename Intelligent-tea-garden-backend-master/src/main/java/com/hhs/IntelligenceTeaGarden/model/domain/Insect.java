package com.hhs.IntelligenceTeaGarden.model.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
 * 害虫表
 * @TableName insect
 */
@TableName(value ="insect")
@Data
public class Insect implements Serializable {
    /**
     * 害虫编号
     */
    @TableId(type = IdType.AUTO)
    private Long insectNo;

    /**
     * 害虫名称
     */
    private String insectName;

    /**
     * 数量
     */
    private Long quantity;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}