<!-- LabCreate.vue -->
<template>
  <el-card>
    <h2>新建实验室</h2>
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
        <el-button type="primary" @click="submit">提交</el-button>
        <el-button @click="router.back()">取消</el-button>
      </el-form-item>
    </el-form>
  </el-card>
</template>

<script setup>
import { ref } from "vue";
import request from "../../utils/request";
import { useRouter } from "vue-router";
import { ElMessage } from "element-plus";

const router = useRouter();
const form = ref({
  name: "",
  building: "",
  room: "",
  capacity: 0,
  status: 1
});

const submit = async () => {
  try {
    await request.post("/labs", form.value);
    ElMessage.success("新建成功");
    router.push("/labs");
  } catch (e) {
    ElMessage.error("提交失败");
  }
};
</script>
