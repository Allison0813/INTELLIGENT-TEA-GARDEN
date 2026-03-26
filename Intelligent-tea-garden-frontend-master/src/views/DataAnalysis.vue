<template>
  <div class="min-h-screen bg-[#0a0b1a] text-white">
    <!-- Header -->
    <header class="flex items-center justify-between px-6 bg-[#111226] border-b border-[#1d1f3d]" style="height:60px;">
      <div class="flex items-center gap-3">
        <span class="text-xl font-bold font-[Electronic] text-sky-100">GreenLeaf 智慧茶园</span>
        <span class="text-gray-400 text-sm">/ 数据分析</span>
      </div>
      <div class="flex items-center gap-3">
        <el-select v-model="currentGarden" size="small" style="width:140px;" @change="val => { store.setFilter({ currentGarden: val }); onFilterChange() }">
          <el-option v-for="g in gardens" :key="g.value" :label="g.label" :value="g.value" />
        </el-select>
        <button @click="goBack" class="px-3 py-1 text-sm rounded border border-[#1d1f3d] text-gray-400 hover:border-blue-400 hover:text-blue-400 transition-all">返回大屏</button>
        <button @click="logout" class="px-3 py-1 text-sm rounded border border-red-800 text-red-400 hover:bg-red-900/30 transition-all">退出登录</button>
      </div>
    </header>

    <div class="flex" style="min-height: calc(100vh - 60px);">
      <!-- 侧边栏 -->
      <aside class="w-48 bg-[#111226] border-r border-[#1d1f3d] flex-shrink-0">
        <nav class="py-4">
          <a
            v-for="item in navItems"
            :key="item.path"
            @click="navigate(item.path)"
            :class="['flex items-center gap-2 px-4 py-3 text-sm cursor-pointer transition-all', item.path === '/data-analysis' ? 'text-blue-400 bg-blue-500/10 border-r-2 border-blue-400' : 'text-gray-400 hover:text-gray-200 hover:bg-white/5']"
          >
            <span>{{ item.icon }}</span>
            <span>{{ item.label }}</span>
          </a>
        </nav>
      </aside>

      <!-- 主内容区 -->
      <main class="flex-1 p-5 overflow-y-auto">
        <!-- 筛选栏 -->
        <FilterBar
          v-model:modelTimeMode="store.timeMode"
          v-model:modelMetric="store.metric"
          v-model:modelCustomRange="store.customRange"
          @change="onFilterChange"
          @export="handleExport"
        />

        <!-- 统计卡片 -->
        <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-4 mt-4">
          <StatCard title="平均值" :value="store.stats.avg" :unit="metricUnit" />
          <StatCard title="最大值" :value="store.stats.max" :unit="metricUnit" />
          <StatCard title="最小值" :value="store.stats.min" :unit="metricUnit" />
          <StatCard
            title="异常次数"
            :value="store.stats.abnormal"
            unit="次"
            :isAbnormal="store.stats.abnormal > 0"
            @click="filterAbnormal = true"
          />
        </div>

        <!-- 趋势图 -->
        <div class="mt-4">
          <TrendLineChart
            :title="chartTitle"
            :xData="store.trendData.xData"
            :yData="store.trendData.yData"
            :yLabel="metricUnit"
            :highlightIndex="highlightIndex"
            @point-click="onChartPointClick"
          />
        </div>

        <!-- 明细表格 -->
        <div class="mt-4">
          <DataDetailTable
            :data="store.detailData"
            :metricProp="metricProp"
            :metricLabel="metricLabel"
            :highlightIndex="highlightIndex"
            :filterAbnormal="filterAbnormal"
            @update:filterAbnormal="filterAbnormal = $event"
          />
        </div>
      </main>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useAnalysisStore } from '@/stores/analysis.js'
import FilterBar from '@/components/data/FilterBar.vue'
import StatCard from '@/components/data/StatCard.vue'
import TrendLineChart from '@/components/data/TrendLineChart.vue'
import DataDetailTable from '@/components/data/DataDetailTable.vue'
import { getAnalysisStats, getAnalysisTrend, getAnalysisDetail, exportAnalysisData } from '@/api/analysis.js'
import api from '@/api/data.js'

const router = useRouter()
const store = useAnalysisStore()
const filterAbnormal = ref(false)
const highlightIndex = ref(-1)
const currentGarden = ref(store.currentGarden)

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

const metricConfig = {
  soil: { label: '土壤湿度', unit: '%', prop: 'value' },
  irrigation: { label: '灌溉流量', unit: 'm³/h', prop: 'value' },
  yield: { label: '产量', unit: 'kg', prop: 'value' }
}

const metricUnit = computed(() => metricConfig[store.metric]?.unit || '')
const metricLabel = computed(() => metricConfig[store.metric]?.label || '')
const metricProp = computed(() => metricConfig[store.metric]?.prop || 'value')
const chartTitle = computed(() => {
  const timeLabel = store.timeMode === 'day' ? '近7天' : store.timeMode === 'month' ? '近30天' : '自定义时段'
  return `折线图：${timeLabel}${metricLabel.value}趋势`
})

// Mock data fallback when API unavailable — 已移除，改为错误提示
const loadData = async () => {
  const params = { garden: store.currentGarden, timeMode: store.timeMode, metric: store.metric, customRange: store.customRange }
  try {
    const [statsRes, trendRes, detailRes] = await Promise.all([
      getAnalysisStats(params),
      getAnalysisTrend(params),
      getAnalysisDetail(params)
    ])
    if (statsRes?.code === 0) store.setStats(statsRes.data)
    else store.setStats({ avg: '--', max: '--', min: '--', abnormal: 0 })

    if (trendRes?.code === 0) store.setTrend(trendRes.data)
    else store.setTrend({ xData: [], yData: [] })

    if (detailRes?.code === 0) store.setDetail(detailRes.data)
    else store.setDetail([])
  } catch (err) {
    console.error('加载分析数据失败:', err)
    store.setStats({ avg: '--', max: '--', min: '--', abnormal: 0 })
    store.setTrend({ xData: [], yData: [] })
    store.setDetail([])
  }
}

const onFilterChange = () => {
  filterAbnormal.value = false
  highlightIndex.value = -1
  loadData()
}

const onChartPointClick = (index) => {
  highlightIndex.value = index
}

const handleExport = async () => {
  try {
    const params = { garden: store.currentGarden, timeMode: store.timeMode, metric: store.metric }
    const blob = await exportAnalysisData(params)
    const url = URL.createObjectURL(blob)
    const a = document.createElement('a'); a.href = url; a.download = `数据分析_${store.metric}_${Date.now()}.csv`; a.click()
    URL.revokeObjectURL(url)
  } catch {
    console.warn('导出失败，接口未就绪')
  }
}

const navigate = (path) => router.push(path)
const goBack = () => router.push('/data')
const logout = () => router.push('/login')

onMounted(() => {
  loadGardens()
  loadData()
})
</script>
