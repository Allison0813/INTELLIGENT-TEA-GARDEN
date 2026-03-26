//datawiewone使用的api
import request from './request'

//查询所有茶园列表
const listTeagardensApi = () => {
    return request.get({
        url:'/api/teagarden/list',
    })
}

//根茶园编号Tno获取土壤水分和养分 Tno为茶园编号
const soilInfoApi = (Tno) => {
    return request.get({
        url:'/api/soil/information',
        params: { 
            Tno:Tno 
        }
    })
}
//获取土壤湿度
const soilMoistureApi = (data={}) => {
    return request.get({
        url:'/api/iot/SoilMoisture',
    })
}
//获取土壤温度
const soilTemperatureApi = (data={}) => {
    return request.get({
        url:'/api/iot/SoilTemperature',
    })
}

//根据茶园编号查询其各部分的收益名称incomeName和对应利润数值profit
const getIncomeByTnoApi = (Tno) => {
    return request.get({
        url:'/api/income/list',
        params: { 
            Tno: Tno 
        }
    })
}
//改成了不用传入参数直接查询所有昆虫的名字和数量----------------------
const getInsectInfoApi = (data={}) => {
    return request.get({
        url:'/api/insect/information',
    })
}
//获取害虫总数
const sumInsectApi = (data={}) => {
    return request.get({
        url:'/api/insect/sum',
    })
}
//根据种植区编号AreaNo查询灌溉数据
const irrigationdataApi = (AreaNo) => {
    return request.get({
        url:'/api/irrigation/data',
        params:{
            AreaNo:AreaNo
        }
    })
}
//根据种植区编号AreaNo查询编号,面积,状态和距离采摘天数
const plantareaInfoApi = (AreaNo) => {
    return request.get({
        url:'/api/plantarea/information',
        params:{
            AreaNo:AreaNo
        }
    })
}
//根据茶园编号Tno返回茶园编号tno和茶园监测设备数量devicecount
const currentTeagardenDeviceApi = (Tno) => {
    return request.get({
        url:'/api/teagarden/devicecount',
        params:{
            Tno:Tno
        }
    })
}
//改成了不用传入参数直接查询所有所有茶园的产量----------------------
const getTeagardenOutputApi = (data={}) => {
    return request.get({
        url:'/api/teagarden/output',
    })
}
//查询茶园总数
const sumTeagardenApi = (data = {}) => {
    return request.get({
        url:'/api/teagarden/sum',
    })
}
//根据茶园编号查询茶园水位
const getWaterLevelApi = (Tno) => {
    return request.get({
        url:'/api/teagarden/waterlevel',
        params:{
            Tno:Tno
        }
    })
}
//调用返回数字1
const warningStatusOneApi = (data = {}) => {
    return request.get({
        url:'/api/warningStatus/need',
    })
}
//调用返回数字0
const warningStatusZeroApi= (data = {}) => {
    return request.get({
        url:'/api/warningStatus/no',
    })
}
//查询所有种植区列表
const listPlantareasApi = () => {
    return request.get({
        url:'/api/plantarea/list',
    })
}
export default {
    listTeagardensApi,
    soilInfoApi,
    soilMoistureApi,
    soilTemperatureApi,
    getIncomeByTnoApi,
    getInsectInfoApi,
    sumInsectApi,
    irrigationdataApi,
    plantareaInfoApi,
    currentTeagardenDeviceApi,
    getTeagardenOutputApi,
    sumTeagardenApi,
    getWaterLevelApi,
    warningStatusOneApi,
    warningStatusZeroApi,
    listPlantareasApi
}

// // 模拟数据
// import Mock from 'mockjs';
// import userMock from '@/utils/userMock.js';
// Mock.mock(new RegExp('http://localhost:8089/api/soil/information\\?Tno=.*'), 'get', userMock.soilInfo);
// Mock.mock('http://localhost:8089/api/iot/SoilMoisture', 'get', userMock.SoilMoisture);
// Mock.mock('http://localhost:8089/api/iot/SoilTemperature', 'get', userMock.SoilTemperature);
// Mock.mock(new RegExp('http://localhost:8089/api/income/list\\?Tno=.*'), 'get', userMock.getIncomeByTno);
// Mock.mock(new RegExp('http://localhost:8089/api/insect/information\\?InsectNo=.*'), 'get', userMock.getInsectInfo);
// Mock.mock('http://localhost:8089/api/insect/sum', 'get', userMock.sumInsect);
// Mock.mock(new RegExp('http://localhost:8089/api/irrigation/data\\?AreaNo=.*'), 'get', userMock.irrigationdata);
// Mock.mock(new RegExp('http://localhost:8089/api/plantarea/information\\?AreaNo=.*'), 'get', userMock.plantareaInfo);
// Mock.mock(new RegExp('http://localhost:8089/api/teagarden/devicecount\\?Tno=.*'), 'get', userMock.currentTeagardenDevice);
// Mock.mock(new RegExp('http://localhost:8089/api/teagarden/output\\?Tno=.*'), 'get', userMock.getTeagardenOutput);
// Mock.mock('http://localhost:8089/api/teagarden/sum', 'get', userMock.sumTeagarden);
// Mock.mock(new RegExp('http://localhost:8089/api/teagarden/waterlevel\\?Tno=.*'), 'get', userMock.getWaterLevel);
// Mock.mock('http://localhost:8089/api/warningStatus/need', 'get', userMock.warningStatusOne);
// Mock.mock('http://localhost:8089/api/warningStatus/no', 'get', userMock.warningStatusZero);
// // 模拟数据
