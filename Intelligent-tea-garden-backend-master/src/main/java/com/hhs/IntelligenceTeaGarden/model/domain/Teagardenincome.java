package com.hhs.IntelligenceTeaGarden.model.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
 * 茶园收益表
 * @TableName teagardenincome
 */
@TableName(value ="teagardenincome")
@Data
public class Teagardenincome implements Serializable {
    /**
     * 茶园编号
     */
    @TableId
    private Long teaGardenNo;

    /**
     * 收益名称
     */
    private String incomeName;

    /**
     * 对应利润
     */
    private Integer profit;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}