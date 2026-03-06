<template>
  <div>
    <h2>个人中心</h2>
    <el-card>
      <el-form :model="form" label-width="100px">
        <el-form-item label="用户名">
          <el-input v-model="form.username" disabled />
        </el-form-item>
        <el-form-item label="姓名">
          <el-input v-model="form.realName" />
        </el-form-item>
        <el-form-item label="邮箱">
          <el-input v-model="form.email" />
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="form.phone" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="updateInfo">保存修改</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-divider />

    <h3>修改密码</h3>
    <el-card>
      <el-form :model="pwdForm" label-width="100px">
        <el-form-item label="旧密码">
          <el-input type="password" v-model="pwdForm.oldPassword" />
        </el-form-item>
        <el-form-item label="新密码">
          <el-input type="password" v-model="pwdForm.newPassword" />
        </el-form-item>
        <el-form-item>
          <el-button type="warning" @click="updatePassword">修改密码</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import { useRouter } from "vue-router";
import { ElMessage } from "element-plus";
import request from "../../utils/request";

const router = useRouter();

const form = ref({
  username: "",
  realName: "",
  email: "",
  phone: "",
});

const pwdForm = ref({
  oldPassword: "",
  newPassword: "",
});

// ✅ 页面加载时获取当前用户信息
onMounted(async () => {
  try {
    const res = await request.get("/users/me"); // 后端 UserController.getCurrentUser
    form.value = res; // res 就是 user 对象
    localStorage.setItem("user", JSON.stringify(res)); // 更新本地缓存
  } catch (e) {
    ElMessage.error("获取用户信息失败，请重新登录");
    router.push("/login");
  }
});

// ✅ 更新个人信息
const updateInfo = async () => {
  try {
    await request.put("/users/profile", form.value);
    ElMessage.success("信息修改成功");
    localStorage.setItem("user", JSON.stringify(form.value)); // 更新本地 user 信息
  } catch (e) {
    ElMessage.error("修改失败");
  }
};

// ✅ 修改密码（需要后端实现 /users/change-password 接口）
const updatePassword = async () => {
  try {
    await request.put("/users/change-password", pwdForm.value);
    ElMessage.success("密码修改成功，请重新登录");
    localStorage.removeItem("token");
    localStorage.removeItem("user");
    window.location.href = "/login";
  } catch (e) {
    ElMessage.error("密码修改失败");
  }
};
</script>
