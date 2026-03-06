<!-- AnnouncementDetail.vue -->
<template>
  <el-card>
    <h2>{{ notice.title }}</h2>
    <p style="color: gray">发布时间：{{ notice.createdAt }}</p>
    <div v-html="notice.content"></div>
  </el-card>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import request from '../../utils/request'

const notice = ref({})
const route = useRoute()

onMounted(async () => {
  const res = await request.get(`/notices/${route.params.id}`)
  notice.value = res
})
</script>
