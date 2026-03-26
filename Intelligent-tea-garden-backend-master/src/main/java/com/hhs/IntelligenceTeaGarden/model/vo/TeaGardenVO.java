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
public class TeaGardenVO implements Serializable {

    private static final long serialVersionUID = -4183189909430105346L;

    private String Tname;

    private Long Toutput;

}
