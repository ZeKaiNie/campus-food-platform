import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '../stores/user'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/login/LoginView.vue'),
    meta: { public: true }
  },
  {
    path: '/',
    redirect: '/dishes'
  },
  {
    path: '/dishes',
    name: 'Dishes',
    component: () => import('../views/student/DishListView.vue'),
    meta: { role: 'STUDENT' }
  },
  {
    path: '/dishes/:id',
    name: 'DishDetail',
    component: () => import('../views/student/DishDetailView.vue'),
    meta: { role: 'STUDENT' }
  },
  {
    path: '/wishes',
    name: 'Wishes',
    component: () => import('../views/student/WishListView.vue'),
    meta: { role: 'STUDENT' }
  },
  {
    path: '/ranking',
    name: 'Ranking',
    component: () => import('../views/student/RankingView.vue'),
    meta: { role: 'STUDENT' }
  },
  {
    path: '/profile',
    name: 'Profile',
    component: () => import('../views/profile/ProfileView.vue'),
    meta: { role: 'STUDENT' }
  },
  {
    path: '/admin/dishes',
    name: 'AdminDishes',
    component: () => import('../views/admin/AdminDishView.vue'),
    meta: { role: 'ADMIN' }
  },
  {
    path: '/admin/wishes',
    name: 'AdminWishes',
    component: () => import('../views/admin/AdminWishView.vue'),
    meta: { role: 'ADMIN' }
  },
  {
    path: '/admin/stats',
    name: 'AdminStats',
    component: () => import('../views/admin/AdminStatsView.vue'),
    meta: { role: 'ADMIN' }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const userStore = useUserStore()
  if (!to.meta.public && !userStore.token) {
    next('/login')
    return
  }
  if (to.meta.role && userStore.userInfo.role !== to.meta.role && !to.meta.public) {
    if (userStore.userInfo.role === 'ADMIN') {
      next('/admin/dishes')
    } else {
      next('/dishes')
    }
    return
  }
  next()
})

export default router
