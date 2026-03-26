package com.hhs.IntelligenceTeaGarden.model.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@TableName("soil_history")
@Data
public class SoilHistory implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String gardenId;
    private BigDecimal moisture;
    private BigDecimal temperature;
    private BigDecimal nutrient;
    private Integer isAbnormal;
    private Date recordedAt;
}
