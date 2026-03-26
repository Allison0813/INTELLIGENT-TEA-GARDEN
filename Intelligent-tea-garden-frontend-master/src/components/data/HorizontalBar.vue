<template>
  <!-- <div class="h-auto"> -->
  <dv-border-box-1>
    <div class="container grid grid-cols-3 gap-3 p-5">
      <div v-for="item in warningItems" :key="item.name" class="item grid grid-rows-2">
        <div class="rows-span-1 flex items-center justify-center">
          <p>{{ item.name }}</p>
        </div>
        <div class="rows-span-1 flex items-center justify-center">
          <svg class="icon" :style="{ color: item.active ? 'red' : '#15c45d' }">
            <use xlink:href="#icon-lamp"></use>
          </svg>
        </div>
      </div>
    </div>
  </dv-border-box-1>
  <!-- </div> -->
</template>

<script setup>
const props = defineProps({
  data: { type: [Number, Array], default: 0 },
  warningItems: {
    type: Array,
    default: () => [
      { name: '飞行器故障', active: false },
      { name: '恶劣天气预警', active: false },
      { name: '干旱预警', active: false },
      { name: '灌溉系统故障', active: false },
      { name: '害虫预警', active: false },
      { name: '霜冻预警', active: false },
      { name: '传感器故障', active: false },
      { name: '数据传输异常', active: false },
      { name: '模型分析异常', active: false }
    ]
  }
});
</script>

<style lang="scss" scoped>
::v-deep .el-form-item__label {
  color: #fff;
  text-align: right;
  font-size: 15px;
}

.icon {
  width: 25px;
  height: 25px;
  align-items: center;
}
</style>
