<template>
  <div
    class="bg-[url('src/assets/imgs/cool-background.png')] bg-cover bg-center h-screen"
  >
    <!-- <el-container class="layout-container"> -->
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
            海上风机齿轮箱智能物联网监控平台
          </span>
        </div>
      </dv-decoration-11>

      <!-- <dv-decoration8 style="width: 300px; height: 50px" /> -->
      <!-- <dv-decoration5 :dur="5" style="width: 600px; height: 40px; float:left;" /> -->
      <!-- <dv-decoration1 style="width:200px;height:50px;" /> -->
      <!-- <div class="flex"> -->

      <button type="button" class="button" @click="handleClick">
        <svg class="icon" style="width: 32px">
          <use xlink:href="#icon-backstage"></use>
        </svg>
      </button>
      <!-- </div> -->

      <!-- </div> -->
    </el-header>

    <el-card class="page-container">
      <template #header>
        <div class="header flex">
          <div style="margin-right: 120px;">
            <span
              ref="totalCountTarget"
              class="text-3xl text-center ml-2 mr-2 font-bold font-[Electronic] text-gradient"
            >
              当前设备：050201
            </span>
          </div>
          <span
              ref="totalCountTarget"
              class="text-3xl text-center ml-2 mr-2 font-bold font-[Electronic] text-gradient"
            >
              频谱分析
            </span>
          <div class="extra flex">
            <span
              ref="totalCountTarget"
              class="text-3xl text-center ml-2 mr-2 font-bold font-[Electronic] text-gradient"
            >
              更新时间： {{ createtime }}
            </span>
            <span
              ref="totalCountTarget"
              class="text-3xl text-center ml-2 mr-2 font-bold font-[Electronic] text-gradient"
            >
             
            </span>
          </div>
        </div>
      </template>

      <el-table
        :data="data1"
        style="width: 100%; background-color: transparent"
        height="200px"
        class="transparent-table"
      >
        <el-table-column label="轴" prop="axis"> </el-table-column>
        <el-table-column label="内圈特征值1X" prop="inner"></el-table-column>
        <el-table-column label="外圈特征值1X" prop="outer"></el-table-column>
        <el-table-column
          label="滚动体特征值1X"
          prop="rolling"
        ></el-table-column>
        <el-table-column label="保持架特征值1X" prop="holder"></el-table-column>
        <el-table-column label="叶片特征值1X" prop="leaf1"></el-table-column>
        <el-table-column label="叶片特征值2X" prop="leaf2"></el-table-column>
        <el-table-column label="叶片特征值3X" prop="leaf3"></el-table-column>
        <el-table-column label="叶片特征值4X" prop="leaf4"></el-table-column>
        <el-table-column
          label="最高加速度能量点的阶次"
          prop="accmax"
        ></el-table-column>
        <el-table-column
          label="加速度谱总能量"
          prop="acctotal"
        ></el-table-column>
        <el-table-column
          label="最高速度能量点的阶次"
          prop="spdmax"
        ></el-table-column>
        <el-table-column label="速度谱总能量" prop="spdtotal"></el-table-column>
        <template #empty>
          <el-empty description="没有数据" />
        </template>
      </el-table>

      <el-table
        :data="data2"
        style="width: 100%; background-color: transparent"
        height="200px"
      >
        <el-table-column label="轴" prop="axis"> </el-table-column>
        <el-table-column
          label="关注点1加速度谱能量"
          prop="accfocus1"
        ></el-table-column>
        <el-table-column
          label="关注点2加速度谱能量"
          prop="accfocus2"
        ></el-table-column>
        <el-table-column
          label="关注点3加速度谱能量"
          prop="accfocus3"
        ></el-table-column>
        <el-table-column
          label="关注点4加速度谱能量"
          prop="accfocus4"
        ></el-table-column>
        <el-table-column
          label="关注点5加速度谱能量"
          prop="accfocus5"
        ></el-table-column>
        <el-table-column
          label="关注点6加速度谱能量"
          prop="accfocus6"
        ></el-table-column>
        <el-table-column
          label="关注点7加速度谱能量"
          prop="accfocus7"
        ></el-table-column>
        <el-table-column
          label="关注点8加速度谱能量"
          prop="accfocus8"
        ></el-table-column>
        <el-table-column
          label="关注带1加速度谱能量"
          prop="accfollow1"
        ></el-table-column>
        <el-table-column
          label="关注带2加速度谱能量"
          prop="accfollow2"
        ></el-table-column>
        <el-table-column
          label="关注带3加速度谱能量"
          prop="accfollow3"
        ></el-table-column>
        <el-table-column
          label="关注带4加速度谱能量"
          prop="accfollow4"
        ></el-table-column>
        <el-table-column
          label="关注带5加速度谱能量"
          prop="accfollow5"
        ></el-table-column>
        <template #empty>
          <el-empty description="没有数据" />
        </template>
      </el-table>

      <el-table
        :data="data3"
        style="width: 100%; background-color: transparent"
      >
        <el-table-column label="轴" prop="axis"> </el-table-column>
        <el-table-column
          label="关注点1速度谱能量"
          prop="spdfocus1"
        ></el-table-column>
        <el-table-column
          label="关注点2速度谱能量"
          prop="spdfocus2"
        ></el-table-column>
        <el-table-column
          label="关注点3速度谱能量"
          prop="spdfocus3"
        ></el-table-column>
        <el-table-column
          label="关注点4速度谱能量"
          prop="spdfocus4"
        ></el-table-column>
        <el-table-column
          label="关注点5速度谱能量"
          prop="spdfocus5"
        ></el-table-column>
        <el-table-column
          label="关注点6速度谱能量"
          prop="spdfocus6"
        ></el-table-column>
        <el-table-column
          label="关注点7速度谱能量"
          prop="spdfocus7"
        ></el-table-column>
        <el-table-column
          label="关注点8速度谱能量"
          prop="spdfocus8"
        ></el-table-column>
        <el-table-column
          label="关注带1速度谱能量"
          prop="spdfollow1"
        ></el-table-column>
        <el-table-column
          label="关注带2速度谱能量"
          prop="spdfollow2"
        ></el-table-column>
        <el-table-column
          label="关注带3速度谱能量"
          prop="spdfollow3"
        ></el-table-column>
        <el-table-column
          label="关注带4速度谱能量"
          prop="spdfollow4"
        ></el-table-column>
        <el-table-column
          label="关注带5速度谱能量"
          prop="spdfollow5"
        ></el-table-column>
        <template #empty>
          <el-empty description="没有数据" />
        </template>
      </el-table>
    </el-card>

    <!-- <el-main>
        <router-view></router-view>
      </el-main> -->
  </div>
  <!-- </el-container> -->
