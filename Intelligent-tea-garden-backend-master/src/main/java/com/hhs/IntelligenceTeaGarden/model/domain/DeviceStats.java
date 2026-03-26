package com.hhs.IntelligenceTeaGarden.model.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@TableName("device_stats")
@Data
public class DeviceStats implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String deviceId;
    private String label;
    private String value;
    private Integer isAlarm;
    private Date recordedAt;
}
