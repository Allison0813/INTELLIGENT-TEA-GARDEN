<template>
  <div class="flex flex-wrap items-center justify-between gap-3 p-4 bg-[#111226] rounded-lg border border-[#1d1f3d]">
    <!-- 左侧筛选区 -->
    <div class="flex flex-wrap items-center gap-3">
      <!-- 时间筛选 -->
      <div class="flex items-center gap-2">
        <span class="text-gray-400 text-sm whitespace-nowrap">时间范围</span>
        <div class="flex gap-1">
          <button
            v-for="t in timeOptions"
            :key="t.value"
            @click="selectTime(t.value)"
            :class="['px-3 py-1 text-sm rounded border transition-all', timeMode === t.value ? 'bg-blue-500 border-blue-500 text-white' : 'border-[#1d1f3d] text-gray-400 hover:border-blue-400 hover:text-blue-400']"
          >{{ t.label }}</button>
        </div>
        <el-date-picker
          v-if="timeMode === 'custom'"
          v-model="customRange"
          type="daterange"
          range-separator="至"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          size="small"
          @change="onCustomRangeChange"
          style="width: 240px;"
        />
      </div>
      <!-- 指标筛选 -->
      <div class="flex items-center gap-2">
        <span class="text-gray-400 text-sm whitespace-nowrap">指标</span>
        <div class="flex gap-1">
          <button
            v-for="m in metricOptions"
            :key="m.value"
            @click="selectMetric(m.value)"
            :class="['px-3 py-1 text-sm rounded border transition-all', metric === m.value ? 'bg-cyan-500 border-cyan-500 text-white' : 'border-[#1d1f3d] text-gray-400 hover:border-cyan-400 hover:text-cyan-400']"
          >{{ m.label }}</button>
        </div>
      </div>
    </div>
    <!-- 右侧操作区 -->
    <button
      @click="$emit('export')"
      class="px-4 py-2 text-sm rounded bg-blue-500 hover:bg-blue-600 text-white transition-all whitespace-nowrap"
    >导出数据</button>
  </div>
</template>

<script setup>
import { ref, watch } from 'vue'

const props = defineProps({
  modelTimeMode: { type: String, default: 'day' },
  modelMetric: { type: String, default: 'soil' },
  modelCustomRange: { type: Array, default: () => [] }
})
const emit = defineEmits(['update:modelTimeMode', 'update:modelMetric', 'update:modelCustomRange', 'export', 'change'])

const timeOptions = [
  { label: '天', value: 'day' },
  { label: '月', value: 'month' },
  { label: '自定义', value: 'custom' }
]
const metricOptions = [
  { label: '土壤', value: 'soil' },
  { label: '灌溉', value: 'irrigation' },
  { label: '产量', value: 'yield' }
]

const timeMode = ref(props.modelTimeMode)
const metric = ref(props.modelMetric)
const customRange = ref(props.modelCustomRange)

const selectTime = (val) => {
  timeMode.value = val
  emit('update:modelTimeMode', val)
  if (val !== 'custom') emit('change')
}
const selectMetric = (val) => {
  metric.value = val
  emit('update:modelMetric', val)
  emit('change')
}
const onCustomRangeChange = () => {
  emit('update:modelCustomRange', customRange.value)
  emit('change')
}

watch(() => props.modelTimeMode, v => timeMode.value = v)
watch(() => props.modelMetric, v => metric.value = v)
</script>
