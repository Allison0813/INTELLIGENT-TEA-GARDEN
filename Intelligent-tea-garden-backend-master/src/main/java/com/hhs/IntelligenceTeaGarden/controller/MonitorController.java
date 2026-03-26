package com.hhs.IntelligenceTeaGarden.controller;

import com.hhs.IntelligenceTeaGarden.common.ResponseResult;
import com.hhs.IntelligenceTeaGarden.common.ResultUtils;
import com.hhs.IntelligenceTeaGarden.model.vo.AlarmVO;
import com.hhs.IntelligenceTeaGarden.model.vo.DeviceVO;
import com.hhs.IntelligenceTeaGarden.model.vo.MonitorStatsVO;
import com.hhs.IntelligenceTeaGarden.service.MonitorService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/monitor")
public class MonitorController {

    @Resource
    private MonitorService monitorService;

    @GetMapping("/devices")
    public ResponseResult<List<DeviceVO>> getDevices(
            @RequestParam String gardenId,
            @RequestParam String view,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String alarmStatus) {
        return ResultUtils.success(monitorService.getDevices(gardenId, view, type, alarmStatus));
    }

    @GetMapping("/device/{id}")
    public ResponseResult<DeviceVO> getDevice(@PathVariable String id) {
        return ResultUtils.success(monitorService.getDeviceById(id));
    }

    @GetMapping("/stats")
    public ResponseResult<MonitorStatsVO> getStats(
            @RequestParam String gardenId,
            @RequestParam String view) {
        return ResultUtils.success(monitorService.getStats(gardenId, view));
    }

    @GetMapping("/alarms/latest")
    public ResponseResult<List<AlarmVO>> getLatestAlarms(
            @RequestParam String gardenId,
            @RequestParam(required = false) String since) {
        return ResultUtils.success(monitorService.getLatestAlarms(gardenId, since));
    }

    @GetMapping("/export")
    public void exportCsv(
            @RequestParam String gardenId,
            @RequestParam String view,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String alarmStatus,
            HttpServletResponse response) {
        monitorService.exportCsv(gardenId, view, type, alarmStatus, response);
    }

    @PostMapping("/device/{id}/action")
    public ResponseResult<String> doAction(
            @PathVariable String id,
            @RequestBody Map<String, String> body) {
        return ResultUtils.success(monitorService.doAction(id, body.get("action")));
    }
}
