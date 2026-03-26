package com.hhs.IntelligenceTeaGarden.model.vo;

import lombok.Data;
import java.util.List;

@Data
public class TrendVO {
    private List<String> xData;
    private List<Double> yData;
}
