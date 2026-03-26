import { defineStore } from 'pinia'
import { ref } from 'vue'

export const useAnalysisStore = defineStore('analysis', () => {
  const currentGarden = ref('12345')
  const timeMode = ref('day')
  const metric = ref('soil')
  const customRange = ref([])

  const stats = ref({ avg: '--', max: '--', min: '--', abnormal: 0 })
  const trendData = ref({ xData: [], yData: [] })
  const detailData = ref([])

  const setFilter = (filter) => {
    if (filter.timeMode !== undefined) timeMode.value = filter.timeMode
    if (filter.metric !== undefined) metric.value = filter.metric
    if (filter.customRange !== undefined) customRange.value = filter.customRange
    if (filter.currentGarden !== undefined) currentGarden.value = filter.currentGarden
  }

  const setStats = (data) => { stats.value = data }
  const setTrend = (data) => {
    trendData.value = {
      xData: data.xData || data.xdata || [],
      yData: data.yData || data.ydata || []
    }
  }
  const setDetail = (data) => { detailData.value = data }

  return { currentGarden, timeMode, metric, customRange, stats, trendData, detailData, setFilter, setStats, setTrend, setDetail }
})
