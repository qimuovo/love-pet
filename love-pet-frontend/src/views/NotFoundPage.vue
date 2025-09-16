<template>
  <div class="not-found-page">
    <div class="not-found-content">
      <div class="not-found-icon">🐾</div>
      <h1>404</h1>
      <h2>页面走丢了</h2>
      <p>抱歉，您访问的页面不存在</p>
      <a-button type="primary" size="large" @click="goHome">
        回到首页
      </a-button>
    </div>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'

const router = useRouter()

const goHome = () => {
  router.push('/')
}
</script>

<style scoped>
.not-found-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #f0f2f5;
}

.not-found-content {
  text-align: center;
}

.not-found-icon {
  font-size: 80px;
  margin-bottom: 24px;
}

.not-found-content h1 {
  font-size: 72px;
  color: #1890ff;
  margin-bottom: 16px;
}

.not-found-content h2 {
  font-size: 24px;
  color: #333;
  margin-bottom: 8px;
}

.not-found-content p {
  color: #666;
  margin-bottom: 32px;
}
</style>
