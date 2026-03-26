<template>
  <div class="bg-[url('src/assets/imgs/cool-background.png')] bg-cover bg-center h-screen">
    <!-- <el-container class="layout-container"> -->
    <el-header class="flex header bg-opacity-50 bg-slate-800 p-3 border_set" router >
      <el-select
        v-model="value"
        placeholder="请选择"
        class="select"
        @change="viewChange"
      >
        <el-option
          v-for="item in options"
          :key="item.value"
          :label="item.label"
          :value="item.value"
        >
        </el-option>
      </el-select>
      <!-- <dv-decoration8 :reverse="true" style="width: 300px; height: 50px" /> -->
      <dv-decoration-11 style="width: 800px; height: 65px">
        <div color-green font-600 bg="~ dark/0">
          <span
            ref="totalCountTarget"
            class="text text-4xl text-center font-bold font-[Electronic] text-gradient"
          >
            智慧茶园物联网监控平台
          </span>
        </div>
      </dv-decoration-11>
<div class="header">
      <!-- <dv-decoration8 style="/width: 300px; height: 50px" /> -->
      <!-- <dv-decoration5 :dur="5" style="width: 600px; height: 40px; float:left;" /> -->
      <!-- <dv-decoration1 style="width:200px;height:50px;" /> -->
      
      
      <button type="button" class="button" @click="handleClick">
        <svg class="icon" style="width: 32px">
          <use xlink:href="#icon-backstage"></use>
        </svg>
      </button>
      </div>

      <!-- </div> -->
    </el-header>

    <div
      class="bg-[url('src/assets/imgs/cool-background.png')] bg-cover bg-center h-screen p-2 flex overflow-hidden text-white rounded-md"
    >
      <div class="flex-1 mr-2 bg-opacity-50 bg-slate-800 p-3 flex flex-col border_set">
        <HorizontalBar class="h-1/3 box-border pb-3" />
        <!-- <RadarBar class="h-1/3 box-border pb-4" :data="data.riskData" /> -->
        <!-- <Temp class="h-1/3" :tmp="data1.tmp" :createtime="data1.createtime" /> -->
        <Displacement
          class="h-1/3 box-border pb-3"
        />
        <Temp class="h-1/3" :tmp="tmp" :createtime="createtime" />
      </div>
      <div class="w-1/2 mr-2 flex flex-col border_set">
        <TotalData
          class="bg-opacity-50 bg-slate-800 p-3 border_set"
          :data="data.totalData"
        />
        <!-- <Giao class="bg-opacity-50 bg-slate-800 p-3" :data="data.totalData" /> -->
        <div class="w-1/2 mr-2 flex flex-col border_set">
          <dv-decoration-10 style="width:90%;height:5px;" />
        </div>
          <Frequency
            class="bg-opacity-50 bg-slate-800 p-3 mt-2 flex-1 border_set"
            :data="data.mapData"
          />
          <bingtu
            class="bg-opacity-50 bg-slate-800 p-3 border_set"
          />
        </div>
      </div>
      <div class="flex-1 bg-opacity-50 bg-slate-800 p-3 flex flex-col border_set">
        <Acceleration
          class="h-1/3 box-border pb-4"
          :xaccrms="xaccrms"
          :yaccrms="yaccrms"
          :zaccrms="zaccrms"
          :xaccmax="xaccmax"
          :yaccmax="yaccmax"
          :zaccmax="zaccmax"
          :createtime="createtime"
        />
        <Speed
          class="h-1/3 box-border pb-4"
          :xspdrms="xspdrms"
          :yspdrms="yspdrms"
          :zspdrms="zspdrms"
          :xspdmax="xspdmax"
          :yspdmax="yspdmax"
          :zspdmax="zspdmax"
          :createtime="createtime"
        />
        <Kurtosis
          class="h-1/3 box-border"
          :xacckur="xacckur"
          :yacckur="yacckur"
          :zacckur="zacckur"
          :xspdkur="xspdkur"
          :yspdkur="yspdkur"
          :zspdkur="zspdkur"
          :createtime="createtime"
        />
      </div>
    </div>
    <!-- <el-main>
        <router-view></router-view>
      </el-main> -->
  <!-- </div> -->
  <!-- </el-container> -->
</template>

<script setup>
import HorizontalBar from "./data/HorizontalBar.vue";
import bingtu from "./data/bingtu.vue";

import { ref } from "vue";
import { getVisualization } from "@/api/visualization.js";


import { useRouter } from "vue-router";
const router = useRouter();

const handleClick = () => {
  router.push("/admin");
};

