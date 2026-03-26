<template>
  <div class="min-h-screen bg-[#0a0b1a] text-white flex flex-col">
    <!-- Header -->
    <header class="flex items-center justify-between px-6 bg-[#111226] border-b border-[#1d1f3d] flex-shrink-0" style="height:60px;">
      <div class="flex items-center gap-3">
        <span class="text-xl font-bold font-[Electronic] text-sky-100">GreenLeaf 智慧茶园</span>
        <span class="text-gray-400 text-sm">/ 实时监控</span>
      </div>
      <div class="flex items-center gap-3">
        <el-select v-model="currentGarden" size="small" style="width:140px;">
          <el-option v-for="g in gardens" :key="g.value" :label="g.label" :value="g.value" />
        </el-select>
        <button @click="router.push('/data-analysis')" class="px-3 py-1 text-sm rounded border border-[#1d1f3d] text-gray-400 hover:border-blue-400 hover:text-blue-400 transition-all">数据分析</button>
        <button @click="router.push('/login')" class="px-3 py-1 text-sm rounded border border-red-800 text-red-400 hover:bg-red-900/30 transition-all">退出登录</button>
      </div>
    </header>

    <div class="flex flex-1 overflow-hidden">
      <!-- 侧边栏 -->
      <aside class="w-48 bg-[#111226] border-r border-[#1d1f3d] flex-shrink-0">
        <nav class="py-4">
          <a
            v-for="item in navItems" :key="item.path"
            @click="router.push(item.path)"
            :class="['flex items-center gap-2 px-4 py-3 text-sm cursor-pointer transition-all', item.path === '/monitor' ? 'text-blue-400 bg-blue-500/10 border-r-2 border-blue-400' : 'text-gray-400 hover:text-gray-200 hover:bg-white/5']"
          >
            <span>{{ item.icon }}</span><span>{{ item.label }}</span>
          </a>
        </nav>
      </aside>

      <!-- 主内容区 -->
      <main class="flex-1 flex flex-col overflow-hidden">
        <!-- 顶部操作栏 -->
        <div class="flex items-center justify-between gap-3 px-4 py-2 bg-[#111226] border-b border-[#1d1f3d] flex-shrink-0">
          <!-- 视角切换 tab -->
          <div class="flex gap-1">
            <button
              v-for="v in views" :key="v.id"
              @click="currentView = v.id"
              :class="['px-4 py-1.5 text-sm rounded border transition-all', currentView === v.id ? 'bg-blue-500 border-blue-500 text-white' : 'border-[#1d1f3d] text-gray-400 hover:border-blue-400 hover:text-blue-400']"
            >{{ v.label }}</button>
          </div>
          <!-- 右侧操作 -->
          <div class="flex items-center gap-2">
            <!-- 设备类型筛选 -->
            <el-select v-model="deviceFilter" size="small" style="width:120px;" placeholder="设备类型">
              <el-option label="全部设备" value=""/>
              <el-option label="传感器" value="sensor"/>
              <el-option label="灌溉设备" value="irrigation"/>
              <el-option label="监测站" value="station"/>
            </el-select>
            <!-- 告警筛选 -->
            <el-select v-model="alarmFilter" size="small" style="width:110px;" placeholder="告警级别">
              <el-option label="全部状态" value=""/>
              <el-option label="仅告警" value="alarm"/>
              <el-option label="仅离线" value="offline"/>
            </el-select>
            <!-- 标签显隐 -->
            <button
              @click="showLabels = !showLabels"
              :class="['px-3 py-1 text-sm rounded border transition-all', showLabels ? 'bg-blue-500/20 border-blue-500 text-blue-400' : 'border-[#1d1f3d] text-gray-400']"
            >{{ showLabels ? '隐藏标签' : '显示标签' }}</button>
            <!-- 导出 -->
            <button @click="handleExport" class="px-3 py-1 text-sm rounded bg-blue-500 hover:bg-blue-600 text-white transition-all">导出数据</button>
          </div>
        </div>

        <!-- 地图区 + 右侧面板 -->
        <div class="flex flex-1 overflow-hidden">
          <!-- 地图 -->
          <div class="flex-1 relative overflow-hidden">
            <TeaGardenMap
              v-if="currentView === 'panorama'"
              :devices="filteredDevices"
              :showLabels="showLabels"
              :zoom="mapZoom"
              @device-click="openDetail"
              @device-hover="hoveredDevice = $event"
              @update:zoom="mapZoom = $event"
            />
            <IrrigationMap
              v-else
              :devices="filteredDevices"
              :showLabels="showLabels"
              :zoom="mapZoom"
              :infraData="infraData"
              @device-click="openDetail"
              @device-hover="hoveredDevice = $event"
              @update:zoom="mapZoom = $event"
            />

            <!-- Hover tooltip -->
            <transition name="fade">
              <div
                v-if="hoveredDevice"
                class="absolute top-4 left-4 bg-[#111226] border border-[#1d1f3d] rounded-lg px-4 py-3 pointer-events-none"
                style="min-width:160px;"
              >
                <div class="text-xs text-gray-400 mb-1">{{ hoveredDevice.name }}</div>
                <div :class="['text-lg font-bold font-mono', hoveredDevice.status === 'alarm' ? 'text-red-400' : 'text-blue-400']">{{ hoveredDevice.value }}</div>
                <div class="flex items-center gap-1 mt-1">
                  <span :class="['w-2 h-2 rounded-full', hoveredDevice.status === 'alarm' ? 'bg-red-400' : hoveredDevice.status === 'offline' ? 'bg-gray-500' : 'bg-green-400']"></span>
                  <span class="text-xs text-gray-400">{{ statusLabel(hoveredDevice.status) }}</span>
                </div>
              </div>
            </transition>

            <!-- 新告警 toast -->
            <transition name="slide-down">
              <div v-if="newAlarmToast" class="absolute top-4 left-1/2 -translate-x-1/2 bg-red-900/80 border border-red-500 rounded-lg px-5 py-2 text-sm text-red-300 flex items-center gap-2">
                <span class="w-2 h-2 rounded-full bg-red-400 animate-pulse"></span>
                {{ newAlarmToast }}
              </div>
            </transition>
          </div>

          <!-- 设备详情侧边面板 -->
          <transition name="slide-right">
            <div v-if="detailDevice" class="w-72 bg-[#111226] border-l border-[#1d1f3d] flex flex-col overflow-y-auto flex-shrink-0">
              <div class="flex items-center justify-between px-4 py-3 border-b border-[#1d1f3d]">
                <span class="font-bold text-sky-100">设备详情</span>
                <button @click="detailDevice = null" class="text-gray-400 hover:text-white text-lg leading-none">×</button>
              </div>
              <div class="p-4 flex flex-col gap-4">
                <!-- 基础信息 -->
                <div class="bg-[#0a0b1a] rounded-lg p-3 border border-[#1d1f3d]">
                  <div class="text-xs text-gray-400 mb-2">基础信息</div>
                  <div class="grid grid-cols-2 gap-y-2 text-sm">
                    <span class="text-gray-400">名称</span><span class="text-white">{{ detailDevice.name }}</span>
                    <span class="text-gray-400">类型</span><span class="text-white">{{ detailDevice.typeLabel }}</span>
                    <span class="text-gray-400">状态</span>
                    <span :class="detailDevice.status === 'alarm' ? 'text-red-400' : detailDevice.status === 'offline' ? 'text-gray-400' : 'text-green-400'">
                      {{ statusLabel(detailDevice.status) }}
                    </span>
                    <span class="text-gray-400">更新时间</span><span class="text-white text-xs">{{ detailDevice.updateTime }}</span>
                  </div>
                </div>
                <!-- 实时数据卡片 -->
                <div class="bg-[#0a0b1a] rounded-lg p-3 border border-[#1d1f3d]">
                  <div class="text-xs text-gray-400 mb-2">实时数据</div>
                  <div class="grid grid-cols-3 gap-2">
                    <div v-for="s in detailDevice.stats" :key="s.label" class="bg-[#111226] rounded p-2 text-center">
                      <div class="text-xs text-gray-400">{{ s.label }}</div>
                      <div :class="['text-base font-bold font-mono mt-1', s.alarm ? 'text-red-400' : 'text-blue-400']">{{ s.value }}</div>
                    </div>
                  </div>
                </div>
                <!-- 快捷操作 -->
                <div class="bg-[#0a0b1a] rounded-lg p-3 border border-[#1d1f3d]">
                  <div class="text-xs text-gray-400 mb-2">快捷操作</div>
                  <div class="flex flex-wrap gap-2">
                    <button
                      v-for="op in detailDevice.ops" :key="op"
                      class="px-3 py-1 text-xs rounded border border-[#1d1f3d] text-gray-300 hover:border-blue-400 hover:text-blue-400 transition-all"
                    >{{ op }}</button>
                  </div>
                </div>
              </div>
            </div>
          </transition>
        </div>

        <!-- 底部状态栏 -->
        <div class="flex gap-3 px-4 py-2 bg-[#111226] border-t border-[#1d1f3d] flex-shrink-0">
          <div
            v-for="s in statusCards" :key="s.label"
            @click="s.onClick && s.onClick()"
            :class="['flex items-center gap-3 bg-[#0a0b1a] rounded-lg px-4 py-2 border flex-1', s.alarm ? 'border-red-800 cursor-pointer hover:border-red-500' : 'border-[#1d1f3d]']"
          >
            <div class="text-xs text-gray-400">{{ s.label }}</div>
            <div :class="['text-xl font-bold font-mono', s.alarm ? 'text-red-400' : 'text-blue-400']">{{ s.value }}</div>
          </div>
        </div>
      </main>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, watch, onMounted, onBeforeUnmount } from 'vue'
