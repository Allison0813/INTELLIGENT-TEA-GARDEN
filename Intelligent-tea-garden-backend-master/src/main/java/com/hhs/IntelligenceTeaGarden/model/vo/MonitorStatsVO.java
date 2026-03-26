package com.hhs.IntelligenceTeaGarden.model.vo;

import lombok.Data;

@Data
public class MonitorStatsVO {
    private long online;
    private long offline;
    private long alarm;
    private long abnormal;
}
