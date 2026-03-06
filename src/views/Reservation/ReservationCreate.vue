<template>
  <el-card>
    <h2>创建预约</h2>
    <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
      <el-form-item label="实验室" prop="labId">
        <el-select v-model="form.labId" placeholder="请选择实验室">
          <el-option
            v-for="lab in labs"
            :key="lab.id"
            :label="`${lab.name}（${lab.building}-${lab.room}）`"
            :value="lab.id"
          />
        </el-select>
      </el-form-item>

      <el-form-item label="标题" prop="title">
        <el-input v-model="form.title" placeholder="预约标题" />
      </el-form-item>

      <el-form-item label="用途" prop="purpose">
        <el-input type="textarea" v-model="form.purpose" placeholder="用途说明" />
      </el-form-item>

      <!-- 日期 -->
      <el-form-item label="日期" prop="date">
        <el-date-picker
          v-model="form.date"
          type="date"
          placeholder="选择日期"
          value-format="YYYY-MM-DD"
        />
      </el-form-item>

      <!-- 时间段 -->
      <el-form-item label="时间段" prop="timeRange">
        <el-time-picker
          v-model="form.timeRange"
          is-range
          range-separator="至"
          start-placeholder="开始时间"
          end-placeholder="结束时间"
          value-format="HH:mm:ss"
        />
      </el-form-item>

      <el-form-item>
        <el-button type="primary" @click="submit">提交预约</el-button>
      </el-form-item>
    </el-form>
  </el-card>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import request from "../../utils/request"
import { useRouter } from 'vue-router'

const router = useRouter()
const formRef = ref()

// 表单模型（仅保留数据库需要的字段）
const form = ref({
  labId: '',
  title: '',
  purpose: '',
  date: '',
  timeRange: [],  // 前端临时用，提交时会拆成 startTime / endTime
  startTime: '',
  endTime: ''
})

const labs = ref([])
const currentUser = ref(null)
const role = ref(null)

const rules = {
  labId: [{ required: true, message: '请选择实验室', trigger: 'change' }],
  title: [{ required: true, message: '请输入标题', trigger: 'blur' }],
  purpose: [{ required: true, message: '请输入用途', trigger: 'blur' }],
  date: [{ required: true, message: '请选择日期', trigger: 'change' }],
  timeRange: [{ required: true, message: '请选择时间段', trigger: 'change' }]
}

onMounted(async () => {
  try {
    labs.value = await request.get('/labs')
    const me = await request.get('/auth/me')
    currentUser.value = me.user
    role.value = me.role
  } catch (err) {
    ElMessage.error('加载失败，请重新登录')
    router.push('/login')
  }
})

const submit = () => {
  formRef.value.validate(async (valid) => {
    if (!valid) return

    if (!form.value.date || form.value.timeRange.length !== 2) {
      ElMessage.warning("请选择预约的起止时间")
      return
    }

    // ⚡ 拼接时间（和数据库 LocalDateTime 对齐）
   form.value.startTime = `${form.value.date}T${form.value.timeRange[0]}`
   form.value.endTime   = `${form.value.date}T${form.value.timeRange[1]}`

    // 构造 payload（和 Reservation 实体一一对应）
    const payload = {
      labId: form.value.labId,
      title: form.value.title,
      purpose: form.value.purpose,
      startTime: form.value.startTime,
      endTime: form.value.endTime
    }

    console.log("最终提交到后端的数据:", payload)

    try {
      // 先冲突校验
      const hasConflict = await request.get('/reservations/check-conflict', {
        params: {
          labId: payload.labId,
          startTime: payload.startTime,
          endTime: payload.endTime
        }
      })

      if (hasConflict) {
        ElMessage.error("该时段已被预约，请重新选择时间")
        return
      }

      await request.post('/reservations', payload)
      ElMessage.success("预约提交成功，等待审批")
      router.push('/reservations')
    } catch (err) {
      console.error("❌ 提交失败:", err)
      ElMessage.error("提交失败")
    }
  })
}
</script>
