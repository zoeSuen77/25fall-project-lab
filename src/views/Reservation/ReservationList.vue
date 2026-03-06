<template>
  <el-card>
    <div style="display: flex; justify-content: space-between; align-items: center">
      <h2>预约记录</h2>
      <div>
        <!-- ✅ 只有老师能看到“新建预约” -->
        <el-button
          v-if="role === 1"
          type="primary"
          @click="$router.push('/reservations/create')"
        >
          新建预约
        </el-button>

        <!-- ✅ 只有管理员能看到“审批中心” -->
        <el-button
          v-if="role === 2"
          type="warning"
          @click="$router.push('/reservations/approval')"
        >
          审批中心
        </el-button>
      </div>
    </div>

    <el-table :data="reservations" border style="margin-top: 20px">
      <el-table-column prop="title" label="预约标题" />
      <el-table-column prop="labId" label="实验室 ID" />
      <el-table-column prop="startTime" label="开始时间" />
      <el-table-column prop="endTime" label="结束时间" />
      <el-table-column prop="status" label="状态" :formatter="formatStatus" />
      <el-table-column label="操作" width="160">
        <template #default="{ row }">
          <el-button size="small" @click="viewDetail(row)">详情</el-button>

          <!-- ✅ 取消按钮（只允许当前用户取消自己的预约 & 状态=待审核） -->
          <el-button
            size="small"
            type="danger"
            v-if="row.status === 0 && row.userId === user.id"
            @click="cancel(row)"
          >
            取消
          </el-button>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../../utils/request'
import { getCurrentUser } from "../../utils/auth";


const router = useRouter()
const reservations = ref([])
const role = ref(null);


  const user = getCurrentUser();
role.value = user ? parseInt(user.role) : null;

const formatStatus = (_, __, status) => {
  return {
    0: '待审核',
    1: '已通过',
    2: '已拒绝',
    3: '已取消'
  }[status] || '未知'
}

const load = async () => {
  try {

       const res = await request.get('/reservations') 
    reservations.value = res
  } catch (e) {
    ElMessage.error('加载失败')
  }
}

const cancel = async (row) => {
  ElMessageBox.confirm('确认取消该预约吗？', '提示', {
    type: 'warning'
  }).then(async () => {
    try {
await request.put(`/reservations/cancel/${row.id}`);
      ElMessage.success('已取消')
      load()
    } catch (e) {
      ElMessage.error('取消失败')
    }
  })
}

const viewDetail = (row) => {
  router.push(`/reservations/${row.id}`)
}

onMounted(load)
</script>
