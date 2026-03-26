<template>
  <div class="min-h-screen bg-[#0a0b1a] text-white p-6">
    <div class="max-w-[1600px] mx-auto">
      <!-- Header -->
      <header class="flex justify-between items-center bg-[#111226] mb-2 bg-gradient-to-t from-blue-950 to-transparent" style="height: 60px;">
        <div class="text-blue-400 mt-2 ml-4">{{ currentTime }}</div>
        <dv-decoration8 :color="['#243c5a', '#243c5a']" style="width: 300px; height: 40px" />
        <h1
          class="text text-3xl font-bold font-[Electronic] text-sky-100 whitespace-nowrap flex-shrink-0"
        >
        智慧茶园物联网监控平台
        </h1>
        <dv-decoration8 :reverse="true" :color="['#243c5a', '#243c5a']" style="width: 300px; height: 50px" />

        <!-- 茶园选择器 -->
        <div class="flex items-center gap-2 ml-2">
          <el-select v-model="Tno" size="small" style="width:130px;" placeholder="选择茶园" @change="onGardenChange">
            <el-option v-for="g in gardenList" :key="g.value" :label="g.label" :value="g.value" />
          </el-select>
          <el-select v-model="AreaNo" size="small" style="width:100px;" placeholder="种植区" @change="onAreaChange">
            <el-option v-for="a in areaList" :key="a.value" :label="a.label" :value="a.value" />
          </el-select>
        </div>

        <button type="button" class="button" @click="handleClick">
          <svg class="icon ml-14 mr-11" style="width: 32px">
            <use xlink:href="#icon-backstage"></use>
          </svg>
        </button>

        <button type="button" class="button mr-4" @click="goToDataAnalysis">
          <svg class="icon ml-14 mr-11" style="width: 32px">
            <use xlink:href="#icon-analysis"></use>
          </svg>
        </button>

      </header>
      
      <!-- Main Grid -->
      <div class="grid grid-cols-12 gap-2 p-2">
        <!-- 预警面板 -->
        <div class="col-span-2 bg-[#111226] rounded-lg p-1 border border-[#1d1f3d]">
            <HorizontalBar :data="warningData" :warningItems="warningItems"/>
        </div>

        <!-- 茶园产量 -->
        <div class="col-span-3 bg-[#111226] rounded-lg border border-[#1d1f3d]">
          <dv-border-box-12>
            <div class="text-2xl font-bold font-[Electronic] p-5 mb-2"
            >
            茶园产量
            </div>
            <div ref="pieChart" class="h-[300px]"></div>
            <div class="p-4">
              <el-icon><LocationInformation /></el-icon>
              <span>茶园总数：{{sumTeagardenData}}</span>
            </div>
          </dv-border-box-12>
        </div>
        <!-- 收益占比 -->
        <div class="col-span-2 bg-[#111226] rounded-lg border border-[#1d1f3d]">
            <div class="text-2xl font-bold font-[Electronic] p-5">
            收益占比
            </div>
            <div class="grid grid-cols gap-4 p-4">
              <div v-for="metric in profitMetrics" :key="metric.label">
                <div class="text-sm text-gray-400">{{ metric.label }}</div>
                <div class="mt-2 bg-[#1d1f3d] h-1 rounded-full">
                  <div 
                    class="bg-blue-400 h-1 rounded-full transition-all duration-500"
                    :style="{ width: `${metric.percentage}%` }"
                  ></div>
                </div>
                <div class="text-xl text-blue-400">{{ metric.value }}</div>
              </div>
            </div>
        </div>

        <!-- 种植区信息 -->
        <div class="col-span-4 rounded-lg">
          <div class="grid grid-cols-4 gap-2">
            <div class="grid grid-cols-2 col-span-3 gap-2 rounded-lg">
              <div class="text-2xl font-semibold col-span-2 p-3 bg-[#111226] border border-[#1d1f3d] ">
                种植区{{ AreaNo }}号
              </div>
              <div class="bg-[#111226] rounded-lg p-4 border border-[#1d1f3d]">
                <h2 class="text-[#909399] text-base font-normal">品种</h2>
                <div class="text-white text-2xl font-bold">{{ teaVariety }}</div>
              </div>
              <div class="bg-[#111226] rounded-lg p-4 border border-[#1d1f3d]">
                <h2 class="text-[#909399] text-base font-normal">状态</h2>
                <div class="text-white text-2xl font-bold">{{ plantareaData.status }}</div>  
              </div>
              <div class="bg-[#111226] rounded-lg p-4 border border-[#1d1f3d]">
                <h2 class="text-[#909399] text-base font-normal">面积(亩)</h2>
                <div class="text-white text-2xl font-bold">{{ plantareaData.areaSize }}</div>  
              </div>
              <div class="bg-[#111226] rounded-lg p-4 border border-[#1d1f3d]">
                <h2 class="text-[#909399] text-base font-normal">距离采摘还有(天)</h2>
                <div class="text-white text-2xl font-bold">{{ plantareaData.daysToPick }}</div>  
              </div>
            </div>  
            <!-- 茶园水位 -->
            <div class="col-span-1">
              <!-- <div class="text-2xl font-semibold mb-4">茶园水位</div> -->
              <div class="text-xl font-bold p-2 bg-[#111226] border border-[#1d1f3d] ">
                茶园水位
              </div>
              <dv-water-level-pond :config="propswater" style="width:100%;height:180px"/> 
            </div>
          </div>
          <!-- 土壤信息 -->
          <div class="bg-[#111226] rounded-lg border border-[#1d1f3d] mt-3">
            <div class="grid grid-cols-4">
              <div v-for="metric in soilMetrics" :key="metric.label">
                <div class="flex flex-col items-center justify-center p-4">
                  <div class="metric-label text-xl mb-2">{{ metric.label }}</div>
                  <div class="metric-value" >
                    <dv-decoration-9 :style="{ width: metricSize, height: '100px' }">
                      <!-- style="width:100px;height:100px;" -->
                      {{ metric.value }}
                    </dv-decoration-9>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 灌溉情况 -->
        <div class="col-span-3 bg-[#111226] rounded-lg border border-[#1d1f3d]">
          <dv-border-box-12>
            <div class="rounded-lg p-5">
              <div class="text-2xl font-semibold text-white">灌溉数据</div>
              <div class="grid grid-cols-2 col-span-3 gap-2 p-4">
                <div>
                  <h2 class="text-[#909399] text-xl font-normal">当前流量</h2>
                  <div class="text-white text-2xl font-bold">{{ irrigationData.flowRate }}m³</div>
                </div>
                <div>
                  <h2 class="text-[#909399] text-xl font-normal">当前灌溉状态</h2>
                  <div class="text-white text-2xl font-bold">{{ irrigationData.irrigationStatus }}</div>
                </div>
                <div>
                  <h2 class="text-[#909399] text-xl font-normal">当前灌溉面积</h2>
                  <div class="text-white text-2xl font-bold">{{ irrigationData.irrigationArea }}亩</div>
                </div>
                <div>
                  <h2 class="text-[#909399] text-xl font-normal">当前管道压力</h2>
                  <div class="text-white text-2xl font-bold">{{ irrigationData.pipePressure }}bar</div>
                </div>
                <div>
                  <h2 class="text-[#909399] text-xl font-normal">灌溉时长</h2>
                  <div class="text-white text-2xl font-bold">{{ irrigationDurationText }}</div>
                </div>
              </div>
            </div>
          </dv-border-box-12>
        </div>

        <!-- 害虫分布 -->
        <div class="col-span-3 bg-[#111226] rounded-lg border border-[#1d1f3d]">
          <dv-border-box-12>
            <div class="text-2xl font-bold font-[Electronic] p-5 mb-2"
            >
            害虫分布
            </div>
            <div ref="pieChart2" class="h-[300px]"></div>
            <div class="p-4">
              <!-- 害虫名称：{{InsectInfoData.insectName}}<br> -->
              害虫总数：{{sumInsectData}}
            </div>
          </dv-border-box-12>
        </div>

        <!-- 地图 -->
        <div class="col-span-6 bg-[#111226] rounded-lg border border-[#1d1f3d]">
            <div class="flex justify-between items-center p-5 mb-2">
              <span 
              class="text-2xl font-bold font-[Electronic] text-sky-500"
              >
              当前茶园：{{ teVarLabel }}（{{ Tno }}）
              </span>
              <span
                class="text-2xl font-bold font-[Electronic] text-sky-500"
                style="margin-left: 40px;"
              >
              茶园监测设备数量：{{TeagardenDeviceData.devicecount}}
              </span>
            </div>
            <!-- <div ref="mapChart" class="h-[0px]"></div> -->
            <div ref="lineBarChart" class="h-[300px]"></div>
        </div>
        
        <div class="col-span-3 bg-[#111226] rounded-lg border border-[#1d1f3d]">
          <!-- <div ref="curvedLineChart" class="h-[300px]"></div> -->
          <dv-border-box-12>
            <div class="text-2xl font-bold font-[Electronic] p-5 mb-2"
            >
            茶园优势
            </div>
            <div ref="radarChart" class="h-[300px]"></div>
          </dv-border-box-12>
        </div>
      </div>
    </div>
  </div>
