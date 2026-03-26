package com.hhs.IntelligenceTeaGarden.model.vo;

import lombok.Data;

@Data
public class AlarmVO {
    private String deviceId;
    private String deviceName;
    private String message;
    private String level;
    private String time;
}