import { useRouter } from 'vue-router'
import TeaGardenMap from '@/components/monitor/TeaGardenMap.vue'
import IrrigationMap from '@/components/monitor/IrrigationMap.vue'
import { getMonitorDevices, getMonitorStats, getLatestAlarms } from '@/api/monitor.js'
import api from '@/api/data.js'

const router = useRouter()
const currentView = ref('panorama')
const showLabels = ref(true)
const mapZoom = ref(1)
const hoveredDevice = ref(null)
const detailDevice = ref(null)
const deviceFilter = ref('')
const alarmFilter = ref('')
const newAlarmToast = ref('')
const currentGarden = ref('12345')

// 茶园列表（从后端获取）
const gardens = ref([])
const loadGardens = async () => {
  try {
    const res = await api.listTeagardensApi()
    if (res?.code === 0 && res.data) {
      gardens.value = res.data.map(g => ({
        label: g.tname || `茶园 ${g.tno}`,
        value: String(g.tno)
      }))
      if (gardens.value.length > 0 && !gardens.value.find(g => g.value === currentGarden.value)) {
        currentGarden.value = gardens.value[0].value
      }
    }
  } catch (err) {
    console.error('加载茶园列表失败:', err)
    gardens.value = [{ label: '茶园 12345', value: '12345' }]
  }
}
const navItems = [
  { label: '实时监控', path: '/monitor', icon: '📡' },
  { label: '数据分析', path: '/data-analysis', icon: '📊' }
]
const views = [
  { id: 'panorama', label: '茶园全景视角' },
  { id: 'irrigation', label: '灌溉水肥视角' }
]

