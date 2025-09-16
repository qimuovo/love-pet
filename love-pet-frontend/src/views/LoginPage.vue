<template>
  <div class="login-page">
    <div class="login-container">
      <div class="login-form">
        <div class="login-header">
          <h2>{{ isAdmin ? '🐾 萌趣养后台管理' : '🐾 萌趣养' }}</h2>
          <p>欢迎回来，请登录您的账户</p>
        </div>

        <a-form
            :model="formData"
            :rules="rules"
            @finish="handleLogin"
            layout="vertical"
        >
          <a-form-item label="用户账号" name="userAccount">
            <a-input
                v-model:value="formData.userAccount"
                placeholder="请输入用户账号"
                size="large"
            />
          </a-form-item>

          <a-form-item label="密码" name="password">
            <a-input-password
                v-model:value="formData.password"
                placeholder="请输入密码"
                size="large"
            />
          </a-form-item>

          <a-form-item>
            <a-button
                type="primary"
                html-type="submit"
                size="large"
                block
                :loading="loading"
            >
              {{ isAdmin ? '管理员登录' : '登录' }}
            </a-button>
          </a-form-item>
        </a-form>

        <div class="login-footer">
          <a-space style="gap: 25px">
            <a @click="toggleAdmin">{{ isAdmin ? '返回用户登录' : '管理员登录？' }}</a>
            <a @click="toRegister">注册账户</a>
          </a-space>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import {ref} from 'vue'
import { useRouter } from 'vue-router'
import { message } from 'ant-design-vue'
import {loginUsingPost} from "@/api/userController.js";
import {useLoginUserStore} from "@/stores/loginUserStore.js";

const router = useRouter()
const loginUserStore = useLoginUserStore()

const loading = ref(false)
const isAdmin = ref(false)
const formData = ref({
  userAccount: '',
  password: '',
  isAdmin: isAdmin.value,
})

const rules = {
  userAccount: [
    { required: true, message: '请输入用户账号', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, message: '密码长度至少6位', trigger: 'blur' }
  ]
}

// 切换管理员/用户登录状态
const toggleAdmin = () => {
  isAdmin.value = !isAdmin.value
  formData.value = { userAccount: '', password: '' } // 清空表单
  formData.value.isAdmin = isAdmin.value
}

const toRegister = () => {
  router.push('/user/register')
}

const handleLogin = async () => {
  loading.value = true
  try {
    // 登录请求
    const res = await loginUsingPost(formData.value);
    if (res.data.code === 0) {
      message.success('登录成功！')
      await loginUserStore.fetchLoginUser()
      if (!isAdmin.value) {
        await router.push('/')
      } else {
        await router.push('/admin/dashboard')
      }
    } else {
      message.error(res.data.message);
    }
  } catch (error) {
    message.error('登录失败，请检查用户名和密码')
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-page {
  min-height: 100vh;
  background: url("@/assets/background.png");
  background-size: cover;
  background-repeat: no-repeat;
  background-position: center;

  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
}

.login-container {
  width: 100%;
  max-width: 400px;
}

.login-form {
  background: white;
  padding: 40px;
  border-radius: 12px;
  box-shadow: 0 8px 32px rgba(0,0,0,0.1);
}

.login-header {
  text-align: center;
  margin-bottom: 32px;
}

.login-header h2 {
  font-size: 28px;
  color: #333;
  margin-bottom: 8px;
}

.login-header p {
  color: #666;
  margin: 0;
}

.login-footer {
  text-align: center;
  margin-top: 24px;
}
</style>