</template>

<script setup>
import HorizontalBar from "./data/HorizontalBar.vue";

import { ref, onMounted } from "vue";
import { ElNotification } from 'element-plus'

import { getAnalysisI } from "../api/analysis";

import { BorderBox11 as DvBorderBox11 } from "@kjgl77/datav-vue3";

import { useRouter } from "vue-router";
const router = useRouter();

const handleClick = () => {
  router.push("/admin");
};

const value = ref(1);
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
  } else if (val === 1) {
    router.push("/data/analysis");
  } else if (val === 2) {
    router.push("/data/offline");
  }else if (val === 3) {
    router.push("/data/phm");
  }
};

const data1_x = ref({});
const data1_y = ref({});
const data1_z = ref({});
const data2_x = ref({});
const data2_y = ref({});
const data2_z = ref({});
const data3_x = ref({});
const data3_y = ref({});
const data3_z = ref({});

const data1 = ref([]);
const data2 = ref([]);
const data3 = ref([]);

const res = ref([]);
const tmp = ref(null);
const createtime = ref(null);

import { zrUtil } from "echarts";

const loadData = async () => {
  let res = await getAnalysisI();
    console.log(res.data[0]);

    createtime.value = res.data[0].createtime.replace("T", " ");

  data1_x.value.inner = res.data[0].xinner;
  data1_x.value.outer = res.data[0].xouter;
  data1_x.value.rolling = res.data[0].xrolling;
  data1_x.value.holder = res.data[0].xholder;
  data1_x.value.leaf1 = res.data[0].xleaf1;
  data1_x.value.leaf2 = res.data[0].xleaf2;
  data1_x.value.leaf3 = res.data[0].xleaf3;
  data1_x.value.leaf4 = res.data[0].xleaf4;
  data1_x.value.accmax = res.data[0].xaccmax;
  data1_x.value.acctotal = res.data[0].xacctotal;
  data1_x.value.spdmax = res.data[0].xspdmax;
  data1_x.value.spdtotal = res.data[0].xspdtotal;
  data1_x.value.axis = "X轴";

  data1.value[0] = data1_x.value;

  console.log(data1_x.value.accmax);
  console.log(res.data[0].xaccmax);
  console.log(data1.value[0].accmax);

  data1_y.value.inner = res.data[0].yinner;
  data1_y.value.outer = res.data[0].youter;
  data1_y.value.rolling = res.data[0].yrolling;
  data1_y.value.holder = res.data[0].yholder;
  data1_y.value.leaf1 = res.data[0].yleaf1;
  data1_y.value.leaf2 = res.data[0].yleaf2;
  data1_y.value.leaf3 = res.data[0].yleaf3;
  data1_y.value.leaf4 = res.data[0].yleaf4;
  data1_y.value.accmax = res.data[0].yaccmax;
  data1_y.value.acctotal = res.data[0].yacctotal;
  data1_y.value.spdmax = res.data[0].yspdmax;
  data1_y.value.spdtotal = res.data[0].yspdtotal;
  data1_y.value.axis = "Y轴";

  data1.value[1] = data1_y.value;

  console.log(data1_y.value.accmax);
  console.log(res.data[0].yaccmax);
  console.log(data1.value[1].accmax);

  data1_z.value.inner = res.data[0].zinner;
  data1_z.value.outer = res.data[0].zouter;
  data1_z.value.rolling = res.data[0].zrolling;
  data1_z.value.holder = res.data[0].zholder;
  data1_z.value.leaf1 = res.data[0].zleaf1;
  data1_z.value.leaf2 = res.data[0].zleaf2;
  data1_z.value.leaf3 = res.data[0].zleaf3;
  data1_z.value.leaf4 = res.data[0].zleaf4;
  data1_z.value.accmax = res.data[0].zaccmax;
  data1_z.value.acctotal = res.data[0].zacctotal;
  data1_z.value.spdmax = res.data[0].zspdmax;
  data1_z.value.spdtotal = res.data[0].zspdtotal;
  data1_z.value.axis = "Z轴";

  data1.value[2] = data1_z.value;

  console.log(data1_z.value.accmax);
  console.log(res.data[0].zaccmax);
  console.log(data1.value[2].accmax);

  data2_x.value.accfocus1 = res.data[0].xaccfocus1;
  data2_x.value.accfocus2 = res.data[0].xaccfocus2;
  data2_x.value.accfocus3 = res.data[0].xaccfocus3;
  data2_x.value.accfocus4 = res.data[0].xaccfocus4;
  data2_x.value.accfocus5 = res.data[0].xaccfocus5;
  data2_x.value.accfocus6 = res.data[0].xaccfocus6;
  data2_x.value.accfocus7 = res.data[0].xaccfocus7;
  data2_x.value.accfocus8 = res.data[0].xaccfocus8;
  data2_x.value.accfollow1 = res.data[0].xaccfollow1;
  data2_x.value.accfollow2 = res.data[0].xaccfollow2;
  data2_x.value.accfollow3 = res.data[0].xaccfollow3;
  data2_x.value.accfollow4 = res.data[0].xaccfollow4;
  data2_x.value.accfollow5 = res.data[0].xaccfollow5;
  data2_x.value.axis = "X轴";

  data2.value[0] = data2_x.value;

  data2_y.value.accfocus1 = res.data[0].yaccfocus1;
  data2_y.value.accfocus2 = res.data[0].yaccfocus2;
  data2_y.value.accfocus3 = res.data[0].yaccfocus3;
  data2_y.value.accfocus4 = res.data[0].yaccfocus4;
  data2_y.value.accfocus5 = res.data[0].yaccfocus5;
  data2_y.value.accfocus6 = res.data[0].yaccfocus6;
  data2_y.value.accfocus7 = res.data[0].yaccfocus7;
  data2_y.value.accfocus8 = res.data[0].yaccfocus8;
  data2_y.value.accfollow1 = res.data[0].yaccfollow1;
  data2_y.value.accfollow2 = res.data[0].yaccfollow2;
  data2_y.value.accfollow3 = res.data[0].yaccfollow3;
  data2_y.value.accfollow4 = res.data[0].yaccfollow4;
  data2_y.value.accfollow5 = res.data[0].yaccfollow5;
  data2_y.value.axis = "Y轴";

  data2.value[1] = data2_y.value;

  data2_z.value.accfocus1 = res.data[0].zaccfocus1;
  data2_z.value.accfocus2 = res.data[0].zaccfocus2;
  data2_z.value.accfocus3 = res.data[0].zaccfocus3;
  data2_z.value.accfocus4 = res.data[0].zaccfocus4;
  data2_z.value.accfocus5 = res.data[0].zaccfocus5;
  data2_z.value.accfocus6 = res.data[0].zaccfocus6;
  data2_z.value.accfocus7 = res.data[0].zaccfocus7;
  data2_z.value.accfocus8 = res.data[0].zaccfocus8;
  data2_z.value.accfollow1 = res.data[0].zaccfollow1;
  data2_z.value.accfollow2 = res.data[0].zaccfollow2;
  data2_z.value.accfollow3 = res.data[0].zaccfollow3;
  data2_z.value.accfollow4 = res.data[0].zaccfollow4;
  data2_z.value.accfollow5 = res.data[0].zaccfollow5;
  data2_z.value.axis = "Z轴";

  data2.value[2] = data2_z.value;

  data3_x.value.spdfocus1 = res.data[0].xspdfocus1;
  data3_x.value.spdfocus2 = res.data[0].xspdfocus2;
  data3_x.value.spdfocus3 = res.data[0].xspdfocus3;
  data3_x.value.spdfocus4 = res.data[0].xspdfocus4;
  data3_x.value.spdfocus5 = res.data[0].xspdfocus5;
  data3_x.value.spdfocus6 = res.data[0].xspdfocus6;
  data3_x.value.spdfocus7 = res.data[0].xspdfocus7;
  data3_x.value.spdfocus8 = res.data[0].xspdfocus8;
  data3_x.value.spdfollow1 = res.data[0].xspdfollow1;
  data3_x.value.spdfollow2 = res.data[0].xspdfollow2;
  data3_x.value.spdfollow3 = res.data[0].xspdfollow3;
  data3_x.value.spdfollow4 = res.data[0].xspdfollow4;
  data3_x.value.spdfollow5 = res.data[0].xspdfollow5;
  data3_x.value.axis = "X轴";

  data3.value[0] = data3_x.value;

  data3_y.value.spdfocus1 = res.data[0].yspdfocus1;
  data3_y.value.spdfocus2 = res.data[0].yspdfocus2;
  data3_y.value.spdfocus3 = res.data[0].yspdfocus3;
  data3_y.value.spdfocus4 = res.data[0].yspdfocus4;
  data3_y.value.spdfocus5 = res.data[0].yspdfocus5;
  data3_y.value.spdfocus6 = res.data[0].yspdfocus6;
  data3_y.value.spdfocus7 = res.data[0].yspdfocus7;
  data3_y.value.spdfocus8 = res.data[0].yspdfocus8;
  data3_y.value.spdfollow1 = res.data[0].yspdfollow1;
  data3_y.value.spdfollow2 = res.data[0].yspdfollow2;
  data3_y.value.spdfollow3 = res.data[0].yspdfollow3;
  data3_y.value.spdfollow4 = res.data[0].yspdfollow4;
  data3_y.value.spdfollow5 = res.data[0].yspdfollow5;
  data3_y.value.axis = "Y轴";

  data3.value[1] = data3_y.value;

  data3_z.value.spdfocus1 = res.data[0].zspdfocus1;
  data3_z.value.spdfocus2 = res.data[0].zspdfocus2;
  data3_z.value.spdfocus3 = res.data[0].zspdfocus3;
  data3_z.value.spdfocus4 = res.data[0].zspdfocus4;
  data3_z.value.spdfocus5 = res.data[0].zspdfocus5;
  data3_z.value.spdfocus6 = res.data[0].zspdfocus6;
  data3_z.value.spdfocus7 = res.data[0].zspdfocus7;
  data3_z.value.spdfocus8 = res.data[0].zspdfocus8;
  data3_z.value.spdfollow1 = res.data[0].zspdfollow1;
  data3_z.value.spdfollow2 = res.data[0].zspdfollow2;
  data3_z.value.spdfollow3 = res.data[0].zspdfollow3;
  data3_z.value.spdfollow4 = res.data[0].zspdfollow4;
  data3_z.value.spdfollow5 = res.data[0].zspdfollow5;
  data3_z.value.axis = "Z轴";

  data3.value[2] = data3_z.value;

  console.log(data1.value);
  console.log(data2.value);
  console.log(data3.value);
};