// 将前端茶园编号映射为后端 gardenId（如 12345 -> G001）
const mapGardenId = (tno) => 'G' + String(Number(tno) - 12344).padStart(3, '0')

// 将后端 view_type 映射为前端视角名称
const viewTypeMap = { panorama: 'sensor', irrigation: 'actuator' }

// 设备列表（从后端获取）
const sensorDevices = ref([])
const actuatorDevices = ref([])

const currentDevices = computed(() => currentView.value === 'panorama' ? sensorDevices.value : actuatorDevices.value)

const filteredDevices = computed(() => {
  return currentDevices.value.filter(d => {
    if (deviceFilter.value && d.type !== deviceFilter.value) return false
    if (alarmFilter.value && d.status !== alarmFilter.value) return false
    return true
  })
})

// 状态统计（从后端获取）
const statsData = ref({ online: 0, offline: 0, alarm: 0, abnormal: 0 })

// 灌溉视角基础设施数据（水塔、水泵、水肥罐）
const infraData = ref({
  waterTower: '--',
  pumpStatus: '--',
  tankA: '--',
  tankB: '--'
})

const statusCards = computed(() => [
  { label: '在线设备', value: statsData.value.online, alarm: false },
  { label: '离线设备', value: statsData.value.offline, alarm: false },
  { label: '今日告警', value: statsData.value.alarm, alarm: statsData.value.alarm > 0, onClick: () => { alarmFilter.value = 'alarm' } },
  { label: '异常监测点', value: statsData.value.abnormal, alarm: statsData.value.abnormal > 0 }
])

const statusLabel = (s) => s === 'alarm' || s === 'fault' ? '告警' : s === 'offline' ? '离线' : '在线'

const openDetail = (device) => { detailDevice.value = device }

