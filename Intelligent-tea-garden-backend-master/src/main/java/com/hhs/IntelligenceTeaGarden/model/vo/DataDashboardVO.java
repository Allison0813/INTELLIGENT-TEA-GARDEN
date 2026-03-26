package com.hhs.IntelligenceTeaGarden.model.vo;

import lombok.Data;

import java.util.List;

@Data
public class DataDashboardVO {
    private Long teagardenNo;
    private String teagardenName;
    private Long teagardenCount;
    private Long deviceCount;
    private Integer waterLevel;

    private SoilVO soil;
    private Object soilMoisture;
    private Object soilTemperature;
    private List<ProfitVO> incomeList;
    private List<InsectDataVO> insectList;
    private Long insectTotal;
    private IrrigationDataVO irrigation;
    private PlantAreaVO plantArea;
    private List<OutputDataVO> teagardenOutput;

    private String teaVariety;
    private String irrigationDurationText;
    private List<String> trendLabels;
    private List<Number> trendBarData;
    private List<Number> trendLineData;
    private List<RadarItem> radar;

    @Data
    public static class RadarItem {
        private String name;
        private Number value;
    }
}
