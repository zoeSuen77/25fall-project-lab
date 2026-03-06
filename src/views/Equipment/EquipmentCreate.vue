<template>
  <el-card>
    <h2>添加设备</h2>
    <el-form :model="form" label-width="100px">
      <el-form-item label="名称">
        <el-input v-model="form.name" />
      </el-form-item>
      <el-form-item label="型号">
        <el-input v-model="form.model" />
      </el-form-item>
      <el-form-item label="规格">
        <el-input v-model="form.specification" />
      </el-form-item>
      <el-form-item label="所属实验室 ID">
        <el-input v-model="form.labId" />
      </el-form-item>
      <el-form-item label="状态">
        <el-select v-model="form.status" placeholder="选择状态">
          <el-option label="可用" :value="1" />
          <el-option label="维修中" :value="2" />
          <el-option label="报废" :value="3" />
        </el-select>
      </el-form-item>
      <el-form-item label="制造商">
        <el-input v-model="form.manufacturer" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="submit">提交</el-button>
        <el-button @click="router.back()">取消</el-button>
      </el-form-item>
    </el-form>
  </el-card>
</template>

<script setup>
import { ref } from "vue"
import { useRouter } from "vue-router"
import request from "../../utils/request"
import { ElMessage } from "element-plus"

const router = useRouter()

const form = ref({
  name: '',
  model: '',
  specification: '',
  labId: '',
  status: 1,
  manufacturer: ''
})

const submit = async () => {
  try {
    await request.post('/equipment', form.value)
    ElMessage.success('添加成功')
    router.push('/equipment')
  } catch (e) {
    console.error("❌ 添加失败:", e)
    ElMessage.error('提交失败')
  }
}
</script>
