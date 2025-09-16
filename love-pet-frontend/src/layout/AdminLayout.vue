<template>
  <div id="adminLayout">
    <a-layout style="min-height: 100vh">
      <a-layout-sider v-model:collapsed="collapsed" collapsible>
        <div class="logo">
          <span v-if="!collapsed">🐾 萌趣养后台管理</span>
          <span v-else>🐾</span>
        </div>
        <a-menu
            v-model:selectedKeys="selectedKeys"
            theme="dark"
            mode="inline"
            @click="handleMenuClick"
        >
          <a-menu-item key="/admin/dashboard">
            <template #icon>
              <DashboardOutlined/>
            </template>
            <span>控制台</span>
          </a-menu-item>
          <a-menu-item key="/admin/carousel">
            <template #icon>
              <PictureOutlined/>
            </template>
            <span>轮播图管理</span>
          </a-menu-item>
          <a-menu-item key="/admin/users">
            <template #icon>
              <UserOutlined/>
            </template>
            <span>用户管理</span>
          </a-menu-item>
          <a-sub-menu key="breeds">
            <template #icon>
              <AppstoreOutlined/>
            </template>
            <template #title>品种百科管理</template>
            <a-menu-item key="/admin/breeds/types">宠物类型管理</a-menu-item>
            <a-menu-item key="/admin/breeds/sizes">体型管理</a-menu-item>
            <a-menu-item key="/admin/breeds/list">品种列表</a-menu-item>
          </a-sub-menu>
          <a-menu-item key="/admin/pets">
            <template #icon>
              <HeartOutlined/>
            </template>
            <span>萌宠管理</span>
          </a-menu-item>
          <a-sub-menu key="health">
            <template #icon>
              <MedicineBoxOutlined/>
            </template>
            <template #title>健康护理管理</template>
            <a-menu-item key="/admin/health/categories">分类管理</a-menu-item>
            <a-menu-item key="/admin/health/articles">文章管理</a-menu-item>
          </a-sub-menu>
          <a-sub-menu key="community">
            <template #icon>
              <CommentOutlined/>
            </template>
            <template #title>社区管理</template>
            <a-menu-item key="/admin/community/categories">分类管理</a-menu-item>
            <a-menu-item key="/admin/community/posts">帖子管理</a-menu-item>
          </a-sub-menu>
        </a-menu>
      </a-layout-sider>
      <a-layout>
        <a-layout-header class="admin-header">
          <div class="header-right">
            <a-dropdown>
              <a class="admin-user">
                <a-avatar v-if="loginUserStore.loginUser.id !== 0 && loginUserStore.loginUser.avatar"
                          :src="loginUserStore.loginUser.avatar" />
                <a-avatar v-else>管理员</a-avatar>
                <span class="admin-username" v-if="loginUserStore.loginUser.id !== 0
                && loginUserStore.loginUser.userName">{{ loginUserStore.loginUser.userName }}</span>
                <span class="admin-username" v-else>管理员</span>
              </a>
              <template #overlay>
                <a-menu>
<!--                  <a-menu-item key="profile">
                    <UserOutlined/>
                    个人信息
                  </a-menu-item>-->
                  <a-menu-item key="logout" @click="handleLogout">
                    <LogoutOutlined/>
                    退出登录
                  </a-menu-item>
                </a-menu>
              </template>
            </a-dropdown>
          </div>
        </a-layout-header>
        <a-layout-content class="admin-content">
          <div class="content-wrapper">
            <router-view/>
          </div>
        </a-layout-content>
        <a-layout-footer class="admin-footer">
          萌趣养后台管理系统 ©2025
        </a-layout-footer>
      </a-layout>
    </a-layout>
  </div>
</template>

<script setup>
import {ref, onMounted} from 'vue'
import {useRouter, useRoute} from 'vue-router'
import {
  DashboardOutlined,
  UserOutlined,
  PictureOutlined,
  AppstoreOutlined,
  MedicineBoxOutlined,
  CommentOutlined,
  HeartOutlined,
  LogoutOutlined
} from '@ant-design/icons-vue'
import {useLoginUserStore} from "@/stores/loginUserStore.js";

const router = useRouter()
const route = useRoute()
const collapsed = ref(false)

// Initialize selectedKeys outside onMounted
const selectedKeys = ref([route.path]);

const loginUserStore = useLoginUserStore();

onMounted(() => {
  loginUserStore.fetchLoginUser()
})

const handleMenuClick = (e) => {
  router.push(e.key)
}

const handleLogout = () => {
  // 处理退出登录逻辑
  router.push('/user/login')
}

onMounted(() => {
  // Initialize selectedKeys here
  // selectedKeys.value = [route.path]; // No need to initialize here, already initialized outside

  // 初始化选中菜单
  if (route.path === '/admin') {
    router.push('/admin/dashboard')
  }
})
</script>

<style scoped>
.logo {
  height: 32px;
  margin: 16px;
  color: white;
  font-size: 18px;
  font-weight: bold;
  text-align: center;
  white-space: nowrap;
  overflow: hidden;
}

.admin-header {
  background: #fff;
  padding: 0 24px;
  display: flex;
  justify-content: flex-end;
  align-items: center;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.1);
}

.header-right {
  display: flex;
  align-items: center;
}

.admin-user {
  display: flex;
  align-items: center;
  cursor: pointer;
}

.admin-username {
  margin-left: 8px;
  color: rgba(0, 0, 0, 0.65);
}

.admin-content {
  margin: 24px;
  min-height: 280px;
}

.content-wrapper {
  padding: 24px;
  background: #fff;
  border-radius: 4px;
}

.admin-footer {
  text-align: center;
  color: rgba(0, 0, 0, 0.45);
}
</style>