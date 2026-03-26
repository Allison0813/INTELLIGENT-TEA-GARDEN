package com.hhs.IntelligenceTeaGarden.model.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * 用户查询视图类
 *
 * @author hhs
 * @date 2024/10/20 15:16
 */
@Data
public class PlantAreaVO  implements Serializable {

    private static final long serialVersionUID = -1087269800867273384L;

    private Long AreaNo;

    private Integer AreaSize;

    private String Status;

    private Integer DaysToPick;

}
