<template>
  <div id="app">
    <router-view />
  </div>
</template>

<script setup>
// 主应用入口
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, 'Helvetica Neue', Arial, sans-serif;
  background: #f0f2f5;
}

#app {
  min-height: 100vh;
}

/* 全局样式 */
.ant-card {
  border-radius: 8px !important;
}

.ant-btn {
  border-radius: 6px !important;
}

.ant-input, .ant-select-selector {
  border-radius: 6px !important;
}

/* 滚动条样式 */
::-webkit-scrollbar {
  width: 6px;
}

::-webkit-scrollbar-track {
  background: #f1f1f1;
  border-radius: 3px;
}

::-webkit-scrollbar-thumb {
  background: #c1c1c1;
  border-radius: 3px;
}

::-webkit-scrollbar-thumb:hover {
  background: #a8a8a8;
}
</style>
