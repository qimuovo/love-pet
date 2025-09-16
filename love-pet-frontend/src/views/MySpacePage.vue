<template>
  <div class="my-space-page">
    <div class="container">
      <div class="page-header">
        <h1>👤 我的空间</h1>
        <p>管理您的个人信息和宠物档案</p>
      </div>

      <a-row :gutter="24">
        <a-col :span="8">
          <a-card title="个人信息" class="profile-card">
            <div class="profile-info">
              <a-avatar
                  :size="80"
                  v-if="useLoginStore.loginUser.avatar"
                  :src="useLoginStore.loginUser.avatar"
              />
              <a-avatar
                  :size="80"
                  v-else
                  src="/placeholder.svg?height=80&width=80"
              />
              <h3 v-if="useLoginStore.loginUser.userName"> {{ useLoginStore.loginUser.userName }}</h3>
              <h3 v-else>宠物爱好者</h3>
              <h3 v-if="useLoginStore.loginUser.userAccount"> {{ useLoginStore.loginUser.userAccount }}</h3>
              <h3 v-else>Default Account</h3>
              <p v-if="useLoginStore.loginUser.phone">手机号：{{ useLoginStore.loginUser.phone }}</p>
              <p v-if="useLoginStore.loginUser.email">邮箱：{{ useLoginStore.loginUser.email }}</p>
              <p v-if="useLoginStore.loginUser.createTime">加入时间：{{ useLoginStore.loginUser.createTime }}</p>
              <a-button type="primary">编辑资料</a-button>
            </div>
          </a-card>
        </a-col>

        <a-col :span="16">
          <a-card title="我的统计" class="stats-card">
            <a-row :gutter="16">
              <a-col :span="6">
                <div class="stat-item">
                  <div class="stat-number">12</div>
                  <div class="stat-label">发布帖子</div>
                </div>
              </a-col>
              <a-col :span="6">
                <div class="stat-item">
                  <div class="stat-number">156</div>
                  <div class="stat-label">获得点赞</div>
                </div>
              </a-col>
              <a-col :span="6">
                <div class="stat-item">
                  <div class="stat-number">89</div>
                  <div class="stat-label">评论数</div>
                </div>
              </a-col>
              <a-col :span="6">
                <div class="stat-item">
                  <div class="stat-number">3</div>
                  <div class="stat-label">宠物档案</div>
                </div>
              </a-col>
            </a-row>
          </a-card>
        </a-col>
      </a-row>
    </div>
  </div>
</template>

<script setup>
import {onMounted} from "vue";
import {useLoginUserStore} from "@/stores/loginUserStore.js";

const useLoginStore = useLoginUserStore()

onMounted(() => {
  useLoginStore.fetchLoginUser()
})
</script>

<style scoped>
.my-space-page {
  padding: 24px;
  background: #f0f2f5;
  min-height: 100vh;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
}

.page-header {
  text-align: center;
  margin-bottom: 32px;
  padding: 32px 0;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

.page-header h1 {
  font-size: 32px;
  margin-bottom: 8px;
  color: #333;
}

.page-header p {
  font-size: 16px;
  color: #666;
  margin: 0;
}

.profile-card,
.stats-card {
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}

.profile-info {
  text-align: center;
}

.profile-info h3 {
  margin: 16px 0 8px 0;
  color: #333;
}

.profile-info p {
  color: #666;
  margin-bottom: 16px;
}

.stat-item {
  text-align: center;
  padding: 16px;
  background: #f5f5f5;
  border-radius: 8px;
}

.stat-number {
  font-size: 24px;
  font-weight: bold;
  color: #1890ff;
  margin-bottom: 4px;
}

.stat-label {
  font-size: 14px;
  color: #666;
}
</style>