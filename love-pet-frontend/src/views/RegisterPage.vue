<template>
  <div class="login-page">
    <div class="login-container">
      <div class="login-form">
        <div class="login-header">
          <h2>🐾 萌趣养</h2>
          <p>欢迎您的到来，请注册您的账户</p>
        </div>

        <a-form
            :model="formData"
            :rules="rules"
            @finish="handleLogin"
            layout="vertical"
        >
          <a-form-item label="用户账户" name="userAccount">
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

          <a-form-item label="确认密码" name="password">
            <a-input-password
                v-model:value="formData.checkPassword"
                placeholder="请再次输入密码"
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
              注册
            </a-button>
          </a-form-item>
        </a-form>

        <div class="login-footer">
          <a-space style="gap: 25px">
            <a @click="toLogin">已有账号，立即登录？</a>
          </a-space>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { message } from 'ant-design-vue'
import {registerUsingPost} from "@/api/userController.js";

const router = useRouter()

const loading = ref(false)
const formData = ref({
  userAccount: '',
  password: '',
  checkPassword: '',
})

const rules = {
  userAccount: [
    { required: true, message: '请输入用户账号', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, message: '密码长度至少6位', trigger: 'blur' }
  ],
  checkPassword: [
    { required: true, message: '请再次输入密码', trigger: 'blur' },
    { min: 6, message: '密码长度至少6位', trigger: 'blur' }
  ]
}

const toLogin = () => {
  router.push('/user/login')
}

const handleLogin = async () => {
  loading.value = true
  try {
    // 注册请求
    const res = await registerUsingPost(formData.value);
    if (res.data.code === 0) {
      message.success('注册成功！')
      await router.push('/user/login')
    } else {
      message.error(res.data.message);
    }
  } catch (error) {
    message.error('注册失败')
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-page {
  min-height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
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
