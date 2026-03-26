<script setup>
import { Edit, Delete } from "@element-plus/icons-vue";

import { ElMessage, ElMessageBox } from "element-plus";

import { useDeviceStore } from "@/stores/device.js";

import { ref } from "vue";
import {
  getDeviceParamI
} from "@/api/deviceParam.js";

import {
  getDeviceInfoI,
} from "@/api/deviceInfo.js";

const num = ref(123);

const scenarios_options = ref([
  { label: "无人机050201", value: 1 },
  { label: "无人机055033", value: 2 },
  { label: "无人机055033", value: 3 },
]);


const types_options = ref([
  { label: "无人机", value: 1 },
  { label: "智能传感设备", value: 2 },
]);


const boud_options = ref([
  { label: "050201", value: 1 },
  { label: "055033", value: 2 },
  { label: "055034", value: 3 },
  { label: "055035", value: 4 },
  { label: "055036", value: 5 },
  { label: "055037", value: 6 },
  { label: "055038", value: 7 },
  { label: "055039", value: 8 },
  { label: "055040", value: 9 },
]);

const deviceStore = useDeviceStore();

const handleRowClick = (row) => {
  deviceStore.device.deviceid = row.deviceid;
  dialogVisible.value = false;
};

const handleChange = () => {};

//设备信息列表
const deviceInfoList = ref();

const deviceParamList = ref();

const deviceParamData = ref({});

//所属风电场
const windfarmid = ref("");

//用户搜索时选中的发布状态
const state = ref("");

//控制添加分类弹窗
const dialogVisible = ref(false);

const title = ref("");
//分页条数据模型
const page = ref(1); //当前页
const total = ref(20); //总条数
const pageSize = ref(10); //每页条数

//当每页条数发生了变化，调用此函数
const onSizeChange = (size) => {
  pageSize.value = size;
  getDeviceInfo();
};
//当前页码发生变化，调用此函数
const onCurrentChange = (num) => {
  page.value = num;
  getDeviceInfo();
};


const formatDate = (data) => {
  return data.map((item) => {
    return {
      ...item,
      updatetime: item.updatetime ? item.updatetime.replace("T", " ") : null,
      createtime: item.createtime.replace("T", " "),
    };
  });
};

const getDeviceInfo = async () => {
  let params = {
    page: page.value,
    pageSize: pageSize.value,
    windfarmid: windfarmid.value ? windfarmid.value : null,
    state: state.value ? state.value : null,
  };
  let result = await getDeviceInfoI(params);

  const formatdata = formatDate(result.data.rows);
  deviceInfoList.value = formatdata;
  total.value = result.data.total;
};


const getDeviceParam = async () => {
  let result = await getDeviceParamI();

  const formatdata = formatDate(result.data);
  deviceParamList.value = formatdata;
  deviceParamData.value = deviceParamList.value[0]
  // console.log(formatdata);
  // console.log(deviceParamList.value);
  console.log(deviceParamData.value);
};

getDeviceParam();
getDeviceInfo();
</script>

