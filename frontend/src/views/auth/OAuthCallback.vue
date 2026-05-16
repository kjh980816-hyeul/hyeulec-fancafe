<template>
  <div class="callback-wrap">
    <p>로그인 처리 중...</p>
  </div>
</template>

<script setup>
import { onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useAuthStore } from '@/stores/auth'

const router = useRouter()
const route = useRoute()
const authStore = useAuthStore()

onMounted(() => {
  const token = route.query.token

  if (token) {
    authStore.setToken(token)

    const payload = JSON.parse(decodeURIComponent(atob(token.split('.')[1].replace(/-/g, '+').replace(/_/g, '/')).split('').map(c => '%' + ('00' + c.charCodeAt(0).toString(16)).slice(-2)).join('')))
    authStore.setUser({
      id: Number(payload.sub),
      nickname: payload.nickname || '',
      role: payload.role || 'USER'
    })

    router.push('/')
  } else {
    router.push('/login')
  }
})
</script>