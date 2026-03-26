package com.hhs.IntelligenceTeaGarden.model.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@TableName("irrigation_history")
@Data
public class IrrigationHistory implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String gardenId;
    private BigDecimal flowRate;
    private BigDecimal pipePressure;
    private BigDecimal area;
    private Integer isAbnormal;
    private Date recordedAt;
}
