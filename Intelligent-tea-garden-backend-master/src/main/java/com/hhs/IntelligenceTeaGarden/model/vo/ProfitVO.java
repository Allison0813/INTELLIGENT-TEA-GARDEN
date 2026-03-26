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
public class ProfitVO implements Serializable {

    private static final long serialVersionUID = 1361291225912831950L;

    private String IncomeName;

    private Long Profit;
}