const value = ref(0);
const options = ref([
  { label: "时域", value: 0 },
  { label: "频谱分析", value: 1 },
  { label: "西储大学", value: 2 },
  { label: "PHM实验台", value: 3}
]);
const viewChange = (val) => {
  console.log(val);
  if (val === 0) {
    router.push("/data/time");
  }
  else if (val === 1) {
    router.push("/data/analysis");
  }
  else if (val === 2) {
    router.push("/data/offline");
  }else if (val === 3) {
    router.push("/data/phm");
  }
}

const data = ref(null);
const tmp = ref(null);
const createtime = ref(null);
const xaccrms = ref(null);
const yaccrms = ref(null);
const zaccrms = ref(null);
const xspdrms = ref(null);
const yspdrms = ref(null);
const zspdrms = ref(null);
const xacckur = ref(null);
const yacckur = ref(null);
const zacckur = ref(null);
const xdisrms = ref(null);
const ydisrms = ref(null);
const zdisrms = ref(null);

const xaccmax = ref(null);
const yaccmax = ref(null);
const zaccmax = ref(null);
const xspdmax = ref(null);
const yspdmax = ref(null);
const zspdmax = ref(null);
const xspdkur = ref(null);
const yspdkur = ref(null);
const zspdkur = ref(null);
// const data1 = ref(null);
import axios from "axios";
import { zrUtil } from "echarts";
// const localServerUrl = 'http://192.168.31.190:8080/get';
const runtimeHost = typeof window !== 'undefined' ? window.location.hostname : 'localhost';
const runtimeProtocol = typeof window !== 'undefined' ? window.location.protocol : 'http:';
const runtimeGetUrl = `${runtimeProtocol}//${runtimeHost}:8089/get`;

const loadData = async () => {
  data.value = await getVisualization();
};



const loadData2 = () => {
  // axios.get("http://127.0.0.1:8080/get")
  axios.get(runtimeGetUrl).then((res) => {
    // console.log(res.data.data);
    var res_data = res.data.data.slice().reverse();
    // createtime.value = res.data.data.map(item => item.createtime);
    createtime.value = res_data.map((item) => {
      const [date, time] = item.createtime.split("T");
      return time;
    });
    // data1.createtime = createtime;
    tmp.value = res_data.map((item) => item.tmp / 100);
    xaccrms.value = res_data.map((item) => item.xaccrms);
    yaccrms.value = res_data.map((item) => item.yaccrms);
    zaccrms.value = res_data.map((item) => item.zaccrms);

    xspdrms.value = res_data.map((item) => item.xspdrms);
    yspdrms.value = res_data.map((item) => item.yspdrms);
    zspdrms.value = res_data.map((item) => item.zspdrms);
    xacckur.value = res_data.map((item) => item.xacckur);
    yacckur.value = res_data.map((item) => item.yacckur);
    zacckur.value = res_data.map((item) => item.zacckur);

    xdisrms.value = res_data.map((item) => item.xdisrms);
    ydisrms.value = res_data.map((item) => item.ydisrms);
    zdisrms.value = res_data.map((item) => item.zdisrms);

    xaccmax.value = res_data.map((item) => item.xaccmax);
    yaccmax.value = res_data.map((item) => item.yaccmax);
    zaccmax.value = res_data.map((item) => item.zaccmax);
    xspdmax.value = res_data.map((item) => item.xspdmax);
    yspdmax.value = res_data.map((item) => item.yspdmax);
    zspdmax.value = res_data.map((item) => item.zspdmax);

    xspdkur.value = res_data.map((item) => item.xspdkur);
    yspdkur.value = res_data.map((item) => item.yspdkur);
    zspdkur.value = res_data.map((item) => item.zspdkur);

    // console.log(tmp.value);
  });
};

loadData();
loadData2();



// setInterval(() => {
//   loadData();
// }, 2000);

// setInterval(loadData2, 125);
</script>

<style lang="scss" scoped>
// .layout-container {
//   height: 100vh;
// }

.select {
  width: 80px;
  background: rgb(2, 0, 36);
  background: linear-gradient(
    90deg,
    rgba(2, 0, 36, 1) 0%,
    rgba(21, 195, 196, 1) 0%,
    rgba(0, 212, 255, 1) 100%
  );
}
.el-select {
  background: rgb(2, 0, 36);
  background: linear-gradient(
    90deg,
    rgba(2, 0, 36, 1) 0%,
    rgba(21, 195, 196, 1) 0%,
    rgba(0, 212, 255, 1) 100%
  );
  color: "#111";
}
.el-option {
  background: rgb(2, 0, 36);
  background: linear-gradient(
    90deg,
    rgba(2, 0, 36, 1) 0%,
    rgba(21, 195, 196, 1) 0%,
    rgba(0, 212, 255, 1) 100%
  );
}
.button {
  background: transparent;
  margin-left: 50px;
}

.header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  text-align: center;
}
.border_set{
  border-radius: 10px;
}
</style>
