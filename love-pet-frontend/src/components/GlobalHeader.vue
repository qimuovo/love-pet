<template>
  <div id="globalHeader">
    <a-row :wrap="false" class="header-row">
      <a-col flex="200px">
        <router-link to="/" class="logo-link">
          <div class="title-bar">
            <div class="logo">🐾</div>
            <div class="title">萌趣养</div>
          </div>
        </router-link>
      </a-col>

      <a-col flex="auto">
        <a-menu
            v-model:selectedKeys="current"
            mode="horizontal"
            :items="items"
            @click="doMenuClick"
            class="nav-menu"
        />
      </a-col>

      <!-- 用户信息展示栏 -->
      <a-col flex="120px">
        <div class="user-login-status">
          <div v-if="loginUserStore.loginUser.id !== 0">
            <a-dropdown>
              <!-- 用户名 + 头像 -->
              <a-space class="user-info">
                <a-avatar v-if="loginUserStore.loginUser.avatar" :src="loginUserStore.loginUser.avatar" />
                <a-avatar v-else>{{ loginUserStore.loginUser.userName?.charAt(0) || 'U' }}</a-avatar>
                <span class="username">{{ loginUserStore.loginUser.userName || "无名" }}</span>
              </a-space>
              <!-- 下拉框 -->
              <template #overlay>
                <a-menu>
                  <a-menu-item>
                    <router-link to="/my_space">
                      <UserOutlined />
                      我的空间
                    </router-link>
                  </a-menu-item>
                  <a-menu-item @click="doLogout">
                    <LogoutOutlined />
                    退出登录
                  </a-menu-item>
                </a-menu>
              </template>
            </a-dropdown>
          </div>
          <div v-else>
            <a-button type="primary" @click="$router.push('/user/login')">登录</a-button>
          </div>
        </div>
      </a-col>
    </a-row>
  </div>
</template>

<script setup>
import {ref, computed, onMounted} from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { UserOutlined, LogoutOutlined } from '@ant-design/icons-vue'
import {useLoginUserStore} from "@/stores/loginUserStore.js";
import {logoutUsingPost} from "@/api/userController.js";
import {message} from "ant-design-vue";

const loginUserStore = useLoginUserStore();

onMounted(() => {
  loginUserStore.fetchLoginUser()
})

const router = useRouter()
const route = useRoute()

// 当前选中的菜单项
const current = computed(() => {
  return [route.path]
})

// 菜单项配置
const items = ref([
  {
    key: '/',
    label: '首页',
    title: '首页'
  },
  {
    key: '/breeds',
    label: '品种百科',
    title: '品种百科'
  },
  {
    key: '/health',
    label: '健康护理',
    title: '健康护理'
  },
  {
    key: '/pet-showcase',
    label: '萌宠展示',
    title: '萌宠展示'
  },
  /*{
    key: '/diet',
    label: '饮食指南',
    title: '饮食指南'
  },
  {
    key: '/training',
    label: '行为训练',
    title: '行为训练'
  },
  {
    key: '/care-tips',
    label: '养护技巧',
    title: '养护技巧'
  },*/
  {
    key: '/community',
    label: '帖子交流',
    title: '帖子交流'
  }
])

// 菜单点击事件
const doMenuClick = ({ key }) => {
  router.push(key)
}

// 退出登录
const doLogout = async () => {
  const res = await logoutUsingPost()
  if (res.data.code === 0) {
    loginUserStore.setLoginUser({
      id: 0,
      userName: '未登录',
    })
    message.success('退出登录成功')
    await router.push({ path: '/user/login' })
  } else {
    message.error("退出登录失败，" + res.data.message)
  }
}
</script>

<style scoped>
#globalHeader {
  height: 64px;
  padding: 0 24px;
  background: url("@/assets/header.jpg");
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.header-row {
  height: 64px;
  align-items: center;
  max-width: 1200px;
  margin: 0 auto;
}

.logo-link {
  text-decoration: none;
  color: inherit;
}

.title-bar {
  display: flex;
  align-items: center;
  height: 64px;
}

.logo {
  font-size: 28px;
  margin-right: 12px;
  color: #1890ff;
}

.title {
  color: #333;
  font-size: 24px;
  font-weight: bold;
  margin: 0;
}

.nav-menu {
  background: transparent;
  border-bottom: none;
  height: 64px;
  line-height: 64px;
}

.nav-menu :deep(.ant-menu-item) {
  color: rgba(0, 0, 0, 0.65);
  border-bottom: 2px solid transparent;
  height: 64px;
  line-height: 64px;
}

.user-login-status {
  display: flex;
  justify-content: flex-end;
  align-items: center;
  height: 64px;
}

.user-info {
  color: rgba(0, 0, 0, 0.65);
  cursor: pointer;
}

.username {
  color: rgba(0, 0, 0, 0.65);
  font-size: 14px;
}

.user-info:hover {
  color: #1890ff;
}

:deep(.ant-dropdown-menu) {
  box-shadow: 0 3px 6px -4px rgba(0, 0, 0, 0.12),
  0 6px 16px 0 rgba(0, 0, 0, 0.08),
  0 9px 28px 8px rgba(0, 0, 0, 0.05);
}

:deep(.ant-btn-primary) {
  background-color: #1890ff;
  border-color: #1890ff;
}
</style>