<template>
  <div class="login-page">
    <div class="login-left">
      <div class="brand">
        <div class="logo-icon">
          <el-icon :size="40" color="#fff"><Food /></el-icon>
        </div>
        <h1>四川轻化工大学</h1>
        <p class="subtitle">校园饮食分享平台</p>
      </div>
      <div class="features">
        <div class="feature-item">
          <div class="f-icon"><el-icon :size="24" color="#ff6b6b"><Dish /></el-icon></div>
          <div>
            <h4>器美食堂</h4>
            <span>教学楼旁 · 经典川味</span>
          </div>
        </div>
        <div class="feature-item">
          <div class="f-icon" style="background: #e3f2fd;"><el-icon :size="24" color="#2196f3"><Dish /></el-icon></div>
          <div>
            <h4>令雅食堂</h4>
            <span>宿舍区旁 · 各地风味</span>
          </div>
        </div>
        <div class="feature-item">
          <div class="f-icon" style="background: #e8f5e9;"><el-icon :size="24" color="#4caf50"><Dish /></el-icon></div>
          <div>
            <h4>品正食堂</h4>
            <span>图书馆旁 · 精品小炒</span>
          </div>
        </div>
      </div>
    </div>
    <div class="login-right">
      <div class="glass-card">
        <div class="card-header">
          <h2>{{ activeTab === 'login' ? '欢迎回来' : '加入平台' }}</h2>
          <p>{{ activeTab === 'login' ? '探索校园美食，分享你的想法' : '一起共建更美好的校园饮食环境' }}</p>
        </div>
        <el-tabs v-model="activeTab" class="login-tabs">
          <el-tab-pane label="登录" name="login">
            <el-form :model="loginForm" :rules="rules" ref="loginRef">
              <el-form-item prop="username">
                <el-input v-model="loginForm.username" placeholder="用户名" :prefix-icon="User" size="large" />
              </el-form-item>
              <el-form-item prop="password">
                <el-input v-model="loginForm.password" type="password" placeholder="密码" :prefix-icon="Lock" size="large" show-password />
              </el-form-item>
              <el-form-item>
                <el-button type="primary" size="large" :loading="loading" @click="handleLogin" class="submit-btn">
                  登录
                </el-button>
              </el-form-item>
            </el-form>
          </el-tab-pane>
          <el-tab-pane label="注册" name="register">
            <el-form :model="registerForm" :rules="registerRules" ref="registerRef">
              <el-form-item prop="username">
                <el-input v-model="registerForm.username" placeholder="用户名" :prefix-icon="User" size="large" />
              </el-form-item>
              <el-form-item prop="nickname">
                <el-input v-model="registerForm.nickname" placeholder="昵称" :prefix-icon="Avatar" size="large" />
              </el-form-item>
              <el-form-item prop="password">
                <el-input v-model="registerForm.password" type="password" placeholder="密码" :prefix-icon="Lock" size="large" show-password />
              </el-form-item>
              <el-form-item prop="role">
                <el-select v-model="registerForm.role" placeholder="选择角色" size="large" style="width: 100%">
                  <el-option label="学生" value="STUDENT" />
                  <el-option label="食堂管理员" value="ADMIN" />
                </el-select>
              </el-form-item>
              <el-form-item>
                <el-button type="primary" size="large" :loading="loading" @click="handleRegister" class="submit-btn">
                  注册
                </el-button>
              </el-form-item>
            </el-form>
          </el-tab-pane>
        </el-tabs>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '../../stores/user'
import { login, register } from '../../api'
import { ElMessage } from 'element-plus'
import { User, Lock, Avatar } from '@element-plus/icons-vue'

const router = useRouter()
const userStore = useUserStore()
const activeTab = ref('login')
const loading = ref(false)
const loginRef = ref()
const registerRef = ref()

const loginForm = reactive({ username: '', password: '' })
const registerForm = reactive({ username: '', nickname: '', password: '', role: 'STUDENT' })

