//LoginView使用的api


import login from './request'
//登录
const loginApi = (data) => {
    return login.post({
        url:'/api/user/login',
        data
    })
}
//注册
const registerApi = (data) => {
    return login.post({
        url:'/api/user/register',
        data
    })
}

export default {
    loginApi,
    registerApi
}

// // 模拟数据
// import Mock from 'mockjs';
// import userMock from '@/utils/userMock.js';
// Mock.mock('http://localhost:8089/api/user/login', 'post', userMock.login);
// Mock.mock('http://localhost:8089/api/user/register', 'post', userMock.register);
// // 模拟数据