// 从后端加载设备列表
const loadDevices = async () => {
  const gardenId = mapGardenId(currentGarden.value)
  try {
    const [sensorRes, actuatorRes] = await Promise.all([
      getMonitorDevices(gardenId, 'sensor', '', ''),
      getMonitorDevices(gardenId, 'actuator', '', '')
    ])
    if (sensorRes?.code === 0) sensorDevices.value = sensorRes.data || []
    if (actuatorRes?.code === 0) actuatorDevices.value = actuatorRes.data || []
  } catch (err) {
    console.error('加载设备列表失败:', err)
  }
}

// 从后端加载状态统计
const loadStats = async () => {
  const gardenId = mapGardenId(currentGarden.value)
  const viewType = viewTypeMap[currentView.value] || 'sensor'
  try {
    const res = await getMonitorStats(gardenId, viewType)
    if (res?.code === 0 && res.data) {
      statsData.value = res.data
    }
  } catch (err) {
    console.error('加载状态统计失败:', err)
  }
}

// 从后端加载最新告警并显示 toast
const loadLatestAlarm = async () => {
  const gardenId = mapGardenId(currentGarden.value)
  try {
    const res = await getLatestAlarms(gardenId)
    if (res?.code === 0 && res.data && res.data.length > 0) {
      const latest = res.data[0]
      if (!latest.isHandled) {
        newAlarmToast.value = `${latest.deviceName}: ${latest.message}`
        setTimeout(() => { newAlarmToast.value = '' }, 5000)
      }
    }
  } catch (err) {
    console.error('加载告警失败:', err)
  }
}

// 从后端加载灌溉基础设施数据（水塔水位、水泵状态、水肥罐液位）
const loadInfraData = async () => {
  try {
    // 使用茶园水位 API 获取水塔水位
    const waterRes = await api.getWaterLevelApi(currentGarden.value)
    if (waterRes?.code === 0 && waterRes.data !== null && waterRes.data !== undefined) {
      infraData.value.waterTower = waterRes.data + '%'
    }

    // 使用灌溉数据 API 获取水泵状态（根据灌溉状态推断）
    const irrigRes = await api.irrigationdataApi('1')
    if (irrigRes?.code === 0 && irrigRes.data) {
      infraData.value.pumpStatus = irrigRes.data.irrigationStatus === 1 ? '运行' : '停止'
      // 根据管道压力和流量推算水肥罐液位
      const pressure = irrigRes.data.pipePressure || 0
      const flowRate = irrigRes.data.flowRate || 0
      infraData.value.tankA = Math.min(100, Math.max(0, Math.round(70 + pressure * 0.5))) + '%'
      infraData.value.tankB = Math.min(100, Math.max(0, Math.round(50 + flowRate * 0.3))) + '%'
    }
  } catch (err) {
    console.error('加载基础设施数据失败:', err)
  }
}

// 加载所有数据
const loadAll = async () => {
  await loadDevices()
  await loadStats()
  await loadLatestAlarm()
  await loadInfraData()
}

// 当切换茶园或视角时重新加载
watch(currentGarden, () => {
  detailDevice.value = null
  loadAll()
})
watch(currentView, () => {
  detailDevice.value = null
  loadStats()
})

const handleExport = () => {
  const rows = [['设备名称', '类型', '状态', '当前值', '更新时间']]
  filteredDevices.value.forEach(d => rows.push([d.name, d.typeLabel, statusLabel(d.status), d.value, d.updateTime]))
  const csv = rows.map(r => r.join(',')).join('\n')
  const blob = new Blob(['\uFEFF' + csv], { type: 'text/csv;charset=utf-8' })
  const url = URL.createObjectURL(blob)
  const a = document.createElement('a'); a.href = url; a.download = `实时监控_${currentView.value}_${Date.now()}.csv`; a.click()
  URL.revokeObjectURL(url)
}

// 定时轮询刷新设备数据（每30秒）
let pollTimer = null
onMounted(() => {
  loadGardens()
  loadAll()
  pollTimer = setInterval(loadAll, 30000)
})
onBeforeUnmount(() => {
  if (pollTimer) clearInterval(pollTimer)
})
</script>

<style scoped>
.fade-enter-active, .fade-leave-active { transition: opacity 0.2s; }
.fade-enter-from, .fade-leave-to { opacity: 0; }
.slide-right-enter-active, .slide-right-leave-active { transition: transform 0.25s ease, opacity 0.25s; }
.slide-right-enter-from, .slide-right-leave-to { transform: translateX(100%); opacity: 0; }
.slide-down-enter-active, .slide-down-leave-active { transition: transform 0.2s ease, opacity 0.2s; }
.slide-down-enter-from, .slide-down-leave-to { transform: translateX(-50%) translateY(-20px); opacity: 0; }
</style>
