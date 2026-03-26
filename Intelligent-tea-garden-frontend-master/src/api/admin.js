//AdminView使用的api
import admin from './request'

//退出登录
const logoutApi = (data={}) => {
    return admin.post({
        url:'/api/user/logout',
        data
    })
}

//根据用户传入的问题进行Ai回答(回答结果全部生成完再返回)
const aichatApi = (data) => {
    return admin.post({
        url:'/api/aiAssistant/aichat',
        data
    })
}

export default {
    logoutApi,
    aichatApi
}


// // 模拟数据
// import Mock from 'mockjs';
// import userMock from '@/utils/userMock.js';
// Mock.mock('http://localhost:8089/api/user/logout', 'post', userMock.logout);
// Mock.mock('http://localhost:8089/api/aiAssistant/aichat', 'post', userMock.chat);
// // 模拟数据
