package com.hhs.IntelligenceTeaGarden.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hhs.IntelligenceTeaGarden.mapper.AlarmRecordMapper;
import com.hhs.IntelligenceTeaGarden.mapper.DeviceMapper;
import com.hhs.IntelligenceTeaGarden.mapper.DeviceStatsMapper;
import com.hhs.IntelligenceTeaGarden.model.domain.AlarmRecord;
import com.hhs.IntelligenceTeaGarden.model.domain.Device;
import com.hhs.IntelligenceTeaGarden.model.domain.DeviceStats;
import com.hhs.IntelligenceTeaGarden.model.vo.AlarmVO;
import com.hhs.IntelligenceTeaGarden.model.vo.DeviceVO;
import com.hhs.IntelligenceTeaGarden.model.vo.MonitorStatsVO;
import com.hhs.IntelligenceTeaGarden.service.MonitorService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MonitorServiceImpl implements MonitorService {

    @Resource
    private DeviceMapper deviceMapper;
    @Resource
    private DeviceStatsMapper deviceStatsMapper;
    @Resource
    private AlarmRecordMapper alarmRecordMapper;

    private static final SimpleDateFormat SDF = new SimpleDateFormat("yyyy-MM-dd HH:mm");

    @Override
    public List<DeviceVO> getDevices(String gardenId, String view, String type, String alarmStatus) {
        LambdaQueryWrapper<Device> qw = new LambdaQueryWrapper<Device>()
                .eq(Device::getGardenId, gardenId)
                .eq(Device::getViewType, view);
        if (StringUtils.isNotBlank(type)) qw.eq(Device::getType, type);
        if (StringUtils.isNotBlank(alarmStatus)) qw.eq(Device::getStatus, alarmStatus);
        return deviceMapper.selectList(qw).stream().map(this::toVO).collect(Collectors.toList());
    }

    @Override
    public DeviceVO getDeviceById(String id) {
        Device device = deviceMapper.selectById(id);
        return device == null ? null : toVO(device);
    }

    @Override
    public MonitorStatsVO getStats(String gardenId, String view) {
        MonitorStatsVO vo = new MonitorStatsVO();
        vo.setOnline(deviceMapper.selectCount(new LambdaQueryWrapper<Device>().eq(Device::getGardenId, gardenId).eq(Device::getViewType, view).eq(Device::getStatus, "online")));
        vo.setOffline(deviceMapper.selectCount(new LambdaQueryWrapper<Device>().eq(Device::getGardenId, gardenId).eq(Device::getViewType, view).eq(Device::getStatus, "offline")));
        vo.setAlarm(deviceMapper.selectCount(new LambdaQueryWrapper<Device>().eq(Device::getGardenId, gardenId).eq(Device::getViewType, view).eq(Device::getStatus, "alarm")));
        vo.setAbnormal(vo.getOffline() + vo.getAlarm());
        return vo;
    }

    @Override
    public List<AlarmVO> getLatestAlarms(String gardenId, String since) {
        LambdaQueryWrapper<AlarmRecord> qw = new LambdaQueryWrapper<AlarmRecord>()
                .eq(AlarmRecord::getGardenId, gardenId)
                .orderByDesc(AlarmRecord::getAlarmTime)
                .last("LIMIT 20");
        if (StringUtils.isNotBlank(since)) {
            qw.gt(AlarmRecord::getAlarmTime, since);
        }
        return alarmRecordMapper.selectList(qw).stream().map(r -> {
            AlarmVO vo = new AlarmVO();
            vo.setDeviceId(r.getDeviceId());
            vo.setDeviceName(r.getDeviceName());
            vo.setMessage(r.getMessage());
            vo.setLevel(r.getLevel());
            vo.setTime(SDF.format(r.getAlarmTime()));
            return vo;
        }).collect(Collectors.toList());
    }

    @Override
    public void exportCsv(String gardenId, String view, String type, String alarmStatus, HttpServletResponse response) {
        List<DeviceVO> devices = getDevices(gardenId, view, type, alarmStatus);
        response.setContentType("text/csv;charset=UTF-8");
        response.setHeader("Content-Disposition", "attachment;filename=devices.csv");
        try (PrintWriter writer = response.getWriter()) {
            writer.write('\uFEFF');
            writer.println("设备名称,类型,状态,当前值,更新时间");
            for (DeviceVO d : devices) {
                writer.printf("%s,%s,%s,%s,%s%n",
                        d.getName(), d.getTypeLabel(), d.getStatus(), d.getValue(), d.getUpdateTime());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String doAction(String id, String action) {
        // 实际项目中对接硬件/MQTT，此处返回操作结果
        return "操作 [" + action + "] 已发送至设备 " + id;
    }

    private DeviceVO toVO(Device d) {
        DeviceVO vo = new DeviceVO();
        vo.setId(d.getId());
        vo.setName(d.getName());
        vo.setIcon(d.getIcon());
        vo.setType(d.getType());
        vo.setTypeLabel(d.getTypeLabel());
        vo.setX(d.getPosX());
        vo.setY(d.getPosY());
        vo.setStatus(d.getStatus());
        vo.setValue(d.getCurrentValue());
        vo.setUpdateTime(d.getUpdateTime() != null ? SDF.format(d.getUpdateTime()) : null);

        // 查询实时数据项
        List<DeviceStats> statsList = deviceStatsMapper.selectList(
                new LambdaQueryWrapper<DeviceStats>().eq(DeviceStats::getDeviceId, d.getId())
                        .orderByDesc(DeviceStats::getRecordedAt).last("LIMIT 10"));
        List<DeviceVO.StatItem> stats = statsList.stream().map(s -> {
            DeviceVO.StatItem item = new DeviceVO.StatItem();
            item.setLabel(s.getLabel());
            item.setValue(s.getValue());
            item.setAlarm(s.getIsAlarm() != null && s.getIsAlarm() == 1);
            return item;
        }).collect(Collectors.toList());
        vo.setStats(stats);

        // 快捷操作
        if ("irrigation".equals(d.getType())) {
            vo.setOps(Arrays.asList("手动灌溉", "停止灌溉", "停止水泵", "停止施肥"));
        } else {
            vo.setOps(Arrays.asList("查看历史", "设置告警", "重启设备"));
        }
        return vo;
    }
}
