<template>
  <div class="bg-[#111226] rounded-lg border border-[#1d1f3d] p-5">
    <div class="text-gray-400 text-sm mb-3">{{ title }}</div>
    <div ref="chartEl" style="height: 280px; width: 100%;"></div>
  </div>
</template>

<script setup>
import { ref, onMounted, onBeforeUnmount, watch } from 'vue'
import * as echarts from 'echarts'

const props = defineProps({
  title: { type: String, default: '' },
  xData: { type: Array, default: () => [] },
  yData: { type: Array, default: () => [] },
  yLabel: { type: String, default: '' },
  highlightIndex: { type: Number, default: -1 }
})
const emit = defineEmits(['point-click'])

const chartEl = ref(null)
let chart = null
const resizeHandler = () => chart?.resize()

const buildOption = () => ({
  backgroundColor: 'transparent',
  tooltip: {
    trigger: 'axis',
    backgroundColor: 'rgba(17,18,38,0.9)',
    borderColor: '#1d1f3d',
    textStyle: { color: '#fff' }
  },
  grid: { left: 50, right: 20, top: 20, bottom: 30 },
  xAxis: {
    type: 'category',
    data: props.xData,
    axisLabel: { color: '#9ca3af' },
    axisLine: { lineStyle: { color: '#1d1f3d' } }
  },
  yAxis: {
    type: 'value',
    name: props.yLabel,
    nameTextStyle: { color: '#9ca3af' },
    axisLabel: { color: '#9ca3af' },
    splitLine: { lineStyle: { color: '#1d1f3d' } }
  },
  series: [{
    type: 'line',
    data: props.yData,
    smooth: true,
    lineStyle: { color: '#38bdf8', width: 2 },
    itemStyle: { color: '#38bdf8' },
    areaStyle: { color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
      { offset: 0, color: 'rgba(56,189,248,0.3)' },
      { offset: 1, color: 'rgba(56,189,248,0)' }
    ])},
    markPoint: props.highlightIndex >= 0 ? {
      data: [{ coord: [props.xData[props.highlightIndex], props.yData[props.highlightIndex]], symbol: 'circle', symbolSize: 12, itemStyle: { color: '#f59e0b' } }]
    } : undefined
  }]
})

onMounted(() => {
  chart = echarts.init(chartEl.value)
  chart.setOption(buildOption())
  chart.on('click', ({ dataIndex }) => emit('point-click', dataIndex))
  window.addEventListener('resize', resizeHandler)
})

onBeforeUnmount(() => {
  window.removeEventListener('resize', resizeHandler)
  chart?.dispose()
  chart = null
})

watch([() => props.xData, () => props.yData, () => props.highlightIndex], () => {
  chart?.setOption(buildOption(), { notMerge: false })
})
</script>
