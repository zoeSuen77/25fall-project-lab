<template>
  <el-card>
    <div style="display: flex; justify-content: space-between; align-items: center;">
      <h2>公告列表</h2>
      <!-- ✅ 只有管理员能看到 -->
      <el-button
        v-if="role === 2"
        type="primary"
        @click="$router.push('/announcements/edit')"
      >
        发布公告
      </el-button>
    </div>

    <el-table :data="notices" border stripe style="margin-top: 20px;">
      <el-table-column prop="title" label="标题" />
      <el-table-column prop="pinned" label="置顶" :formatter="formatPinned" width="80" />
      <el-table-column prop="status" label="状态" :formatter="formatStatus" width="100" />
      <el-table-column prop="createdAt" label="发布时间" width="180" />
      <el-table-column label="操作" width="180">
        <template #default="{ row }">
          <el-button size="small" type="primary" @click="goDetail(row.id)">
            查看
          </el-button>
          <!-- ✅ 只有管理员能编辑 -->
          <el-button v-if="role === 2" size="small" @click="goEdit(row.id)">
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
import { getCurrentUser } from "../../utils/auth"; // ✅ 新增


const router = useRouter();
const notices = ref([]);
const role = ref(null);

const load = async () => {
  notices.value = await request.get("/notices");
  const user = getCurrentUser();
  role.value = user ? parseInt(user.role) : null;
};

onMounted(load);

const formatPinned = (row) => (row.pinned ? "是" : "否");
const formatStatus = (row) => (row.status === 1 ? "已发布" : "草稿");

const goDetail = (id) => router.push(`/announcements/${id}`);
const goEdit = (id) => router.push(`/announcements/edit/${id}`);
</script>
