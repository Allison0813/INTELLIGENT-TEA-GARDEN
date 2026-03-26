package com.hhs.IntelligenceTeaGarden.model.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 用户查询视图类
 *
 * @author hhs
 * @date 2024/10/20 15:16
 */
@Data
public class InsectVO implements Serializable {

    private static final long serialVersionUID = -8007274652778207273L;

    private String InsectName;

    private Long Quantity;
}