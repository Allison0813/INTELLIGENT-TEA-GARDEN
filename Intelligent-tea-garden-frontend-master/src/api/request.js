// 常用请求封装
// import {config} from "process";
import Service from "./config";

//封装GET请求
const get = (config) => {
    return Service({
        ...config,
        method:'get',
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded'
        },
    })
}

//封装POST请求
const post = (config) => {
    return Service({
        ...config,
        method:'post',
        headers: {
            'Content-Type': 'application/json'
        },
        data:config.data
    })
}

export default {
    get,
    post
}