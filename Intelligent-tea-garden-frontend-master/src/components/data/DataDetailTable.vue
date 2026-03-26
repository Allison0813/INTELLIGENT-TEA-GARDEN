<template>
  <div class="bg-[#111226] rounded-lg border border-[#1d1f3d] p-5">
    <div class="flex items-center justify-between mb-3">
      <span class="text-gray-400 text-sm">明细数据</span>
      <div class="flex items-center gap-2">
        <span class="text-gray-400 text-sm">状态筛选</span>
        <select
          v-model="statusFilter"
          class="bg-[#0a0b1a] border border-[#1d1f3d] text-gray-300 text-sm rounded px-2 py-1"
        >
          <option value="">全部</option>
          <option value="normal">正常</option>
          <option value="abnormal">异常</option>
        </select>
      </div>
    </div>
    <el-table
      :data="pagedData"
      style="width: 100%; background: transparent;"
      :row-class-name="rowClass"
      @sort-change="onSortChange"
      :highlight-current-row="true"
      :current-row-key="highlightIndex"
      row-key="index"
    >
      <el-table-column prop="date" label="日期" sortable="custom" min-width="140" />
      <el-table-column :prop="metricProp" :label="metricLabel" min-width="120" />
      <el-table-column prop="status" label="状态" min-width="80">
        <template #default="{ row }">
          <span :class="row.status === 'abnormal' ? 'text-red-400 font-bold' : 'text-green-400'">
            {{ row.status === 'abnormal' ? '异常' : '正常' }}
          </span>
        </template>
      </el-table-column>
    </el-table>
    <div class="flex justify-end mt-3">
      <el-pagination
        v-model:current-page="currentPage"
        :page-size="pageSize"
        :total="filteredData.length"
        layout="prev, pager, next"
        background
        small
      />
    </div>
  </div>
</template>

<script setup>
import { ref, computed, watch } from 'vue'

const props = defineProps({
  data: { type: Array, default: () => [] },
  metricProp: { type: String, default: 'value' },
  metricLabel: { type: String, default: '数值' },
  highlightIndex: { type: Number, default: -1 },
  filterAbnormal: { type: Boolean, default: false }
})

const statusFilter = ref('')
const currentPage = ref(1)
const pageSize = 10
const sortOrder = ref('descending')

watch(() => props.filterAbnormal, (v) => {
  if (v) statusFilter.value = 'abnormal'
})

const filteredData = computed(() => {
  let list = props.data.map((item, i) => ({ ...item, index: i }))
  if (statusFilter.value) list = list.filter(r => r.status === statusFilter.value)
  if (sortOrder.value === 'ascending') list = [...list].sort((a, b) => a.date.localeCompare(b.date))
  else list = [...list].sort((a, b) => b.date.localeCompare(a.date))
  return list
})

const pagedData = computed(() => {
  const start = (currentPage.value - 1) * pageSize
  return filteredData.value.slice(start, start + pageSize)
})

const rowClass = ({ row }) => row.status === 'abnormal' ? 'abnormal-row' : ''

const onSortChange = ({ order }) => {
  sortOrder.value = order || 'descending'
}
</script>

<style scoped>
:deep(.el-table) {
  --el-table-border-color: #1d1f3d;
  --el-table-text-color: #d1d5db;
  --el-table-header-text-color: #9ca3af;
  --el-table-row-hover-bg-color: rgba(56,189,248,0.08);
  --el-table-header-bg-color: transparent;
  --el-table-bg-color: transparent;
  --el-table-tr-bg-color: transparent;
}
:deep(.abnormal-row td) {
  color: #f87171 !important;
}
</style>
