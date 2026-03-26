package com.hhs.IntelligenceTeaGarden.model.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
 * 茶园表
 * @TableName teagarden
 */
@TableName(value ="teagarden")
@Data
public class Teagarden implements Serializable {
    /**
     * 茶园编号
     */
    @TableId(type = IdType.AUTO)
    private Long tno;

    /**
     * 茶园名称
     */
    private String tname;

    /**
     * 监测设备数量
     */
    private Long devicecount;

    /**
     * 面积
     */
    private Integer tsize;
    /**
     * 管理员
     */
    private String tmanager;

    /**
     * 年产量
     */
    private Long toutput;

    /**
     * 位置（经纬度）
     */
    private String tlocation;

    /**
     * 茶园水位
     */
    private Integer twaterlevel;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}