//axios封装
import axios from 'axios';
const runtimeHost = typeof window !== 'undefined' ? window.location.hostname : 'localhost';
const runtimeProtocol = typeof window !== 'undefined' ? window.location.protocol : 'http:';
//创建axios实例
const Service = axios.create({
	baseURL: `${runtimeProtocol}//${runtimeHost}:8089`,
	withCredentials: true,
});
Service.defaults.withCredentials = true;

// 请求拦截器
Service.interceptors.request.use((config) => {
	// console.log('请求拦截器成功')
	return config // 必须返回配置
},(error) => {
	return Promise.reject(error)
})

// 响应拦截器
Service.interceptors.response.use(
	(response) => {
		return response.data
	},
	(error) => {
		return Promise.reject(error)
	}
)

export default Service