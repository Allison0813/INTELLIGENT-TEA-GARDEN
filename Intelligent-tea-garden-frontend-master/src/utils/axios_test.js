// import axios from 'axios'
 
// // axios 全局默认值
// axios.defaults.baseURL = '/';
// axios.defaults.headers.post['Content-Type'] = 'application/x-www-form-urlencoded';
 
// // 添加请求拦截器
// axios.interceptors.request.use(function(config) {
 
//     // 无需带token的请求路径，正则校验（/public 和 /login 开头的api 无需token ）
//     let publicPath = [/^\/public/, /^\/login/]
//         // 是否是公开接口（公开接口无需token）
//     let isPublic = false
//         // 判断当前api是否是公开接口
//     publicPath.map((path) => {
//             isPublic = isPublic || path.test(config.url)
//         })
//         // 从sessionStorage中获取token
//     const token = sessionStorage.getItem('token')
//     if (!isPublic && token) {
//         // 若当前api不是公开接口，并且token存在，则向headers中添加token
//         config.headers.Authorization = 'Bearer ' + token
//     }
 
 
//     // 对get请求的参数全部进行URL编码
//     let url = config.url
 
//     if (config.method === 'get' && config.params) {
//         url += '?'
//         let keys = Object.keys(config.params)
//         for (let key of keys) {
//             url += `${key}=${encodeURIComponent(config.params[key])}&`
//         }
//         url = url.substring(0, url.length - 1)
//         config.params = {}
//     }
//     config.url = url
 
//     return config;
// }, function(error) {
//     // 对请求错误做些什么
//     return Promise.reject(error);
// });
 
// // 添加响应拦截器
// axios.interceptors.response.use(function(response) {
//     // 对响应数据做点什么
//     return response;
// }, function(error) {
//     // 对响应错误做点什么
//     return Promise.reject(error);
// });

// import axios from "axios";

// const service = axios.create({
//   baseURL: "http://localhost:8089",
//   timeout: 5000,
// });

// // 请求拦截器
// service.interceptors.request.use(
//   (config) => {
//     config.headers.icode = "input you icode";
//     return config; // 必须返回配置
//   },
//   (error) => {
//     return Promise.reject(error);
//   }
// );

// // 响应拦截器
// service.interceptors.response.use((response) => {
//   const { success, message, data } = response.data;
//   //   要根据success的成功与否决定下面的操作
//   if (success) {
//     return data;
//   } else {
//     return Promise.reject(new Error(message));
//   }
// });

// export default service;



//定制请求的实例

//导入axios  npm install axios
import axios from 'axios';
import { ElMessage } from "element-plus";
//定义一个变量,记录公共的前缀  ,  baseURL
const baseURL = "http://localhost:8089";
// const baseURL = "http://192.168.3.135:5000";
// const baseURL = "http://192.168.3.241:5000";
// const baseURL = "http://localhost:8080";
const instance = axios.create({baseURL})


//添加响应拦截器
instance.interceptors.response.use(
  result => {
    // if (result.data.code === 0){
      return result.data;
    // }
    
    //alert(result.data.msg ? result.data.msg : '服务异常')
    ElMessage.error(result.data.msg ? result.data.msg : '服务异常');
    return Promise.reject(result.data);
  },
  
  
    err=>{
        ElMessage.error("服务异常");
        return Promise.reject(err);//异步的状态转化成失败的状态
    }
)

export default instance;