loadData();

// setInterval(loadData, 125);

onMounted(() => {
  ElNotification({
    title: '提示',
    message: '设备离线中',
    type: 'info',
  })
});

</script>

<style lang="scss" scoped>
// .layout-container {
//   height: 100vh;
// }

.page-container {
  box-sizing: border-box;
  background: transparent;

  .header {
    display: flex;
    align-items: center;
    justify-content: space-between;
  }
}

.el-card {
  border: none;
}

.select {
  width: 100px;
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
// .el-header .text {
//   flex: 1;
//   text-align: center;
// }
.border_set {
  border-radius: 10px;
}

.el-table {
  --el-table-border-color: transparent;
  --el-table-border: none;
  --el-table-text-color: #fff;
  --el-table-header-text-color: #fff;
  --el-table-row-hover-bg-color: transparent;
  --el-table-current-row-bg-color: transparent;
  --el-table-header-bg-color: transparent;
  --el-table-bg-color: transparent;
  --el-table-tr-bg-color: rgba(80, 80, 80, 0.6);
  --el-table-expanded-cell-bg-color: transparent;
}

.el-table {
  border-radius: 10px; /* Set desired border-radius for the table */
}

.el-table__header-wrapper {
  border-radius: 10px 10px 10px 10px; /* Top-left rounded corners for header */
}

.el-table__empty-block {
  border-radius: 10px; /* Apply rounded corners to empty message block */
}
</style>
