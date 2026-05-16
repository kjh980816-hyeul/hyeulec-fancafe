<template>
  <div class="auth-wrap">
    <div class="auth-box">
      <h2 class="auth-title">로그인</h2>

      <div class="form-group">
        <label>이메일</label>
        <input v-model="email" type="email" placeholder="이메일을 입력하세요" @keyup.enter="login" />
      </div>
      <div class="form-group">
        <label>비밀번호</label>
        <input v-model="password" type="password" placeholder="비밀번호를 입력하세요" @keyup.enter="login" />
      </div>

      <p v-if="errorMsg" class="error">{{ errorMsg }}</p>

      <button class="btn-primary" @click="login" :disabled="loading">
        {{ loading ? '로그인 중...' : '로그인' }}
      </button>

      <p class="auth-link">
        계정이 없으신가요?
        <RouterLink to="/signup">회원가입</RouterLink>
      </p>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter, RouterLink } from 'vue-router'
import { useAuthStore } from '@/stores/auth'
import api from '@/api'

const router = useRouter()
const authStore = useAuthStore()

const email = ref('')
const password = ref('')
const errorMsg = ref('')
const loading = ref(false)

async function login() {
  if (!email.value.trim() || !password.value) {
    errorMsg.value = '이메일과 비밀번호를 입력해주세요.'
    return
  }
  loading.value = true
  errorMsg.value = ''
  try {
    const res = await api.post('/users/login', {
      email: email.value,
      password: password.value
    })
    authStore.setToken(res.data.accessToken)
    authStore.setUser({
      id: res.data.user.id,
      nickname: res.data.user.nickname,
      role: res.data.user.role
    })
    router.push('/')
  } catch (e) {
    errorMsg.value = e.response?.data || '이메일 또는 비밀번호가 올바르지 않습니다.'
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.auth-wrap {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: var(--bg);
  padding: 20px;
}

.auth-box {
  width: 100%;
  max-width: 400px;
  background: #fff;
  border: 1px solid var(--border);
  border-radius: 12px;
  padding: 40px 36px;
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.auth-title {
  font-size: 22px;
  font-weight: 700;
  color: var(--text);
  margin-bottom: 4px;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.form-group label {
  font-size: 13px;
  color: var(--text-light);
  font-weight: 600;
}

.form-group input {
  padding: 10px 14px;
  border: 1px solid var(--border);
  border-radius: 8px;
  font-size: 14px;
  background: var(--bg);
  color: var(--text);
  outline: none;
  transition: border-color 0.15s;
}

.form-group input:focus {
  border-color: var(--primary);
}

.btn-primary {
  padding: 12px;
  background: var(--primary);
  color: #fff;
  border: none;
  border-radius: 8px;
  font-size: 15px;
  font-weight: 600;
  cursor: pointer;
  transition: background 0.15s;
  margin-top: 4px;
}

.btn-primary:hover:not(:disabled) {
  background: var(--primary-dark);
}

.btn-primary:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.error {
  color: #e53935;
  font-size: 13px;
}

.auth-link {
  text-align: center;
  font-size: 13px;
  color: var(--text-light);
}

.auth-link a {
  color: var(--primary);
  font-weight: 600;
  text-decoration: underline;
}
</style>
