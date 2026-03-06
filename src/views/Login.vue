<template>
  <div class="login-container">
    <el-card class="login-card">
      <h2 class="title">实验室管理系统登录</h2>
      <el-form :model="form" :rules="rules" ref="loginForm" label-width="80px">
        <el-form-item label="用户名" prop="username">
          <el-input v-model="form.username" />
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input type="password" v-model="form.password" show-password />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="onSubmit" :loading="loading">登录</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from "vue";
import { useRouter } from "vue-router";
import { ElMessage } from "element-plus";
import request from "../utils/request";

const router = useRouter();
const loading = ref(false);

const form = ref({
  username: "",
  password: ""
});

const rules = {
  username: [{ required: true, message: "请输入用户名", trigger: "blur" }],
  password: [{ required: true, message: "请输入密码", trigger: "blur" }]
};

const loginForm = ref(null);

const onSubmit = () => {
  console.log("准备发起请求", form.value);

  loginForm.value.validate(async (valid) => {
    console.log("表单校验结果：", valid, "提交数据：", form.value);
    if (!valid) return;

    loading.value = true;
    try {
      const res = await request.post("/auth/login", form.value);
      console.log("登录接口返回：", res);

      localStorage.setItem("token", res.token);
      localStorage.setItem("user", JSON.stringify(res.user));
      localStorage.setItem("roles", JSON.stringify(res.roles));

      ElMessage.success("登录成功");
        console.log("准备跳转到 /dashboard");

      router.push("/dashboard");
        console.log("router.push 执行完毕");

    } catch (e) {
      console.error("登录出错：", e);
      ElMessage.error("登录失败，请检查用户名和密码");
    } finally {
      loading.value = false;
    }
  });
};

</script>

<style scoped>
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
}
.login-card {
  width: 400px;
}
.title {
  text-align: center;
  margin-bottom: 20px;
}
</style>
