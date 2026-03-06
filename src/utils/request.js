// utils/request.js
import axios from "axios";
import { ElMessage } from "element-plus";


const service = axios.create({
  baseURL: "/api", // 用代理转发，不要写死后端地址
  timeout: 5000,
  withCredentials: true
});

// 请求拦截器：自动带 toke
service.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem("token");
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }

    return config;
  },
  (error) => Promise.reject(error)
);

// ✅ 响应拦截器
service.interceptors.response.use(
  (response) => {


    // 后端用 ApiResponse 包装返回 { code, message, data }
    const res = response.data;

    // 如果后端返回 code=200，直接返回 data
    if (res.code === 200) {
      return res.data;
    }

    // 如果返回错误，统一提示
    return Promise.reject(new Error(res.message || "Error"));
  },
  (error) => {
    // 401 未登录或 token 失效
    if (error.response && error.response.status === 401) {
      localStorage.removeItem("token");
      localStorage.removeItem("user");
      window.location.href = "/login";
    }
    return Promise.reject(error);
  }
);


export default service;
