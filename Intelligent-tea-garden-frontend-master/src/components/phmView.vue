<template>
  <div
    class="bg-[url('src/assets/imgs/cool-background.png')] bg-cover bg-center h-screen"
  >
    <el-header
      class="flex header bg-opacity-50 bg-slate-800 p-3 border_set"
      router
    >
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
      class="bg-cover bg-center h-screen p-2 flex overflow-hidden text-white rounded-md"
    >
      <div style="display: flex;" class="flex-1 mr-3 bg-opacity-50 bg-slate-800 p-3 flex flex-col border_set">
        <HorizontalBar class="h-1/3 box-border pb-4" />
        <!-- <RadarBar class="h-1/3 box-border pb-4" :data="data.riskData" /> -->
        <!-- <Temp class="h-1/3" :tmp="data1.tmp" :createtime="data1.createtime" /> -->
        <el-row :gutter="20">
          <Displacement
          style="margin-bottom: -20px"
          />
        </el-row>
        <el-row :gutter="20">
          <Temp style="margin-top: 30px;" />
        </el-row>
      </div>
      <div class="w-1/2 mr-1 flex-col border_set" style="height: 66.67%">
        <TotalData
          class="bg-opacity-50 bg-slate-800 p-3 border_set"
          :data="data.totalData"
          style="margin-bottom: -10px"
        />
        <!-- <Giao class="bg-opacity-50 bg-slate-800 p-3" :data="data.totalData" /> -->
        <div class="d-flex flex-col bg-secondary mb-3">
          <div class="p-2 bg-info">
            <Frequency
              style="height: 120px;margin-top: 5px;"
              :data="data.mapData"
            />
            <div class="common-layout">
              <el-row :gutter="8">
                <el-col :span="8">
                  <LongDataView1/>
                </el-col>
                <el-col :span="8">
                  <LongDataView2/>
                </el-col>
                <el-col :span="8">
                  <LongDataView3/>
                </el-col>
              </el-row>
            </div>
          </div>
        </div>
      </div>
      <div class="flex-1 bg-opacity-50 bg-slate-800 p-3 flex flex-col border_set">
        <Zone/>
        <Acceleration
          class="h-1/3 box-border pb-4"
          style="margin-bottom: -35px"
        />
        <Speed
          class="h-1/3 box-border pb-4"
          style="margin-bottom: 5px"
        />
        <Kurtosis
          class="h-1/3 box-border"
        />
      </div>
    </div>
    <el-main>
        <router-view></router-view>
      </el-main>
  </div>
</template>

<script setup>

import HorizontalBar from "./data/HorizontalBar.vue";


import { ref, onMounted } from "vue";
import { ElNotification } from 'element-plus'
import { getVisualization } from "@/api/visualization.js";

import { useRouter } from "vue-router";
const router = useRouter();

const handleClick = () => {
  router.push("/admin");
};

const url = ref(
  "https://fuss10.elemecdn.com/e/5d/4a731a90594a4af544c0c25941171jpeg.jpeg"
);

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
// const localServerUrl = 'url';

const loadData = async () => {
  data.value = await getVisualization();
};

const loadData2 = () => {
  // axios.get("url")
  axios.get("url")
    .then((res) => {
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

setInterval(() => {
  loadData();
}, 2000);

setInterval(loadData2, 125);

const TSNE_img = ref("");
const Con_img = ref("");
const LSTM_img = ref("");


// const TSNE_img = ref("")
const TSNE_img_path = ref({
  path: "train_log/train_1",
  img: "TSNE.png",
});

// const getimg = async () => {
//   let res = await getimgI(TSNE_img_path.value);
//   // TSNE_img.value = res
//   TSNE_img.value = window.URL.createObjectURL(res.data)
//   // TSNE_img.value = URL.createObjectURL(await res.blob())
// };

// const getpng = async () => {
//   let res = await getpngI();
//   TSNE_img.value = window.URL.createObjectURL(res.data)
//   // TSNE_img.value = URL.createObjectURL(await res.blob())
// };

// getimg();

// getpng();

const value = ref(3);
const options = ref([
  { label: "时域", value: 0 },
  { label: "频谱分析", value: 1 },
  { label: "西储大学", value: 2 },
  { label: "PHM实验台", value: 3 },
]);

const value1 = ref("1");
const options1 = ref([
  { label: "生成数据", value: "1"},
  { label: "训练", value: "2" },
  { label: "预测", value: "3"},
]);

const value2 = ref("1");
const options2 = ref([
  { label: "轴承1", value: "1" },
  { label: "轴承2", value: "2" },
  { label: "轴承3", value: "3" },
  { label: "轴承4", value: "4" },
]);

const viewChange = (val) => {
  console.log(val);
  if (val === 0) {
    router.push("/data/time");
  } else if (val === 1) {
    router.push("/data/analysis");
  } else if (val === 2) {
    router.push("/data/offline");
  } else if (val === 3) {
    router.push("/data/phm");
  }
};

const viewChange1 = (val) => {
  console.log(val);
  if (val === "1") {
    postParam.value.flag = "1";
  } else if (val === "2") {
    postParam.value.flag = "2";
  } else if (val === "3") {
    postParam.value.flag = "3";
  }
};

const viewChange2 = (val) => {
  console.log(val);
  if (val === "1") {
    postParam.value.time_which = "1";
  } else if (val === "2") {
    postParam.value.time_which = "2";
  } else if (val === "3") {
    postParam.value.time_which = "3";
  } else if (val === "4") {
    postParam.value.time_which = "4";
  }
};


const postParam = ref({
  flag: "2",
  time_which: "1",
});

// const handleClick1 = async () => {
//   console.log(postParam.value);
//   let res = await getphm2(postParam.value);
//   console.log(res)
// }

const handleClick1 = async () => {
  var timer = setTimeout(myFunction, 3000);
}

const myFunction = () => { 
      TSNE_img.value = "http://192.168.3.135:5000/TSNE";
    Con_img.value = "http://192.168.3.135:5000/CON";
  LSTM_img.value = "http://192.168.3.135:5000/LSTM";
    clearTimeout(timer);
}

// import axios from "axios";
// import { zrUtil } from "echarts";

onMounted(() => {
  ElNotification({
    title: '提示',
    message: '设备离线中',
    type: 'info',
  })
});


// getphmData();
</script>

<style lang="scss" scoped>
// .layout-container {
//   height: 100vh;
// }

.select {
  width: 120px;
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

.image-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100%; /* Ensure the container takes up full height */
}

.header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  text-align: center;
}
// .el-header .text {
//   flex: 1;
//   text-align: center;
// }
.border_set {
  border-radius: 10px;
}
</style>
