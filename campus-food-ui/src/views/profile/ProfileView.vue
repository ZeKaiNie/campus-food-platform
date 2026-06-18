<template>
  <Layout>
    <div class="page-hero">
      <h1>个人中心</h1>
      <p>管理你的个人信息和发布内容</p>
    </div>
    <el-row :gutter="24">
      <el-col :xs="24" :md="8">
        <div class="profile-card">
          <div class="avatar-section">
            <div class="avatar-ring">
              <el-avatar :size="90" :icon="UserFilled" />
            </div>
            <h3>{{ userInfo.nickname || userInfo.username }}</h3>
            <el-tag :type="userInfo.role === 'ADMIN' ? 'danger' : 'success'" size="large" effect="dark" round>
              <el-icon><User /></el-icon> {{ userInfo.role === 'ADMIN' ? '食堂管理员' : '在校学生' }}
            </el-tag>
          </div>
          <el-divider />
          <div class="info-section">
            <div class="info-item">
              <span class="label"><el-icon><User /></el-icon> 用户名</span>
              <span class="value">{{ userInfo.username }}</span>
            </div>
            <div class="info-item">
              <span class="label"><el-icon><User /></el-icon> 昵称</span>
              <span class="value">{{ userInfo.nickname }}</span>
            </div>
            <div class="info-item">
              <span class="label"><el-icon><Timer /></el-icon> 注册时间</span>
              <span class="value">{{ formatTime(userInfo.createTime) }}</span>
            </div>
          </div>
        </div>
      </el-col>
      <el-col :xs="24" :md="16">
        <div class="activity-panel">
          <div class="panel-header">
            <el-icon :size="20" color="#ff6b6b"><Document /></el-icon>
            <span>我的发布</span>
          </div>
          <div class="activity-body">
            <el-empty v-if="!myItems.length" description="暂无发布内容" />
            <div v-else class="activity-list">
              <div v-for="item in myItems" :key="item.id" class="activity-item">
                <div class="activity-icon" :class="item.name ? 'dish' : 'wish'">
                  <el-icon><Document /></el-icon>
                </div>
                <div class="activity-content">
                  <span class="activity-title">{{ item.name || item.title }}</span>
                  <span class="activity-type">{{ item.name ? '菜品' : '心愿' }}</span>
                </div>
                <span class="activity-time">{{ formatTime(item.createTime) }}</span>
              </div>
            </div>
          </div>
        </div>
      </el-col>
    </el-row>
  </Layout>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import Layout from '../../components/Layout.vue'
import { getProfile, getMyPosts } from '../../api'
import { formatTime } from '../../utils/helpers'
import { User, UserFilled, Document, Timer } from '@element-plus/icons-vue'

const userInfo = ref({})
const myItems = ref([])

onMounted(async () => {
  const [profileRes, postsRes] = await Promise.all([
    getProfile(),
    getMyPosts()
  ])
  userInfo.value = profileRes.data

  const { dishes, wishes } = postsRes.data
  myItems.value = [...dishes.map(d => ({ ...d, type: 'dish' })), ...wishes.map(w => ({ ...w, type: 'wish' }))]
    .sort((a, b) => new Date(b.createTime) - new Date(a.createTime))
})
</script>

<style scoped>
.page-hero {
  margin-bottom: 28px;
}
.page-hero h1 {
  font-size: 28px;
  font-weight: 700;
  color: #1a1a2e;
  margin-bottom: 6px;
}
.page-hero p {
  color: #888;
  font-size: 15px;
}
.profile-card {
  background: white;
  border-radius: 24px;
  padding: 32px;
  box-shadow: 0 8px 32px rgba(0,0,0,0.06);
  text-align: center;
  margin-bottom: 24px;
}
.avatar-section {
  padding: 16px 0;
}
.avatar-ring {
  width: 110px;
  height: 110px;
  border-radius: 50%;
  background: linear-gradient(135deg, #ff6b6b 0%, #feca57 100%);
  display: inline-flex;
  align-items: center;
  justify-content: center;
  padding: 4px;
  margin-bottom: 16px;
}
.avatar-section h3 {
  margin: 0 0 12px;
  font-size: 22px;
  font-weight: 700;
  color: #1a1a2e;
}
.info-section {
  text-align: left;
}
.info-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 14px 0;
  border-bottom: 1px solid #f0f0f0;
}
.info-item:last-child {
  border-bottom: none;
}
.info-item .label {
  display: flex;
  align-items: center;
  gap: 6px;
  color: #999;
  font-size: 14px;
}
.info-item .value {
  font-weight: 600;
  color: #333;
}
.activity-panel {
  background: white;
  border-radius: 24px;
  padding: 28px;
  box-shadow: 0 8px 32px rgba(0,0,0,0.06);
}
.panel-header {
  display: flex;
  align-items: center;
  gap: 10px;
  font-size: 18px;
  font-weight: 700;
  color: #1a1a2e;
  margin-bottom: 20px;
  padding-bottom: 16px;
  border-bottom: 1px solid #f0f0f0;
}
.activity-body {
  min-height: 200px;
}
.activity-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}
.activity-item {
  display: flex;
  align-items: center;
  gap: 14px;
  padding: 14px 16px;
  background: #f8f9fa;
  border-radius: 14px;
  transition: all 0.3s;
}
.activity-item:hover {
  background: #eef1f5;
  transform: translateX(4px);
}
.activity-icon {
  width: 40px;
  height: 40px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  flex-shrink: 0;
}
.activity-icon.dish { background: linear-gradient(135deg, #ff6b6b 0%, #feca57 100%); }
.activity-icon.wish { background: linear-gradient(135deg, #42a5f5 0%, #667eea 100%); }
.activity-content {
  display: flex;
  flex-direction: column;
  flex: 1;
  gap: 4px;
}
.activity-title {
  font-weight: 600;
  color: #1a1a2e;
  font-size: 15px;
}
.activity-type {
  font-size: 12px;
  color: #999;
}
.activity-time {
  color: #bbb;
  font-size: 12px;
  flex-shrink: 0;
}
</style>
