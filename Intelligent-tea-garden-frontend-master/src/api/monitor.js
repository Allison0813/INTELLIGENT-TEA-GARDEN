// 实时监控页面使用的API
import request from './request'

// 获取设备列表
export const getMonitorDevices = (gardenId, view, type, alarmStatus) => {
  return request.get({
    url: '/api/monitor/devices',
    params: { gardenId, view, type, alarmStatus }
  })
}

// 获取单个设备详情
export const getMonitorDevice = (id) => {
  return request.get({
    url: `/api/monitor/device/${id}`
  })
}

// 获取设备状态统计
export const getMonitorStats = (gardenId, view) => {
  return request.get({
    url: '/api/monitor/stats',
    params: { gardenId, view }
  })
}

// 获取最新告警
export const getLatestAlarms = (gardenId, since) => {
  return request.get({
    url: '/api/monitor/alarms/latest',
    params: { gardenId, since }
  })
}

// 导出设备数据CSV
export const exportMonitorCsv = (gardenId, view, type, alarmStatus) => {
  return request.get({
    url: '/api/monitor/export',
    params: { gardenId, view, type, alarmStatus },
    responseType: 'blob'
  })
}

// 发送设备操作指令
export const sendDeviceAction = (id, action) => {
  return request.post({
    url: `/api/monitor/device/${id}/action`,
    data: { action }
  })
}
