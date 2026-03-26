package com.hhs.IntelligenceTeaGarden.controller;

import com.hhs.IntelligenceTeaGarden.common.ResponseResult;
import com.hhs.IntelligenceTeaGarden.common.ResultUtils;
import com.hhs.IntelligenceTeaGarden.model.vo.DataDashboardVO;
import com.hhs.IntelligenceTeaGarden.service.DataDashboardService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/dashboard")
public class DataDashboardController {

    @Resource
    private DataDashboardService dataDashboardService;

    @GetMapping("/overview")
    public ResponseResult<DataDashboardVO> overview(
            @RequestParam Long teagardenNo,
            @RequestParam Long areaNo) {
        return ResultUtils.success(dataDashboardService.getDashboard(teagardenNo, areaNo));
    }
}
