package com.hhs.IntelligenceTeaGarden.model.vo;

import lombok.Data;

@Data
public class AnalysisStatsVO {
    private String avg;
    private Double max;
    private Double min;
    private long abnormal;
}
