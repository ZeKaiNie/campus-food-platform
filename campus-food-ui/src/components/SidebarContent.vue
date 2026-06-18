<template>
  <div class="sidebar-inner">
    <div class="brand">
      <div class="brand-icon">
        <el-icon :size="32" color="#fff"><Food /></el-icon>
      </div>
      <div class="brand-text">
        <h1>川轻化工</h1>
        <p>饮食分享平台</p>
      </div>
    </div>
    <nav class="menu">
      <template v-if="userStore.isStudent">
        <router-link to="/dishes" class="menu-item" :class="{ active: isActive('/dishes') }" @click="$emit('navigate')">
          <div class="menu-icon"><el-icon><Dish /></el-icon></div>
          <span>菜品广场</span>
        </router-link>
        <router-link to="/wishes" class="menu-item" :class="{ active: $route.path === '/wishes' }" @click="$emit('navigate')">
          <div class="menu-icon"><el-icon><Star /></el-icon></div>
          <span>心愿墙</span>
        </router-link>
        <router-link to="/ranking" class="menu-item" :class="{ active: $route.path === '/ranking' }" @click="$emit('navigate')">
          <div class="menu-icon"><el-icon><Trophy /></el-icon></div>
          <span>热度排行</span>
        </router-link>
      </template>
      <template v-if="userStore.isAdmin">
        <router-link to="/admin/dishes" class="menu-item" :class="{ active: $route.path === '/admin/dishes' }" @click="$emit('navigate')">
          <div class="menu-icon"><el-icon><Dish /></el-icon></div>
          <span>菜品管理</span>
        </router-link>
        <router-link to="/admin/wishes" class="menu-item" :class="{ active: $route.path === '/admin/wishes' }" @click="$emit('navigate')">
          <div class="menu-icon"><el-icon><Star /></el-icon></div>
          <span>心愿管理</span>
        </router-link>
        <router-link to="/admin/stats" class="menu-item" :class="{ active: $route.path === '/admin/stats' }" @click="$emit('navigate')">
          <div class="menu-icon"><el-icon><DataAnalysis /></el-icon></div>
          <span>数据统计</span>
        </router-link>
      </template>
    </nav>
    <div class="sidebar-footer">
      <router-link to="/profile" class="menu-item" :class="{ active: $route.path === '/profile' }" @click="$emit('navigate')">
        <div class="menu-icon"><el-icon><User /></el-icon></div>
        <span>个人中心</span>
      </router-link>
      <div class="menu-item logout" @click="$emit('logout')">
        <div class="menu-icon"><el-icon><SwitchButton /></el-icon></div>
        <span>退出登录</span>
      </div>
    </div>
  </div>
</template>

<script setup>
import { useRoute } from 'vue-router'
import { useUserStore } from '../stores/user'
import { User, SwitchButton } from '@element-plus/icons-vue'

defineEmits(['logout', 'navigate'])
const userStore = useUserStore()
const route = useRoute()

const isActive = (path) => {
  return route.path === path || route.path.startsWith(path + '/')
}
</script>

<style scoped>
.sidebar-inner {
  background: linear-gradient(180deg, #1a1a2e 0%, #16213e 100%);
  display: flex;
  flex-direction: column;
  height: 100vh;
  box-shadow: 4px 0 24px rgba(0,0,0,0.15);
}
.brand {
  padding: 28px 24px;
  display: flex;
  align-items: center;
  gap: 14px;
  border-bottom: 1px solid rgba(255,255,255,0.08);
}
.brand-icon {
  width: 48px;
  height: 48px;
  border-radius: 14px;
  background: linear-gradient(135deg, #ff6b6b 0%, #feca57 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: 0 4px 15px rgba(255,107,107,0.4);
}
.brand-text h1 {
  color: white;
  font-size: 18px;
  font-weight: 700;
  margin: 0;
  line-height: 1.2;
}
.brand-text p {
  color: rgba(255,255,255,0.5);
  font-size: 12px;
  margin: 4px 0 0;
}
.menu {
  flex: 1;
  padding: 16px 14px;
  display: flex;
  flex-direction: column;
  gap: 6px;
}
.menu-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 16px;
  border-radius: 12px;
  color: rgba(255,255,255,0.65);
  text-decoration: none;
  transition: all 0.3s ease;
  cursor: pointer;
}
.menu-item:hover {
  background: rgba(255,255,255,0.08);
  color: white;
}
.menu-item.active {
  background: linear-gradient(135deg, #ff6b6b 0%, #feca57 100%);
  color: white;
  box-shadow: 0 4px 15px rgba(255,107,107,0.35);
}
.menu-icon {
  width: 32px;
  height: 32px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 8px;
  background: rgba(255,255,255,0.08);
  font-size: 16px;
}
.menu-item.active .menu-icon {
  background: rgba(255,255,255,0.2);
}
.sidebar-footer {
  padding: 16px 14px;
  border-top: 1px solid rgba(255,255,255,0.08);
  display: flex;
  flex-direction: column;
  gap: 6px;
}
.logout {
  color: rgba(255,255,255,0.5);
}
.logout:hover {
  color: #ff6b6b;
  background: rgba(255,107,107,0.1);
}
</style>
