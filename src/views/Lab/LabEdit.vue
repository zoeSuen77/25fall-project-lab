<!-- LabEdit.vue -->
<template>
  <el-card>
    <h2>编辑实验室</h2>
    <el-form :model="form" label-width="100px">
      <el-form-item label="名称">
        <el-input v-model="form.name" />
      </el-form-item>
      <el-form-item label="楼栋">
        <el-input v-model="form.building" />
      </el-form-item>
      <el-form-item label="教室">
        <el-input v-model="form.room" />
      </el-form-item>
      <el-form-item label="容量">
        <el-input-number v-model="form.capacity" :min="1" />
      </el-form-item>
      <el-form-item label="状态">
        <el-select v-model="form.status">
          <el-option label="启用" :value="1" />
          <el-option label="停用" :value="0" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="submit">保存修改</el-button>
        <el-button @click="router.back()">取消</el-button>
      </el-form-item>
    </el-form>
  </el-card>
</template>

<script setup>
import { ref, onMounted } from "vue";
import request from "../../utils/request";
import { useRouter, useRoute } from "vue-router";
import { ElMessage } from "element-plus";

const router = useRouter();
const route = useRoute();
const form = ref({});

const loadData = async () => {
  try {
    const res = await request.get(`/labs/${route.params.id}`);
    form.value = res;
  } catch (e) {
    ElMessage.error("加载失败");
  }
};

const submit = async () => {
  try {
    await request.put(`/labs/${form.value.id}`, form.value); // 带上 id
    ElMessage.success("修改成功");
    router.push("/labs");
  } catch (e) {
    ElMessage.error("保存失败");
  }
};


onMounted(loadData);
</script>
