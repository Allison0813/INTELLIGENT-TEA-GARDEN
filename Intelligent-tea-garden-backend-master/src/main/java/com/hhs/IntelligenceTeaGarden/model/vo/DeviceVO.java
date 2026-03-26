package com.hhs.IntelligenceTeaGarden.model.vo;

import lombok.Data;
import java.util.List;

@Data
public class DeviceVO {
    private String id;
    private String name;
    private String icon;
    private String type;
    private String typeLabel;
    private Integer x;
    private Integer y;
    private String status;
    private String value;
    private String updateTime;
    private List<StatItem> stats;
    private List<String> ops;

    @Data
    public static class StatItem {
        private String label;
        private String value;
        private Boolean alarm;
    }
}
