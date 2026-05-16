<template>
  <header class="header">
    <div class="header-inner">
      <div class="logo" @click="router.push('/')">
        <img src="https://nng-phinf.pstatic.net/MjAyNTA5MTVfMTE0/MDAxNzU3OTM2MDU3MzUy.uSdDXT2v-4TJ1-HkGBGu5eCXRsoUI7VAf4WAvbjcWS8g.q1R5--8EzyAKBOftSIb-sfOlrIxFOas40uO7AKdvZQsg.JPEG/image.jpg?type=f120_120_na" alt="혈액" class="logo-img" />
        <div>
          <div class="logo-name">혈액 중대</div>
          <div class="logo-sub">비공식 팬카페</div>
        </div>
      </div>

      <nav class="nav">
        <RouterLink to="/" class="nav-item">홈</RouterLink>
        <RouterLink to="/board/notice" class="nav-item">공지</RouterLink>
        <RouterLink to="/board/free" class="nav-item">자유게시판</RouterLink>
        <RouterLink to="/board/fanart" class="nav-item">팬아트</RouterLink>
        <RouterLink 
          :to="authStore.isAdmin() ? '/board/letter' : '/board/letter/write'" class="nav-item">
          팬레터
        </RouterLink>

      </nav>

      <div class="header-right">
        <template v-if="authStore.isLoggedIn()">
          <span class="nick">{{ authStore.user?.nickname }} 님</span>
          <button class="btn-out" @click="logout">로그아웃</button>
          <button @click="goAdmin" class="nav-item">관리자 페이지</button>
        </template>
        <template v-else>
          <button class="btn-login" @click="router.push('/login')">로그인</button>
          <button class="btn-login" @click="router.push('/signup')">회원가입</button>
          <button @click="goAdmin" class="nav-item">관리자 페이지</button>
        </template>
      </div>
    </div>
  </header>
</template>

<script setup>
import { useRouter, RouterLink } from 'vue-router'
import { useAuthStore } from '@/stores/auth'

const goAdmin = () => {
  window.open('/admin.html?t=' + Date.now(), '_blank');
}

const router = useRouter()
const authStore = useAuthStore()

function logout() {
  authStore.logout()
  router.push('/')
}
</script>

<style scoped>
.header {
  position: fixed; top: 0; left: 0; right: 0; z-index: 100;
  height: 62px;
  display: flex; align-items: center;
  background: rgba(19,21,15,0.88);
  backdrop-filter: blur(28px) saturate(1.4);
  border-bottom: 1px solid var(--border);
}

.header-inner {
  max-width: 1280px; margin: 0 auto; padding: 0 32px;
  width: 100%; display: flex; align-items: center; gap: 32px;
}

.logo {
  display: flex; align-items: center; gap: 10px;
  cursor: pointer; flex-shrink: 0;
}

.logo-img {
  width: 34px; height: 34px;
  border-radius: 10px; object-fit: cover;
}

.logo-name {
  font-family: 'Bebas Neue', sans-serif;
  font-size: 21px; letter-spacing: 0.1em; line-height: 1;
}

.logo-sub {
  font-size: 9.5px; color: var(--grey);
  letter-spacing: 0.06em; margin-top: 2px;
}

.nav {
  display: flex; flex: 1; gap: 2px;
}

.nav a {
  padding: 7px 14px; font-size: 13px; color: var(--grey-light);
  border-radius: 999px; transition: all 0.15s;
  text-decoration: none;
}

.nav a:hover {
  background: rgba(255,255,255,0.06); color: var(--white);
}

.nav-item {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  height: 42px;
  padding: 0 16px;
  border: none;
  background: transparent;
  color: #fff;
  text-decoration: none;
  font-size: 15px;
  cursor: pointer;
  box-sizing: border-box;
}

.nav-item:hover {
  background: rgba(255,255,255,0.08);
  border-radius: 8px;
}

.nav a.router-link-active {
  background: var(--sand-dim); color: var(--sand);
}

.header-right {
  display: flex; align-items: center; gap: 10px; flex-shrink: 0;
}

.nick {
  font-size: 12px; color: var(--grey-light);
}

.btn-out {
  padding: 6px 16px; border-radius: 999px;
  border: 1px solid var(--border-hover); background: transparent;
  color: var(--grey-light); font-size: 11px; font-family: inherit;
  cursor: pointer; transition: all 0.15s;
}

.btn-out:hover {
  border-color: var(--sand-border); color: var(--sand);
}

.btn-login {
  padding: 6px 16px; border-radius: 999px;
  border: 1px solid var(--sand-border); background: var(--sand-dim);
  color: var(--sand); font-size: 11px; font-family: inherit;
  cursor: pointer; transition: all 0.15s;
}

.btn-login:hover {
  background: rgba(212,194,126,0.22);
}
</style>