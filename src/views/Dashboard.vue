<template>
  <el-card>
    <h2>仪表盘</h2>
    <p>欢迎回来！这里将显示系统概览。</p>
    <el-button type="danger" @click="logout" style="margin-top: 20px">
      退出登录
    </el-button>
  </el-card>
</template>

<script setup>
import { useRouter } from "vue-router";
import { ElMessage } from "element-plus";

const router = useRouter();

const logout = () => {
  // 清除本地存储的登录信息
  localStorage.removeItem("token");
  localStorage.removeItem("user");

  ElMessage.success("已退出登录");

  // 跳转到登录页面
  router.push("/login");
};
</script>
