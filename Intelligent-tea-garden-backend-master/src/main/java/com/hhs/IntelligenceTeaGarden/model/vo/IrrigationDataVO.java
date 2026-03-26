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
public class IrrigationDataVO  implements Serializable {

    private static final long serialVersionUID = -1366268375397594519L;

    private Integer IrrigationStatus;

    private Integer IrrigationArea;

    private Integer FlowRate;

    private Integer PipePressure;

}
