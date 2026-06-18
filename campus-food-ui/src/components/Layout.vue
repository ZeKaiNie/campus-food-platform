<template>
  <el-container class="layout">
    <!-- Desktop Sidebar -->
    <el-aside width="260" class="sidebar desktop-only">
      <SidebarContent @logout="handleLogout" />
    </el-aside>

    <!-- Mobile Drawer -->
    <el-drawer
      v-model="drawerOpen"
      direction="ltr"
      size="260"
      :with-header="false"
      class="mobile-drawer"
    >
      <SidebarContent @logout="handleLogout" @navigate="drawerOpen = false" />
    </el-drawer>

    <el-container class="main-area">
      <el-header class="topbar">
        <div class="topbar-left">
          <div class="hamburger mobile-only" @click="drawerOpen = true">
            <el-icon :size="22"><Menu /></el-icon>
          </div>
          <div class="breadcrumb">
            <span class="greeting">你好，{{ userStore.userInfo.nickname || userStore.userInfo.username }}</span>
            <el-tag :type="userStore.isAdmin ? 'danger' : 'success'" size="small" effect="dark" round>
              {{ userStore.isAdmin ? '食堂管理员' : '学生用户' }}
            </el-tag>
          </div>
        </div>
        <div class="topbar-right">
          <el-avatar :size="36" :icon="UserFilled" class="user-avatar" />
        </div>
      </el-header>
      <el-main class="content">
        <slot />
      </el-main>
    </el-container>

    <!-- Mobile Bottom Tab Bar -->
    <div class="bottom-tab-bar mobile-only">
      <template v-if="userStore.isStudent">
        <router-link to="/dishes" class="tab-item" :class="{ active: isActive('/dishes') }">
          <el-icon><Dish /></el-icon>
          <span>菜品</span>
        </router-link>
        <router-link to="/wishes" class="tab-item" :class="{ active: $route.path === '/wishes' }">
          <el-icon><Star /></el-icon>
          <span>心愿</span>
        </router-link>
        <router-link to="/ranking" class="tab-item" :class="{ active: $route.path === '/ranking' }">
          <el-icon><Trophy /></el-icon>
          <span>排行</span>
        </router-link>
        <router-link to="/profile" class="tab-item" :class="{ active: $route.path === '/profile' }">
          <el-icon><User /></el-icon>
          <span>我的</span>
        </router-link>
      </template>
      <template v-if="userStore.isAdmin">
        <router-link to="/admin/dishes" class="tab-item" :class="{ active: $route.path === '/admin/dishes' }">
          <el-icon><Dish /></el-icon>
          <span>菜品</span>
        </router-link>
        <router-link to="/admin/wishes" class="tab-item" :class="{ active: $route.path === '/admin/wishes' }">
          <el-icon><Star /></el-icon>
          <span>心愿</span>
        </router-link>
        <router-link to="/admin/stats" class="tab-item" :class="{ active: $route.path === '/admin/stats' }">
          <el-icon><DataAnalysis /></el-icon>
          <span>统计</span>
        </router-link>
        <router-link to="/profile" class="tab-item" :class="{ active: $route.path === '/profile' }">
          <el-icon><User /></el-icon>
          <span>我的</span>
        </router-link>
      </template>
    </div>
  </el-container>
</template>

<script setup>
import { ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useUserStore } from '../stores/user'
import { ElMessage, ElMessageBox } from 'element-plus'
import { UserFilled, Menu } from '@element-plus/icons-vue'
import SidebarContent from './SidebarContent.vue'

const userStore = useUserStore()
const route = useRoute()
const router = useRouter()
const drawerOpen = ref(false)

const isActive = (path) => {
  return route.path === path || route.path.startsWith(path + '/')
}

const handleLogout = () => {
  drawerOpen.value = false
  ElMessageBox.confirm('确定要退出登录吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    userStore.logout()
    router.push('/login')
    ElMessage.success('已退出登录')
  })
}
</script>

<style scoped>
.layout {
  min-height: 100vh;
  background: #f0f2f5;
}
.main-area {
  margin-left: 260px;
  min-height: 100vh;
  transition: margin-left 0.3s;
}
.topbar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  background: white;
  padding: 0 32px;
  height: 64px;
  box-shadow: 0 1px 8px rgba(0,0,0,0.04);
  position: sticky;
  top: 0;
  z-index: 50;
}
.topbar-left {
  display: flex;
  align-items: center;
  gap: 12px;
}
.greeting {
  font-size: 16px;
  font-weight: 600;
  color: #1a1a2e;
}
.breadcrumb {
  display: flex;
  align-items: center;
  gap: 12px;
}
.user-avatar {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
}
.content {
  padding: 28px 32px;
  min-height: calc(100vh - 64px);
}

/* Mobile & Desktop visibility */
.desktop-only { display: block; }
.mobile-only { display: none; }

/* Bottom tab bar */
.bottom-tab-bar {
  position: fixed;
  bottom: 0;
  left: 0;
  right: 0;
  height: 60px;
  background: white;
  display: flex;
  box-shadow: 0 -2px 12px rgba(0,0,0,0.06);
  z-index: 200;
  padding-bottom: env(safe-area-inset-bottom);
}
.tab-item {
  flex: 1;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 2px;
  text-decoration: none;
  color: #999;
  font-size: 11px;
  transition: color 0.3s;
}
.tab-item.active {
  color: #ff6b6b;
}
.tab-item .el-icon {
  font-size: 20px;
}

/* Drawer */
:deep(.mobile-drawer .el-drawer__body) {
  padding: 0;
}

/* Mobile breakpoint */
@media (max-width: 768px) {
  .desktop-only { display: none; }
  .mobile-only { display: flex; }
  .main-area {
    margin-left: 0;
  }
  .topbar {
    padding: 0 16px;
    height: 56px;
  }
  .content {
    padding: 16px;
    min-height: calc(100vh - 56px - 60px);
    padding-bottom: 76px;
  }
  .greeting {
    font-size: 14px;
  }
}
@media (min-width: 769px) {
  .bottom-tab-bar { display: none; }
}
</style>
