package com.hhs.IntelligenceTeaGarden.controller;

import com.hhs.IntelligenceTeaGarden.common.ResponseResult;
import com.hhs.IntelligenceTeaGarden.common.ResultUtils;
import com.hhs.IntelligenceTeaGarden.model.vo.AnalysisStatsVO;
import com.hhs.IntelligenceTeaGarden.model.vo.DetailItemVO;
import com.hhs.IntelligenceTeaGarden.model.vo.TrendVO;
import com.hhs.IntelligenceTeaGarden.service.AnalysisService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

@RestController
@RequestMapping("/analysis")
public class AnalysisController {

    @Resource
    private AnalysisService analysisService;

    @GetMapping("/stats")
    public ResponseResult<AnalysisStatsVO> getStats(
            @RequestParam String garden,
            @RequestParam String timeMode,
            @RequestParam String metric,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {
        return ResultUtils.success(analysisService.getStats(garden, timeMode, metric, startDate, endDate));
    }

    @GetMapping("/trend")
    public ResponseResult<TrendVO> getTrend(
            @RequestParam String garden,
            @RequestParam String timeMode,
            @RequestParam String metric,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {
        return ResultUtils.success(analysisService.getTrend(garden, timeMode, metric, startDate, endDate));
    }

    @GetMapping("/detail")
    public ResponseResult<List<DetailItemVO>> getDetail(
            @RequestParam String garden,
            @RequestParam String timeMode,
            @RequestParam String metric,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {
        return ResultUtils.success(analysisService.getDetail(garden, timeMode, metric, startDate, endDate));
    }

    @GetMapping("/export")
    public void exportCsv(
            @RequestParam String garden,
            @RequestParam String timeMode,
            @RequestParam String metric,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            HttpServletResponse response) {
        analysisService.exportCsv(garden, timeMode, metric, startDate, endDate, response);
    }
}
