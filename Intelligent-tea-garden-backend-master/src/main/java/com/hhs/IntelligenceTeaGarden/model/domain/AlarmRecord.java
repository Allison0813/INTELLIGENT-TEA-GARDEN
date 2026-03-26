package com.hhs.IntelligenceTeaGarden.model.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@TableName("alarm_record")
@Data
public class AlarmRecord implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String gardenId;
    private String deviceId;
    private String deviceName;
    private String message;
    private String level;
    private Integer isHandled;
    private Date alarmTime;
}