</template>
  
  <script setup>
  import { ref, onMounted, reactive,watch,onBeforeUnmount} from 'vue'
  import { useRouter } from 'vue-router'
  import * as echarts from 'echarts'
  import 'echarts/extension/bmap/bmap'
  import HorizontalBar from "./data/HorizontalBar.vue";

  const router = useRouter()

  const goToDataAnalysis = () => {
    router.push("/data-analysis");
  };
  //进入后台管理/admin按钮
  const handleClick = () => {
    router.push("/admin");
  };

  import api from '@/api/data.js'
  import { getDashboardOverview } from '@/api/dashboard.js'

  const currentTime = ref('')
  const pieChart = ref(null)
  const pieChart2 = ref(null)
  const mapChart = ref(null)
  const lineBarChart = ref(null)
  const radarChart = ref(null)
  const curvedLineChart = ref(null)
  const waterLevelContainer = ref(null);
  const teVarLabel = ref('茶园')

  //茶园水位
  let waterLevelData = ref(0)
  const propswater =reactive({
    data:[waterLevelData.value],//数值不能超过100
    shape: 'roundRect'
  })
  // 使用 watch 来侦测 waterLevelData 的变化，并更新 propswater
  watch(waterLevelData, (newValue) => {
    propswater.data = [newValue];
  });

  // 默认展示茶园与种植区，可由后端聚合接口统一返回正式数据
  let Tno = ref(12345)
  let AreaNo= ref('1')
  const teaVariety = ref('暂无数据')
  const irrigationDurationText = ref('暂无数据')

  // 茶园列表和种植区列表（从后端获取）
  const gardenList = ref([])
  const areaList = ref([])

  // 加载茶园列表
  const loadGardenList = async () => {
    try {
      const res = await api.listTeagardensApi()
      if (res?.code === 0 && res.data) {
        gardenList.value = res.data.map(g => ({
          label: g.tname || `茶园 ${g.tno}`,
          value: g.tno
        }))
        // 如果当前茶园不在列表中，切换到第一个
        if (gardenList.value.length > 0 && !gardenList.value.find(g => g.value === Tno.value)) {
          Tno.value = gardenList.value[0].value
        }
      }
    } catch (err) {
      console.error('加载茶园列表失败:', err)
      gardenList.value = [{ label: '茶园 12345', value: 12345 }]
    }
  }

  // 加载种植区列表
  const loadAreaList = async () => {
    try {
      const res = await api.listPlantareasApi()
      if (res?.code === 0 && res.data) {
        areaList.value = res.data.map(a => ({
          label: `种植区 ${a.areaNo}`,
          value: String(a.areaNo)
        }))
        // 如果当前种植区不在列表中，切换到第一个
        if (areaList.value.length > 0 && !areaList.value.find(a => a.value === AreaNo.value)) {
          AreaNo.value = areaList.value[0].value
        }
      }
    } catch (err) {
      console.error('加载种植区列表失败:', err)
    }
  }

  // 切换茶园时重新加载所有数据
  const onGardenChange = () => {
    loadDashboardOverview()
  }
  // 切换种植区时重新加载相关数据
  const onAreaChange = () => {
    loadDashboardOverview()
  }

  // 假定后端返回的预警状态0（0或1）
  const warningData = ref(0)

  // 预警面板数据（每个预警类型独立状态，从后端告警记录推断）
  const warningItems = ref([
    { name: '飞行器故障', active: false },
    { name: '恶劣天气预警', active: false },
    { name: '干旱预警', active: false },
    { name: '灌溉系统故障', active: false },
    { name: '害虫预警', active: false },
    { name: '霜冻预警', active: false },
    { name: '传感器故障', active: false },
    { name: '数据传输异常', active: false },
    { name: '模型分析异常', active: false }
  ])

  // 从后端加载预警状态
  const loadWarningStatus = async () => {
    try {
      const res = await api.warningStatusOneApi()
      if (res?.code === 0) {
        warningData.value = res.data
        // 如果返回 0 表示有预警，标记所有预警为激活
        if (res.data === 0) {
          warningItems.value = warningItems.value.map(item => ({ ...item, active: true }))
        } else {
          warningItems.value = warningItems.value.map(item => ({ ...item, active: false }))
        }
      }
    } catch (err) {
      console.error('加载预警状态失败:', err)
    }
  }

  //定义土壤信息数据模型
  const soilMetrics = ref([
    { label: '土壤水分', value: '', percentage: 0 },
    { label: '土壤养分', value: '', percentage: 0 },
    { label: '土壤温度', value: '', percentage: 0 },
    { label: '土壤湿度', value: '', percentage: 0 },
  ])

  //定义收益占比数据模型
  const profitMetrics = ref([
    { label: '', value: '', percentage: 0 },
    { label: '', value: '', percentage: 0 }
  ])

  //定义害虫情况数据模型------------------已修改
  const InsectInfoData = {
    value: []
  };
   //害虫总数
  let sumInsectData = ref(0)

  //定义灌溉数据模型
  const irrigationData = ref({
    flowRate: 0,
    irrigationArea: 0,
    irrigationStatus: 0,
    pipePressure: 0
  })
  //定义种植区信息数据模型
  const plantareaData = ref({
    areaNo: 0,
    areaSize: 0,
    daysToPick: 0,
    status: ""
  })
  //定义茶园基本信息数据模型
  const TeagardenDeviceData = ref({
    devicecount: 0, // 设备数量，默认值为0
    tno: 0          // 茶园编号，默认值为0
  })
  //定义茶园产量情况数据模型--------------已修改
  const TeagardenOutputData = {
    value: []
  };
  //茶园总数
  let sumTeagardenData = ref(0)

  const updateTime = () => {
    const now = new Date()
    currentTime.value = now.toLocaleString('zh-CN', {
      year: 'numeric',
      month: '2-digit',
      day: '2-digit',
      hour: '2-digit',
      minute: '2-digit',
      second: '2-digit',
    })
  }
  //TODO?
  // const initMapChart =() => {
  //   const chart = echarts.init(mapChart.value)
  // }
  
  //初始化茶园产量图表
  const initPieChart1 = () => {
    const chart = echarts.init(pieChart.value)
    updatePieChart();
  }
  //初始化害虫分布图表
  const initPieChart2 = () => {
    const chart = echarts.init(pieChart2.value)
    updatePieChart2();
  }

  const trendLabels = ref([])
  const trendBarData = ref([])
  const trendLineData = ref([])
  const initLineBarChart = () => {
    const chart = echarts.init(lineBarChart.value)
    chart.setOption({
      tooltip: { trigger: 'axis' },
      legend: { textStyle: { color: '#fff' } },
      xAxis: { type: 'category', data: trendLabels.value, axisLabel: { color: '#fff' } },
      yAxis: { type: 'value', axisLabel: { color: '#fff' } },
      series: [{
        data: trendBarData.value,
        type: 'bar',
        name: '灌溉流量'
      }, {
        data: trendLineData.value,
        type: 'line',
        name: '管道压力'
      }]
    })
  }
  //初始化茶园优势 雷达图
  const radarData = ref([])
  const initRadarChart = () => {
    const chart = echarts.init(radarChart.value)
    chart.setOption({
      legend: {
        bottom: 5,
        data: [teVarLabel.value],
        itemGap: 20,
        textStyle: {
          color: '#fff',
          fontSize: 14
        },
        selectedMode: 'single'
      },
      radar: {
        indicator: (radarData.value.length ? radarData.value : [
          { name: '存活率', value: 0 },
          { name: '土壤', value: 0 },
          { name: '生产率', value: 0 },
          { name: '养分', value: 0 },
          { name: '水分', value: 0 },
        ]).map(item => ({ name: item.name, max: 100 })),
        axisName: {
          color: 'rgb(238, 197, 102)'
        },
        axisLine: {
          lineStyle: {
            color: 'rgba(238, 197, 102, 0.5)'
          }
        },
        splitArea: {
          show: false
        },
      },
      series: [{
        name: teVarLabel.value,
        type: 'radar',
        lineStyle: {
          color: 'rgba(238, 197, 102, 0.5)'
        },
        itemStyle: {
          color: '#F9713C'
        },
        data: [{
          value: (radarData.value.length ? radarData.value : [
            { name: '存活率', value: 0 },
            { name: '土壤', value: 0 },
            { name: '生产率', value: 0 },
            { name: '养分', value: 0 },
            { name: '水分', value: 0 },
          ]).map(item => item.value),
          name: '数据分析'
        }],
        areaStyle: {
          opacity: 0.1
        },
      }]
    })
  }
  //更新茶园产量图表----------已修改
  function updatePieChart() {
    const pieChartData = TeagardenOutputData.value.map(item => ({
      value: item.output,
      name: item.tname || '茶园1' 
    }));
    const chart = echarts.getInstanceByDom(pieChart.value);
    if (chart) {
      chart.setOption({
        tooltip: { trigger: 'item' },
        legend: { 
          top: 'bottom',
          textStyle: { color: '#fff' } 
        },
        series: [{
          type: 'pie',
          radius: '50%',
          data: pieChartData,
          emphasis: { itemStyle: { shadowBlur: 10, shadowOffsetX: 0, shadowColor: 'rgba(0, 0, 0, 0.5)' } }
        }]
      })
    }
  }
  //更新害虫分布图表------------------已修改
  function updatePieChart2() {
    const pieChartData = InsectInfoData.value.map(item => ({
      value: item.quantity,
      name: item.insectName || '害虫1' // 如果 insectName 不存在，则提供一个默认名称
    }));
    const chart = echarts.getInstanceByDom(pieChart2.value);
    if (chart) {
      chart.setOption({
        tooltip: {
          trigger: 'item',
          formatter: '{b}: {c} ({d}%)'
        },
        legend: {
          type: 'scroll',
          orient: 'vertical',
          right: 10,
          top: 20,
          bottom: 20,
          textStyle: { color: '#fff', fontSize: 12 },
          pageTextStyle: { color: '#fff' },
          pageIconColor: '#2f4554',
          pageIconInactiveColor: '#aaa'
        },
        series: [{
          type: 'pie',
          radius: ['20%', '55%'],
          center: ['35%', '50%'],
          data: pieChartData,
          label: { show: false },
          emphasis: {
            label: { show: true, fontSize: 14, fontWeight: 'bold', color: '#fff' },
            itemStyle: { shadowBlur: 10, shadowOffsetX: 0, shadowColor: 'rgba(0, 0, 0, 0.5)' }
          },
        }]
      })
    }
  }
  // 根据后端返回的数据更新土壤水分、养分指标=>soilMetrics
  function updatesoilMetrics(soilData) {
    soilMetrics.value = soilMetrics.value.map(metric => {
      if (metric.label === '土壤水分') {
        return { ...metric, value: soilData.moisture.toString()+'%', percentage: soilData.moisture / 150 * 100 }; // 假设水分的最大值为150
      } else if (metric.label === '土壤养分') {
        return { ...metric, value: soilData.nutrient.toString()+'%', percentage: soilData.nutrient / 100 * 100 }; // 假设养分最大值为100
      }
      return metric;
    });
  }

  // 根据后端返回的数据更新土壤湿度=>soilMetrics
  function updatesoilMoisture(soilData) {
    soilMetrics.value = soilMetrics.value.map(metric => {
      if (metric.label === '土壤湿度') {
        return { ...metric, value: soilData.soilMoisture.toString()+'%', percentage: soilData.soilMoisture / 100 * 100 }; // 假设湿度最大值为100
      }
      return metric;
    });
  }

  // 根据后端返回的数据更新土壤温度=>soilMetrics
  function updatesoilTemperature(soilData) {
    soilMetrics.value = soilMetrics.value.map(metric => {
      if (metric.label === '土壤温度') {
        return { ...metric, value: soilData.soilTemperature.toString()+'%', percentage: soilData.soilTemperature / 100 * 100 }; // 假设温度最大值为100
      }
      return metric;
    });
  }
  //获取土壤信息 函数
  const soilInfo = async () =>{
    try{
      //水分养分
      const soilInfoRes = await api.soilInfoApi(Tno.value);
      console.log('soilInfo',soilInfoRes);
      if (soilInfoRes.code == 0){
        //获取成功则更新土壤水分和养分数据
        updatesoilMetrics(soilInfoRes.data)
      }else{
        console.log('message:',soilInfoRes.message);
        console.log('description',soilInfoRes.description);
      }
      //湿度
      const soilMoistureRes = await api.soilMoistureApi(soilMetrics);
      console.log('SoilMoisture',soilMoistureRes);
      if (soilMoistureRes.code == 0){
        //获取成功则更新土壤湿度数据
        updatesoilMoisture(soilMoistureRes.data)
      }else{
        console.log('message:',soilMoistureRes.message);
        console.log('description',soilMoistureRes.description);
      }
      //温度
      const soilTemperatureRes = await api.soilTemperatureApi(soilMetrics);
      console.log('SoilTemperature',soilTemperatureRes);
      if (soilTemperatureRes.code == 0){
        //获取成功则更新土壤温度数据
        updatesoilTemperature(soilTemperatureRes.data)
      }else{
        console.log('message:',soilTemperatureRes.message);
        console.log('description',soilTemperatureRes.description);
      }
    } catch(err){
      console.error('Error:', err);
    };
  }

  //根据后端返回的数据更新profitMetrics
  function updateprofitMetrics(incomeData){
    profitMetrics.value = incomeData.map(metric => {
      // 计算每个项目的利润占比
      const percentage = (metric.profit / 100) * 100;
      // 返回更新后的对象
      return {
        label: metric.incomeName,
        value: metric.profit.toString(),
        percentage: percentage.toFixed(2) // 保留两位小数
      };
    });
  }

  //获取收益占比函数
  const getIncomeByTno = async () =>{
    try{
      const res = await api.getIncomeByTnoApi(Tno.value);
      console.log('getIncomeByTno',res);
      if (res?.code == 0){
        //获取成功则更新收益名称incomeName和对应利润数值profit
        updateprofitMetrics(res.data)
      }else{
        console.log('message:',res.message);
        console.log('description',res.description);
      }
    } catch(err){
      console.error('Error:', err);
    };
  }

  //根据后端返回的数据更新InsectInfoData
  function updateInsectInfoData(insectData){
    // 更新InsectInfoData的值
    InsectInfoData.value = insectData;
    //更新图表
    updatePieChart2();
  }

  //获取害虫情况信息函数
  const getInsectInfo = async () =>{
    try{
      const res = await api.getInsectInfoApi();//这里不用传入参数了
      console.log('getInsectInfo',res);
      if (res.code == 0){
        //获取成功则更新害虫名称insectName和对应数量quantity
        updateInsectInfoData(res.data)
      }else{
        console.log('message:',res.message);
        console.log('description',res.description);
      }
    } catch(err){
      console.error('Error:', err);
    };
  }
  //根据后端返回的数据更新sumInsectData
  function updatesumInsectData(data){
    sumInsectData.value = data
  }
  //获取害虫总数
  const sumInsect = async () =>{
    try{
      const res = await api.sumInsectApi(sumInsectData.value);
      console.log('sumInsect',res);
      if(res.code == 0){
        //获取成功则更新sumInsectData
        updatesumInsectData(res.data)
      }else{
        console.log('message:',res.message);
        console.log('description',res.description);
      }
    } catch(err){
      console.error('Error:', err);
    };
  }

  //根据后端返回的数据更新irrigationData
  function updateirrigationData(data){
    // 更新irrigationData的值
    irrigationData.value.flowRate = data.flowRate;
    irrigationData.value.irrigationArea = data.irrigationArea;
    irrigationData.value.irrigationStatus = data.irrigationStatus;
    irrigationData.value.pipePressure = data.pipePressure;
  }
  //获取灌溉数据
  const irrigationdata = async () => {
    try{
      const res = await api.irrigationdataApi(AreaNo.value);
      console.log('irrigationdata',res);
      if(res.code == 0){
        // alert('获取成功');
        //根据后端返回的数据更新irrigationData
        updateirrigationData(res.data)
      }else{
        console.log('message:',res.message);
        console.log('description',res.description);
      }
    }catch(err){
      console.error('Error:', err);
    }
  }
  //根据后端返回的数据更新plantareaData
  function updateplantareaData(data){
    // 更新plantareaData的值
    plantareaData.value.areaNo = data.areaNo;
    plantareaData.value.areaSize = data.areaSize;
    plantareaData.value.daysToPick = data.daysToPick;
    plantareaData.value.status = data.status;
  }
  //获取种植区信息数据
  const plantareaInfo = async () => {
    try{
      const res = await api.plantareaInfoApi(AreaNo.value);
      console.log('plantareaInfo',res);
      if(res.code == 0){
        //获取成功则更新种植区信息数据
        updateplantareaData(res.data)
      }else{
        console.log('message:',res.message);
        console.log('description',res.description);
      }
    }catch(err){
      console.error('Error:', err);
    }
  }

  //根据后端返回数据更新TeagardenDeviceData中的值
  function updateTeagardenDeviceData(data){
    // 更新TeagardenDeviceData的值
    TeagardenDeviceData.value.tno = data.tno;
    TeagardenDeviceData.value.devicecount = data.devicecount;
  }
  //获取茶园基本信息：茶园编号和茶园监测设备数量
  const currentTeagardenDevice = async () => {
    try{
      const res = await api.currentTeagardenDeviceApi(Tno.value);
      console.log('currentTeagardenDevice',res);
      if(res.code == 0){
        //获取成功则更新茶园基本信息数据
        updateTeagardenDeviceData(res.data)
      }else{
        console.log('message:',res.message);
        console.log('description',res.description);
      }
    }catch(err){
      console.error('Error:', err);
    }
  }
  
  //根据后端返回数据更新TeagardenOutputData
  function updateTeagardenOutputData(data){
    // 更新TeagardenOutputData的值
    TeagardenOutputData.value = data;
    //更新图表
    updatePieChart();
  }
  //获取茶园产量情况:茶园编号和对应产量
  const getTeagardenOutput = async () => {
    try{
      const res = await api.getTeagardenOutputApi(TeagardenOutputData.value);
      console.log('getTeagardenOutput',res);
      if(res.code == 0){
        //获取成功则更新茶园编号和对应产量
        updateTeagardenOutputData(res.data)
      }else{
        console.log('message:',res.message);
        console.log('description',res.description);
      }
    }catch(err){
      console.error('Error:', err);
    }
  }

  //根据后端返回数据更新sumTeagardenData
  function updatesumTeagardenData(data){
    // 更新sumTeagardenData的值
    sumTeagardenData.value = data;
  }
  //获取茶园产量情况:茶园总数
  const sumTeagarden = async () => {
    try{
      const res = await api.sumTeagardenApi();//这里不用传入参数了
      console.log('sumTeagarden',res);
      if(res.code == 0){
        //获取成功则更新茶园总数
        updatesumTeagardenData(res.data)
      }else{
        console.log('message:',res.message);
        console.log('description',res.description);
      }
    }catch(err){
      console.error('Error:', err);
    }
  }

  //根据后端返回数据更新waterLevelData
  function updatewaterLevelData(data){
    // 更新sumTeagardenData的值
    waterLevelData.value = data;
  }
  //获取茶园水位数据
  const getWaterLevel = async () => {
    try{
      const res = await api.getWaterLevelApi(Tno.value);
      console.log('getWaterLevel',res);
      if(res.code == 0){
        //获取成功则更新茶园总数
        updatewaterLevelData(res.data)
      }else{
        console.log('message:',res.message);
        console.log('description',res.description);
      }
    }catch(err){
      console.error('Error:', err);
    }
  }

  const loadDashboardOverview = async () => {
    try {
      const res = await getDashboardOverview(Tno.value, Number(AreaNo.value));
      console.log('dashboardOverview', res);
      if (res.code !== 0 || !res.data) {
        console.log('message:', res.message);
        console.log('description', res.description);
        return;
      }
      const data = res.data;

      Tno.value = data.teagardenNo ?? Tno.value;
      teVarLabel.value = data.teagardenName || '茶园';
      teaVariety.value = data.teaVariety || '暂无数据';
      irrigationDurationText.value = data.irrigationDurationText || '暂无数据';

      if (data.soil) {
        updatesoilMetrics(data.soil);
      }
      if (data.soilMoisture !== null && data.soilMoisture !== undefined) {
        updatesoilMoisture({ soilMoisture: data.soilMoisture });
      }
      if (data.soilTemperature !== null && data.soilTemperature !== undefined) {
        updatesoilTemperature({ soilTemperature: data.soilTemperature });
      }
      if (data.incomeList) {
        updateprofitMetrics(data.incomeList);
      }
      if (data.insectList) {
        updateInsectInfoData(data.insectList);
      }
      if (data.insectTotal !== null && data.insectTotal !== undefined) {
        updatesumInsectData(data.insectTotal);
      }
      if (data.irrigation) {
        updateirrigationData(data.irrigation);
      }
      if (data.plantArea) {
        updateplantareaData(data.plantArea);
      }
      if (data.teagardenOutput) {
        updateTeagardenOutputData(data.teagardenOutput);
      }
      if (data.teagardenCount !== null && data.teagardenCount !== undefined) {
        updatesumTeagardenData(data.teagardenCount);
      }
      if (data.deviceCount !== null && data.deviceCount !== undefined) {
        updateTeagardenDeviceData({ tno: data.teagardenNo, devicecount: data.deviceCount });
      }
      if (data.waterLevel !== null && data.waterLevel !== undefined) {
        updatewaterLevelData(data.waterLevel);
      }
      trendLabels.value = data.trendLabels || [];
      trendBarData.value = data.trendBarData || [];
      trendLineData.value = data.trendLineData || [];
      radarData.value = data.radar || [];

      initLineBarChart();
      initRadarChart();
    } catch (err) {
      console.error('Error:', err);
    }
  }
  //土壤信息图片自适应大小
  const metricSize = ref('100px');
  function updateMetricSize() {
    const containerWidth = document.documentElement.clientWidth / 16; 
    const padding = 4; // padding是4px
    metricSize.value = `${containerWidth - padding * 2}px`; // 减去padding
  }
  onBeforeUnmount(() => {
    window.removeEventListener('resize', updateMetricSize);
  });
 
  onMounted(() => {
    updateTime()
    setInterval(updateTime, 1000)
    initPieChart1()
    initPieChart2()
    initLineBarChart()
    initRadarChart()
    loadGardenList()
    loadAreaList()
    loadDashboardOverview()
    loadWarningStatus()
    updateMetricSize();
    window.addEventListener('resize', updateMetricSize);
    window.addEventListener('resize', () => {
      const charts = [
        echarts.getInstanceByDom(pieChart.value),
        echarts.getInstanceByDom(pieChart2.value),
        echarts.getInstanceByDom(lineBarChart.value),
        echarts.getInstanceByDom(radarChart.value)
      ]
      charts.forEach(chart => chart?.resize())
    })
  })

  </script>
  
  <style scoped>
  :deep(.echarts-tooltip) {
    background: rgba(17, 18, 38, 0.9) !important;
    border: 1px solid #1d1f3d !important;
    border-radius: 4px;
  }

  .button {
    background: transparent;
    margin-left: 10px;
  }

  </style>