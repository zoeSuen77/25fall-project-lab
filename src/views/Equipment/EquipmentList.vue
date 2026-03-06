<template>
  <el-card>
    <div style="display: flex; justify-content: space-between; align-items: center;">
      <h2>设备台账列表</h2>
      <el-button type="primary" @click="goToCreate">添加设备</el-button>
    </div>

    <el-table :data="equipmentList" border style="margin-top: 20px;">
      <el-table-column prop="name" label="设备名称" />
      <el-table-column prop="model" label="型号" />
      <el-table-column prop="specification" label="规格" />
      <el-table-column prop="status" label="状态" :formatter="formatStatus" />
      <el-table-column prop="manufacturer" label="生产商" />
      <el-table-column prop="labName" label="所在实验室" />
      <el-table-column label="操作" width="180">
        <template #default="scope">
          <el-button size="small" @click="view(scope.row)">详情</el-button>
          <el-button size="small" type="primary" @click="edit(scope.row)">编辑</el-button>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import request from '../../utils/request';
import { useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';

const equipmentList = ref([]);
const router = useRouter();

const loadEquipment = async () => {
  try {
    const res = await request.get('/equipment');
    equipmentList.value = res;
  } catch (e) {
    ElMessage.error("加载设备失败");
  }
};

const formatStatus = (_, __, value) => {
  return { 1: '可用', 2: '维修中', 3: '报废' }[value] || '未知';
};

const view = row => router.push(`/equipment/${row.id}`);
const edit = row => router.push(`/equipment/edit/${row.id}`);
const goToCreate = () => router.push('/equipment/create');

onMounted(loadEquipment);
</script>
