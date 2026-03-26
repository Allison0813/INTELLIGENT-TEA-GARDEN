package com.hhs.IntelligenceTeaGarden.service;

import com.hhs.IntelligenceTeaGarden.model.vo.AnalysisStatsVO;
import com.hhs.IntelligenceTeaGarden.model.vo.DetailItemVO;
import com.hhs.IntelligenceTeaGarden.model.vo.TrendVO;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

public interface AnalysisService {
    AnalysisStatsVO getStats(String garden, String timeMode, String metric, String startDate, String endDate);
    TrendVO getTrend(String garden, String timeMode, String metric, String startDate, String endDate);
    List<DetailItemVO> getDetail(String garden, String timeMode, String metric, String startDate, String endDate);
    void exportCsv(String garden, String timeMode, String metric, String startDate, String endDate, HttpServletResponse response);
}
