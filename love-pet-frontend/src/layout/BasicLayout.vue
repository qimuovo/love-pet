<template>
  <div id="basicLayout">
    <a-layout style="min-height:100vh;">
      <!--  导航栏 -->
      <a-layout-header class="header">
        <GlobalHeader />
      </a-layout-header>
      <a-layout>
        <!--  内容栏 -->
        <a-layout-content class="content">
          <router-view />
        </a-layout-content>
      </a-layout>
      <!--  版权栏 -->
      <a-layout-footer class="footer">
        <p>© 2025 萌趣养 - 专业的宠物护理平台 | 让每一只萌宠都能健康快乐成长 🐱🐶</p>
      </a-layout-footer>
    </a-layout>
  </div>
</template>

<script setup>
import GlobalHeader from '@/components/GlobalHeader.vue'
</script>

<style scoped>
.header {
  //background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 0;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

.content {
  background: #f0f2f5;
  min-height: calc(100vh - 134px);
  padding: 0;
}

.footer {
  background: #001529;
  text-align: center;
  padding: 24px 0;
}

.footer p {
  color: rgba(255, 255, 255, 0.65);
  margin: 0;
}
</style>