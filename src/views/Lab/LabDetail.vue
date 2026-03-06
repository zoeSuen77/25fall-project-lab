<!-- LabDetail.vue -->
<template>
  <el-card>
    <h2>实验室详情</h2>
    <el-descriptions :column="2" border>
      <el-descriptions-item label="名称">{{ lab.name }}</el-descriptions-item>
      <el-descriptions-item label="楼栋">{{ lab.building }}</el-descriptions-item>
      <el-descriptions-item label="教室">{{ lab.room }}</el-descriptions-item>
      <el-descriptions-item label="容量">{{ lab.capacity }}</el-descriptions-item>
      <el-descriptions-item label="状态">{{ lab.status === 1 ? "启用" : "停用" }}</el-descriptions-item>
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
const lab = ref({});

onMounted(async () => {
  try {
    const res = await request.get(`/labs/${route.params.id}`);
    lab.value = res;
  } catch (e) {
    ElMessage.error("加载失败");
  }
});
</script>
