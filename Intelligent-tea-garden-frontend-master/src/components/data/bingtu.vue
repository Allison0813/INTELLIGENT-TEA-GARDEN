<template>
    <dv-border-box7 style="height: 30px;width: 600px;" title="频域" :title-width="240" :animate="false">
        <div ref="chart" id="map3" class="parent" style="width: 100%;height: 40%;"></div>
    </dv-border-box7>
</template>

  <script>
   //引入echarts
  import * as echarts from "echarts";
  export default {
  name: "lineChart",
    props: {
      // x轴数据，默认为周一到周日
      xData: {
        type: Array,
        default: () => ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun']
      },
      // y轴数据，默认为空（将从后端获取）
      yData: {
        type: Array,
        default: () => []
      },
      // 图表类型
      chartType: {
        type: String,
        default: 'bar'
      }
    },
    mounted() {
      this.setMap()
    },
    watch: {
      xData() { this.setMap() },
      yData() { this.setMap() },
      isCollapse() {
        setTimeout(() => {
          this.$refs.borderBox.initWH()
        }, 300)
      }
    },
    methods:{
      setMap(){
        let myChart = echarts.init(this.$refs.chart)
        const  option = {
          xAxis: {
            type: 'category',
            data: this.xData
          },
          yAxis: {
            type: 'value'
          },
          series: [
            {
              data: this.yData.length ? this.yData : [],
              type: this.chartType,
              showBackground: true,
              backgroundStyle: {
                color: 'rgba(180, 180, 180, 0.2)'
              }
            }
          ]
        }
        myChart.setOption(option)
      }
    }
  }
  </script>

  <style scoped>
  .parent {
    display: flex;
    justify-content: center;
    align-items: center;
  }
  </style>