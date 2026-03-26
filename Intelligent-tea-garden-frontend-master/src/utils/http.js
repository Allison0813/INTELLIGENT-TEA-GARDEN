//定制请求的实例

//导入axios  npm install axios
import axios from 'axios';
import { ElMessage } from "element-plus";
//定义一个变量,记录公共的前缀  ,  baseURL
const runtimeHost = typeof window !== 'undefined' ? window.location.hostname : 'localhost';
const runtimeProtocol = typeof window !== 'undefined' ? window.location.protocol : 'http:';
const baseURL = `${runtimeProtocol}//${runtimeHost}:8089`;
const instance = axios.create({ baseURL })


//添加响应拦截器
instance.interceptors.response.use(
    result => {
        if (result.data.code === 0){
            return result.data;
        }
        // ElMessage.error(result.data.msg ? result.data.msg : '服务异常');---------------注释2025.2.9
        return Promise.reject(result.data);
    },


    err=>{
        // ElMessage.error("服务异常");-----------------------------------------------注释2025.2.9
        return Promise.reject(err);//异步的状态转化成失败的状态
    }
)

export default instance;