<template>
  <el-card class="page-container">
    <template #header>
      <div class="header">
        <strong>设备参数设置</strong>
        <div class="header">
          <div style="margin-right: 20px">
            <span>当前选择设备为: </span>
            <el-tag type="primary" size="large"  style="font-size: 15px">{{ deviceStore.device.deviceid }}</el-tag>
          </div>
          <el-button type="primary" @click="dialogVisible = true"
            >更换设备</el-button
          >
        </div>
      </div>
    </template>
    <el-form
      :inline="true"
      class="demo-form-inline"
      label-width="290px"
      size="default"
    >
      <el-form-item label="无人机数量（x1）">
        <el-input-number
          v-model="deviceParamData.follow4end"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="飞行平均高度（x1米）">
        <el-input-number
          v-model="deviceParamData.follow5start"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="传输带宽（x1兆）">
        <el-input-number
          v-model="deviceParamData.follow5end"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="采集速度（x1m/s)">
        <el-input-number
          v-model="deviceParamData.rollers"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="采集时长（x1h）">
        <el-input-number
          v-model="deviceParamData.diameter"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="飞行覆盖范围（x1m)">
        <el-input-number
          v-model="deviceParamData.bearing"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="传感器传感时长（x1h/天）">
        <el-input-number
          v-model="deviceParamData.angle"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="传感器数量（x1）">
        <el-input-number
          v-model="deviceParamData.blades"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      
      <el-form-item label="传感器数据传输速度（x1 m/s）">
        <el-input-number
          v-model="deviceParamData.xaccwarning"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="灌溉时长（x1h）">
        <el-input-number
          v-model="deviceParamData.xaccalarm"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="灌溉频次（x1 次/天）">
        <el-input-number
          v-model="deviceParamData.yaccwarning"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="灌溉目标水位（x1米）">
        <el-input-number
          v-model="deviceParamData.yaccalarm"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="施肥用量（x1吨）">
        <el-input-number
          v-model="deviceParamData.zaccwarning"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="施肥频次（x1次/天）">
        <el-input-number
          v-model="deviceParamData.zaccalarm"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="施肥目标含量（x1 %）">
        <el-input-number
          v-model="deviceParamData.xspdwarning"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="湿度报警门限（x1%）">
        <el-input-number
          v-model="deviceParamData.xspdalarm"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="温度报警门限（x1C）">
        <el-input-number
          v-model="deviceParamData.yspdwarning"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>

      <el-form-item label="水位报警门限（x1%）">
        <el-input-number
          v-model="deviceParamData.yspdalarm"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="干旱报警门限（x1%）">
        <el-input-number
          v-model="deviceParamData.zspdwarning"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="电量报警门限（x100mm/S）">
        <el-input-number
          v-model="deviceParamData.zspdalarm"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="过热预警门限(x100℃)">
        <el-input-number
          v-model="deviceParamData.tempwarning"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="过载报警门限(x100℃)">
        <el-input-number
          v-model="deviceParamData.tempalarm"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="模型分析频次（x1次/天）">
        <el-input-number
          v-model="deviceParamData.xdiswarning"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="模型迭代周期（x1h）">
        <el-input-number
          v-model="deviceParamData.xdisalarm"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="模型自检周期（x1h）">
        <el-input-number
          v-model="deviceParamData.ydiswarning"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="树莓派自检周期（x1h）">
        <el-input-number
          v-model="deviceParamData.ydisalarm"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="边缘网关自检周期（x1h）">
        <el-input-number
          v-model="deviceParamData.zdiswarning"
          :min="0"
          :max="65535"
          @change="handleChange"
        />
      </el-form-item>
      <el-form-item label="采集设备">
        <el-select placeholder="无人机050201" clearable v-model="deviceParamData.scenarios" style="width: 130px">
          <el-option
          v-for="item in scenarios_options"
          :key="item.value"
          :label="item.label"
          :value="item.value"
        ></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="数据来源">
        <el-select placeholder="智能传感设备" clearable v-model="deviceParamData.types" style="width: 130px">
          <el-option
          v-for="item in types_options"
          :key="item.value"
          :label="item.label"
          :value="item.value"
        ></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="茶园编号">
        <el-select placeholder="050201" clearable v-model="deviceParamData.boud" style="width: 100px">
          <el-option
          v-for="item in boud_options"
          :key="item.value"
          :label="item.label"
          :value="item.value"
        ></el-option>
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="onSubmit">设置</el-button>
      </el-form-item>
    </el-form>

    <!-- 更换设备弹窗 -->
    <el-drawer
      v-model="dialogVisible"
      :title="title"
      size="50%"
      :with-header="false"
    >
      <el-form inline>
        <el-form-item label="所属茶园：" width="800">
          <el-select placeholder="请选择" v-model="windfarmid" style="width: 100px">
            <el-option label="01" value="01"></el-option>
            <el-option label="02" value="02"></el-option>
            <el-option label="03" value="03"></el-option>
            <el-option label="04" value="04"></el-option>
            <el-option label="05" value="05"></el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="设备状态：" width="800">
          <el-select placeholder="请选择" v-model="state" style="width: 100px">
            <el-option label="运行中" value="0"></el-option>
            <el-option label="维修中" value="1"></el-option>
            <el-option label="预警中" value="2"></el-option>
            <el-option label="报警中" value="3"></el-option>
            <el-option label="离线中" value="4"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="getDeviceInfo">搜索</el-button>
          <el-button @click="(windfarmid = ''), (state = '')">重置</el-button>
        </el-form-item>
      </el-form>
      <el-table
        :data="deviceInfoList"
        style="width: 100%"
        stripe="true"
        @row-click="handleRowClick"
      >
        <el-table-column
          label="设备编号"
          width="100"
          prop="deviceid"
        ></el-table-column>
        <el-table-column
          label="茶园编号"
          prop="windfarmid"
          width="150"
          align="center"
        ></el-table-column>
        <el-table-column label="运行状态" prop="state" width="120">
          <template #default="{ row }">
            <el-tag type="success" v-if="row.state == '0'">运行中</el-tag>
            <el-tag type="danger" v-else-if="row.state == '1'">维修中</el-tag>
            <el-tag type="warning" v-else-if="row.state == '2'">预警中</el-tag>
            <el-tag type="danger" v-else-if="row.state == '3'">报警中</el-tag>
            <el-tag type="info" v-else-if="row.state == '4'">离线中</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="投入时间" prop="createtime"> </el-table-column>
        <el-table-column label="维修时间" prop="updatetime"> </el-table-column>

        <template #empty>
          <el-empty description="没有数据" />
        </template>
      </el-table>
      <!-- 分页条 -->
      <el-pagination
        v-model:current-page="pageNum"
        v-model:page-size="pageSize"
        :page-sizes="[3, 5, 10, 15]"
        layout="jumper, total, sizes, prev, pager, next"
        background
        :total="total"
        @size-change="onSizeChange"
        @current-change="onCurrentChange"
        style="margin-top: 20px; justify-content: flex-end"
      />
    </el-drawer>
  </el-card>
</template>


<style lang="scss" scoped>
.page-container {
  min-height: 100%;
  box-sizing: border-box;
  border-radius: 15px;

  .header {
    display: flex;
    align-items: center;
    justify-content: space-between;
  }
}

.el-input-number {
  width: 130px; /* Set width to 200px */
}
</style>
