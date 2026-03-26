package com.hhs.IntelligenceTeaGarden.service;

import com.hhs.IntelligenceTeaGarden.model.vo.AlarmVO;
import com.hhs.IntelligenceTeaGarden.model.vo.DeviceVO;
import com.hhs.IntelligenceTeaGarden.model.vo.MonitorStatsVO;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

public interface MonitorService {
    List<DeviceVO> getDevices(String gardenId, String view, String type, String alarmStatus);
    DeviceVO getDeviceById(String id);
    MonitorStatsVO getStats(String gardenId, String view);
    List<AlarmVO> getLatestAlarms(String gardenId, String since);
    void exportCsv(String gardenId, String view, String type, String alarmStatus, HttpServletResponse response);
    String doAction(String id, String action);
}
