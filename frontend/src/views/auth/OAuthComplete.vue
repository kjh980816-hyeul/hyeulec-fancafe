<template>
  <div class="complete-wrap">
    <h2>추가 정보 입력</h2>
    <p>사용할 닉네임을 입력해주세요!</p>
    <input v-model="nickname" type="text" placeholder="닉네임" maxlength="20" />
    <button @click="completeSignUp">완료</button>
    <p v-if="errorMsg" class="error">{{ errorMsg }}</p>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useAuthStore } from '@/stores/auth'
import api from '@/api'

const router = useRouter()
const route = useRoute()
const authStore = useAuthStore()

const nickname = ref('')
const errorMsg = ref('')
const userId = ref(null)

onMounted(() => {
  const token = route.query.token
  userId.value = route.query.userId
  console.log('token:', token)      // 이 줄 추가
  console.log('userId:', userId.value) // 이 줄 추가

  if (token) {
    authStore.setToken(token)
  } else {
    router.push('/login')
  }
})

async function completeSignUp() {
  if (!nickname.value.trim()) {
    errorMsg.value = '닉네임을 입력해주세요.'
    return
  }

  try {
    const token = route.query.token
    await api.post('/api/users/complete-signup',
      {
        userId: userId.value,
        nickname: nickname.value
      },
      {
        headers: {
          Authorization: `Bearer ${token}`
        }
      }
    )
    // 유저 정보 저장 추가!
    authStore.setUser({
      id: Number(userId.value),
      nickname: nickname.value,
      role: 'USER'
    })
    router.push('/')
  } catch (e) {
    errorMsg.value = e.response?.data || '닉네임 설정에 실패했습니다.'
  }
}
</script>

<style scoped>
.complete-wrap {
  max-width: 400px;
  margin: 100px auto;
  display: flex;
  flex-direction: column;
  gap: 12px;
}
input {
  padding: 10px;
  border: 1px solid #ccc;
  border-radius: 6px;
}
button {
  padding: 10px;
  background: #e53935;
  color: white;
  border: none;
  border-radius: 6px;
  cursor: pointer;
}
.error {
  color: red;
  font-size: 14px;
}
</style>