const rules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

const registerRules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  nickname: [{ required: true, message: '请输入昵称', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
  role: [{ required: true, message: '请选择角色', trigger: 'change' }]
}

const handleLogin = async () => {
  await loginRef.value.validate()
  loading.value = true
  try {
    const res = await login(loginForm)
    userStore.setToken(res.data.token)
    const user = res.data.user
    userStore.setUserInfo(user)
    ElMessage.success('登录成功')
    if (user.role === 'ADMIN') {
      router.push('/admin/dishes')
    } else {
      router.push('/dishes')
    }
  } finally {
    loading.value = false
  }
}

const handleRegister = async () => {
  await registerRef.value.validate()
  loading.value = true
  try {
    await register(registerForm)
    ElMessage.success('注册成功，请登录')
    activeTab.value = 'login'
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-page {
  min-height: 100vh;
  display: flex;
  background: linear-gradient(135deg, #1a1a2e 0%, #16213e 50%, #0f3460 100%);
}
.login-left {
  flex: 1;
  display: flex;
  flex-direction: column;
  justify-content: center;
  padding: 60px 80px;
  color: white;
}
.brand {
  margin-bottom: 48px;
}
.logo-icon {
  width: 64px;
  height: 64px;
  border-radius: 18px;
  background: linear-gradient(135deg, #ff6b6b 0%, #feca57 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 24px;
  box-shadow: 0 8px 32px rgba(255,107,107,0.4);
}
.brand h1 {
  font-size: 36px;
  font-weight: 800;
  margin-bottom: 8px;
  background: linear-gradient(135deg, #fff 0%, #feca57 100%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
}
.subtitle {
  font-size: 18px;
  color: rgba(255,255,255,0.6);
  font-weight: 400;
}
.features {
  display: flex;
  flex-direction: column;
  gap: 20px;
}
.feature-item {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 16px 20px;
  border-radius: 16px;
  background: rgba(255,255,255,0.05);
  border: 1px solid rgba(255,255,255,0.08);
  transition: all 0.3s;
}
.feature-item:hover {
  background: rgba(255,255,255,0.1);
  transform: translateX(8px);
}
.f-icon {
  width: 48px;
  height: 48px;
  border-radius: 12px;
  background: #ffebee;
  display: flex;
  align-items: center;
  justify-content: center;
}
.feature-item h4 {
  font-size: 16px;
  font-weight: 600;
  margin-bottom: 2px;
}
.feature-item span {
  font-size: 13px;
  color: rgba(255,255,255,0.5);
}
.login-right {
  width: 480px;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 40px;
}
.glass-card {
  width: 100%;
  background: rgba(255,255,255,0.95);
  backdrop-filter: blur(20px);
  border-radius: 24px;
  padding: 40px;
  box-shadow: 0 25px 80px rgba(0,0,0,0.3);
}
.card-header {
  margin-bottom: 28px;
}
.card-header h2 {
  font-size: 26px;
  font-weight: 700;
  color: #1a1a2e;
  margin-bottom: 6px;
}
.card-header p {
  color: #888;
  font-size: 14px;
}
.submit-btn {
  width: 100%;
  height: 48px;
  border-radius: 12px;
  font-size: 16px;
  font-weight: 600;
  background: linear-gradient(135deg, #ff6b6b 0%, #feca57 100%);
  border: none;
  box-shadow: 0 8px 24px rgba(255,107,107,0.35);
  transition: all 0.3s;
}
.submit-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 12px 32px rgba(255,107,107,0.45);
}
:deep(.login-tabs .el-tabs__item) {
  font-size: 16px;
  font-weight: 500;
}
:deep(.el-input__wrapper) {
  border-radius: 12px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.04);
}
@media (max-width: 900px) {
  .login-left { display: none; }
  .login-right { width: 100%; }
}
</style>
