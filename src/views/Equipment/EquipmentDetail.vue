<template>
  <el-card>
    <h2>设备详情</h2>
    <el-descriptions :column="2" border>
      <el-descriptions-item label="设备名称">{{ data.name }}</el-descriptions-item>
      <el-descriptions-item label="型号">{{ data.model }}</el-descriptions-item>
      <el-descriptions-item label="规格">{{ data.specification }}</el-descriptions-item>
      <el-descriptions-item label="状态">{{ formatStatus(data.status) }}</el-descriptions-item>
      <el-descriptions-item label="生产商">{{ data.manufacturer }}</el-descriptions-item>
      <el-descriptions-item label="所在实验室">{{ data.labId }}</el-descriptions-item>
    </el-descriptions>
    <el-button style="margin-top: 20px;" @click="router.back()">返回</el-button>
  </el-card>
</template>

<script setup>
import { ref, onMounted } from "vue";
import request from "../../utils/request";
import { useRoute, useRouter } from "vue-router";
import { ElMessage } from "element-plus";

const route = useRoute();
const router = useRouter();
const data = ref({});

const formatStatus = (status) => ({
  1: "可用",
  2: "维修中",
  3: "报废"
}[status] || "未知");

onMounted(async () => {
  try {
    const res = await request.get(`/equipment/${route.params.id}`);
    data.value = res;
  } catch (e) {
    ElMessage.error("加载失败");
  }
});
</script>
