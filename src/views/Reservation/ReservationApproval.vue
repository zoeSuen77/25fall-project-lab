<template>
  <el-card>
    <h2>预约审批中心</h2>

    <el-table :data="reservations" border style="margin-top: 20px">
      <el-table-column prop="title" label="标题" />
      <el-table-column prop="labId" label="实验室 ID" />
      <el-table-column prop="startTime" label="开始时间" />
      <el-table-column prop="endTime" label="结束时间" />
      <el-table-column label="操作" width="240">
        <template #default="{ row }">
          <el-button type="success" @click="openApproveDialog(row)">通过</el-button>
          <el-button type="danger" @click="openRejectDialog(row)">拒绝</el-button>
          <el-button type="info" @click="goDetail(row.id)">详情</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 审批对话框 -->
    <el-dialog v-model="dialogVisible" :title="dialogMode === 'approve' ? '审批通过' : '审批拒绝'" width="400px">
      <el-form :model="approvalForm">
        <el-form-item label="备注">
          <el-input type="textarea" v-model="approvalForm.remark" placeholder="填写审批备注" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitApproval">确认</el-button>
      </template>
    </el-dialog>
  </el-card>
</template>

<script setup>
import { ref, onMounted } from "vue";
import { useRouter } from "vue-router";
import request from "../../utils/request";
import { ElMessage } from "element-plus";

const reservations = ref([]);
const router = useRouter();

// 当前操作行
const currentReservation = ref(null);

// 审批弹窗
const dialogVisible = ref(false);
const dialogMode = ref("approve"); // approve / reject
const approvalForm = ref({
  remark: ""
});

// 加载待审批预约
const loadData = async () => {
  try {
    const res = await request.get("/reservations/pending");
    reservations.value = res;
  } catch (e) {
    ElMessage.error("加载失败");
  }
};

const openApproveDialog = (row) => {
  currentReservation.value = row;
  dialogMode.value = "approve";
  approvalForm.value.remark = "";
  dialogVisible.value = true;
};

const openRejectDialog = (row) => {
  currentReservation.value = row;
  dialogMode.value = "reject";
  approvalForm.value.remark = "";
  dialogVisible.value = true;
};

const submitApproval = async () => {
  const { remark } = approvalForm.value;
  const id = currentReservation.value.id;
  const approverId = JSON.parse(localStorage.getItem("user"))?.id || 1;

  try {
    if (dialogMode.value === "approve") {
      await request.put(`/reservations/approve/${id}`, { remark, approverId });
      ElMessage.success("已通过该预约");
    } else {
      await request.put(`/reservations/reject/${id}`, { remark, approverId });
      ElMessage.success("已拒绝该预约");
    }
    dialogVisible.value = false;
    loadData();
  } catch (e) {
    ElMessage.error("审批失败");
  }
};

const goDetail = (id) => {
  router.push(`/reservations/${id}`);
};

onMounted(loadData);
</script>
