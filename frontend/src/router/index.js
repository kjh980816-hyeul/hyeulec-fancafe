import { createRouter, createWebHistory } from 'vue-router'
import { useAuthStore } from '@/stores/auth'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      component: () => import('@/views/HomeView.vue')
    },
    {
      path: '/login',
      component: () => import('@/views/auth/LoginView.vue')
    },
    {
      path: '/signup',
      component: () => import('@/views/auth/SignupView.vue')
    },
    // 글쓰기는 :id 보다 위에 있어야 함!
    {
      path: '/board/:slug/write',
      component: () => import('@/views/board/BoardWrite.vue'),
      meta: { requiresAuth: true }
    },
    {
      path: '/board/fanart',
      component: () => import('@/views/board/FanartList.vue')
    },
    {
      path: '/board/letter/write',
      component: () => import('@/views/board/BoardWrite.vue'),
      meta: { requiresAuth: true }
    },
    // 팬레터 목록 - 관리자만 열람
    {
      path: '/board/letter',
      component: () => import('@/views/board/BoardList.vue'),
      meta: { requiresAdmin: true }
    },
    // 팬레터 상세 - 관리자만
    {
      path: '/board/letter/:id',
      component: () => import('@/views/board/BoardDetail.vue'),
      meta: { requiresAdmin: true }
    },
    // 목록
    {
      path: '/board/:slug',
      component: () => import('@/views/board/BoardList.vue')
    },
    // 상세
    {
      path: '/board/:slug/:id',
      component: () => import('@/views/board/BoardDetail.vue')
    },
    {
      path: '/board/:slug/:id/edit',
      component: () => import('@/views/board/BoardEdit.vue'),
      meta: { requiresAuth: true }
    },
  ]
})

// 네비게이션 가드
router.beforeEach((to) => {
  const authStore = useAuthStore()

  // 로그인 필요
  if (to.meta.requiresAuth && !authStore.isLoggedIn()) {
    return '/login'
  }

  // 관리자 필요 (팬레터 열람)
  if (to.meta.requiresAdmin) {
    if (!authStore.isLoggedIn()) return '/login'
    if (!authStore.isAdmin()) return '/'
  }
})

export default router