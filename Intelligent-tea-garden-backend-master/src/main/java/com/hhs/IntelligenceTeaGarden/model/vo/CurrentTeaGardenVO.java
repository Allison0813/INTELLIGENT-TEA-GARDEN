package com.hhs.IntelligenceTeaGarden.model.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 用户查询视图类
 *
 * @author hhs
 * @date 2024/10/20 15:16
 */
@Data
public class CurrentTeaGardenVO implements Serializable {

    private static final long serialVersionUID = 6116148123298715778L;

    private Long Tno;

    private Long Devicecount;

}