<template>
  <el-card>
    <div style="display: flex; justify-content: space-between; align-items: center;">
      <h2>实验室列表</h2>
      <!-- ✅ 只有管理员能看到新建按钮 -->
<el-button v-if="role === 2" type="primary" @click="goToCreate">新建实验室</el-button>
    </div>

    <el-table :data="labs" style="margin-top: 20px" border>
      <el-table-column prop="name" label="实验室名称" />
      <el-table-column prop="building" label="楼栋" />
      <el-table-column prop="room" label="教室" />
      <el-table-column prop="capacity" label="容量" />
      <el-table-column
        prop="status"
        label="状态"
        :formatter="formatStatus"
      />
      <el-table-column label="操作" width="200">
        <template #default="scope">
          <el-button size="small" @click="viewLab(scope.row)">详情</el-button>
          <!-- ✅ 编辑按钮也只有管理员能看到 -->
          <el-button v-if="role === 2" size="small" type="primary" @click="editLab(scope.row)">
            编辑
          </el-button>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>

<script setup>
import { ref, onMounted } from "vue";
import { useRouter } from "vue-router";
import request from "../../utils/request";
import { ElMessage } from "element-plus";
import { getCurrentUser } from "../../utils/auth";


const labs = ref([]);
const router = useRouter();
const role = ref(null);


const load = async () => {
  try {
    labs.value = await request.get("/labs");


  const user = getCurrentUser();

  role.value = user ? parseInt(user.role) : null;
  } catch (e) {
    ElMessage.error("加载失败，请重新登录");
    router.push("/login");
  }
};
onMounted(load);


const formatStatus = (row, column, value) => {
  return value === 1 ? "启用" : "停用";
};

const viewLab = (lab) => {
  router.push(`/labs/${lab.id}`);
};

const editLab = (lab) => {
  router.push(`/labs/edit/${lab.id}`);
};

const goToCreate = () => {
  router.push("/labs/create");
};


</script>
