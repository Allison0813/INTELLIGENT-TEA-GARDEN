package com.hhs.IntelligenceTeaGarden.controller;

import com.hhs.IntelligenceTeaGarden.IOT.SensorDataService;
import com.hhs.IntelligenceTeaGarden.common.ResponseResult;
import com.hhs.IntelligenceTeaGarden.common.ResultUtils;
import com.hhs.IntelligenceTeaGarden.model.domain.User;
import com.hhs.IntelligenceTeaGarden.model.vo.SoilMoistureVO;
import com.hhs.IntelligenceTeaGarden.model.vo.SoilTemperatureVO;
import com.hhs.IntelligenceTeaGarden.service.UserService;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * 物联网平台接口-温湿度传感器接口
 *
 * @author hhs
 */
@RestController
@RequestMapping("/iot")
public class IotController {

    @Resource
    private UserService userService;

    @Resource
    private SensorDataService sensorDataService;

    /**
     * 查询土壤温度
     *
     * @param request 请求体
     * @return 土壤温度
     */
    @ApiOperation(value = "", notes = "查询土壤温度")
    @GetMapping("/SoilTemperature")
    public ResponseResult<SoilTemperatureVO> SoilTemperature() {
        SoilTemperatureVO soilTemperatureVO=new SoilTemperatureVO();
        soilTemperatureVO.setSoilTemperature(sensorDataService.getSoilTemperature());
        return ResultUtils.success(soilTemperatureVO);
    }

    /**
     * 查询土壤湿度
     *
     * @param request 请求体
     * @return 土壤湿度
     */
    @ApiOperation(value = "", notes = "查询土壤湿度")
    @GetMapping("/SoilMoisture")
    public ResponseResult<SoilMoistureVO> SoilMoisture() {
        SoilMoistureVO soilMoistureVO=new SoilMoistureVO();
        soilMoistureVO.setSoilMoisture(sensorDataService.getSoilMoisture());
        return ResultUtils.success(soilMoistureVO);
    }
}
