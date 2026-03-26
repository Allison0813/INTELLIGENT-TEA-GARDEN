package com.hhs.IntelligenceTeaGarden.IOT;

import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class SensorDataService {

    private Object soilTemperature;

    private Object soilMoisture;

}