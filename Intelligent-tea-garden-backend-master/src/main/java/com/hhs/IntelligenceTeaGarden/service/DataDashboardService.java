package com.hhs.IntelligenceTeaGarden.service;

import com.hhs.IntelligenceTeaGarden.model.vo.DataDashboardVO;

public interface DataDashboardService {
    DataDashboardVO getDashboard(Long teagardenNo, Long areaNo);
}
