<template>
  <div class="layout">
    <!-- 这里可以加侧边栏 / 顶部导航 -->
    <header class="layout-header">实验室管理系统</header>

    <!-- 主体区域 -->
    <main class="layout-main">
      <router-view /> <!-- 子路由会渲染在这里 -->
    </main>
  </div>
</template>

<script setup>
</script>

<style scoped>
.layout {
  display: flex;
  flex-direction: column;
  height: 100vh;
}
.layout-header {
  background: #409EFF;
  color: white;
  padding: 12px;
  font-size: 18px;
}
.layout-main {
  flex: 1;
  padding: 20px;
  background: #f5f5f5;
  overflow: auto;
}
</style>
