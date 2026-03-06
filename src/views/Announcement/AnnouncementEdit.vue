<!-- AnnouncementEdit.vue -->
<template>
  <el-card>
    <h2>{{ isEdit ? '编辑公告' : '发布公告' }}</h2>
    <el-form :model="form" label-width="100px">
      <el-form-item label="标题">
        <el-input v-model="form.title" />
      </el-form-item>

      <el-form-item label="内容">
        <el-input
          type="textarea"
          v-model="form.content"
          rows="10"
          placeholder="支持富文本（HTML）"
        />
      </el-form-item>

      <el-form-item label="是否置顶">
        <el-switch v-model="form.pinned" />
      </el-form-item>

      <el-form-item label="状态">
        <el-radio-group v-model="form.status">
          <el-radio :label="1">发布</el-radio>
          <el-radio :label="0">草稿</el-radio>
        </el-radio-group>
      </el-form-item>

      <el-form-item>
        <el-button type="primary" @click="submit">提交</el-button>
      </el-form-item>
    </el-form>
  </el-card>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import request from '../../utils/request'
import { ElMessage } from 'element-plus'

const route = useRoute()
const router = useRouter()

const isEdit = ref(false)
const form = ref({
  title: '',
  content: '',
  pinned: false,
  status: 1,
  publisherId: JSON.parse(localStorage.getItem('user'))?.id
})

onMounted(async () => {
  if (route.params.id) {
    isEdit.value = true
    const res = await request.get(`/notices/${route.params.id}`)
    form.value = res
  }
})

const submit = async () => {
  try {
    if (isEdit.value) {
      await request.put('/notices', form.value)
    } else {
      await request.post('/notices', form.value)
    }
    ElMessage.success('保存成功')
    router.push('/announcements')
  } catch (err) {
    ElMessage.error('保存失败')
  }
}
</script>
