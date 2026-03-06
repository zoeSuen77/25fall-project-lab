<template>
  <el-card v-if="reservation">
    <h2>预约详情</h2>

    <el-descriptions :column="1" border>
      <el-descriptions-item label="预约标题">{{ reservation.title }}</el-descriptions-item>
      <el-descriptions-item label="用途">{{ reservation.purpose }}</el-descriptions-item>
      <el-descriptions-item label="实验室 ID">{{ reservation.labId }}</el-descriptions-item>
      <el-descriptions-item label="开始时间">{{ formatDate(reservation.startTime) }}</el-descriptions-item>
      <el-descriptions-item label="结束时间">{{ formatDate(reservation.endTime) }}</el-descriptions-item>
      <el-descriptions-item label="状态">{{ formatStatus(reservation.status) }}</el-descriptions-item>
      <el-descriptions-item label="审批人 ID">{{ reservation.approverId || '暂无' }}</el-descriptions-item>
      <el-descriptions-item label="审批备注">{{ reservation.approvalRemark || '暂无' }}</el-descriptions-item>
    </el-descriptions>
    
    <el-button style="margin-top: 20px" type="primary" @click="$router.back()">返回</el-button>
  </el-card>
</template>

<script setup>
import { ref, onMounted } from "vue";
import { useRoute } from "vue-router";
import request from "../../utils/request";
import dayjs from "dayjs";
import { ElMessage } from "element-plus";

const route = useRoute();
const reservation = ref(null);

// 状态格式化函数
const formatStatus = (status) => {
  return {
    0: "待审核",
    1: "已通过",
    2: "已拒绝",
    3: "已取消"
  }[status] || "未知";
};

const formatDate = (datetime) => {
  return dayjs(datetime).format("YYYY-MM-DD HH:mm:ss");
};

onMounted(async () => {
  const id = route.params.id;
  try {
    const res = await request.get(`/reservations/${id}`);
    reservation.value = res;
  } catch (e) {
    ElMessage.error("获取预约详情失败");
  }
});
</script>
