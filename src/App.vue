<template>
  <el-container style="min-height: 100vh;">
    <el-aside width="200px">
      <el-menu router default-active="/" class="el-menu-vertical-demo">
        <el-menu-item index="/">仪表盘</el-menu-item>
        <el-menu-item index="/labs">实验室管理</el-menu-item>
        <el-menu-item index="/equipment">设备管理</el-menu-item>
        <el-menu-item index="/reservations">预约审批</el-menu-item>
        <el-menu-item index="/announcements">公告通知</el-menu-item>
        <el-menu-item index="/users">用户管理</el-menu-item>
      </el-menu>
    </el-aside>
    <el-main>
      <router-view />
    </el-main>
  </el-container>
</template>

<script setup>
</script>
