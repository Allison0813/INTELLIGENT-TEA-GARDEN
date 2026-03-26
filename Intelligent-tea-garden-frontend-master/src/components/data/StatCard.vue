<template>
  <div
    class="bg-[#111226] rounded-lg border border-[#1d1f3d] p-5 flex flex-col gap-2 cursor-pointer hover:border-blue-500 transition-all"
    @click="$emit('click')"
  >
    <div class="text-gray-400 text-sm">{{ title }}</div>
    <div class="flex items-end gap-1">
      <span
        :class="['text-3xl font-bold font-[Electronic] transition-all', isAbnormal ? 'text-red-400' : 'text-blue-400']"
      >{{ value }}</span>
      <span class="text-gray-400 text-sm mb-1">{{ unit }}</span>
    </div>
    <div v-if="isAbnormal" class="text-xs text-red-400">⚠ 存在异常</div>
  </div>
</template>

<script setup>
defineProps({
  title: String,
  value: [String, Number],
  unit: String,
  isAbnormal: { type: Boolean, default: false }
})
defineEmits(['click'])
</script>
