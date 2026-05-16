<template>
  <div class="page">
    <div class="inner">
      <div class="brd-header">
        <div>
          <h1 class="brd-title">{{ boardName }}</h1>
          <p class="brd-desc">{{ boardDesc }}</p>
        </div>
        <button
           v-if="authStore.isLoggedIn() && (currentSlug !== 'notice' || authStore.isAdmin())"
           class="btn-write"
           @click="goWrite"
        >글쓰기</button>
      </div>

      <div class="post-table-wrap">
        <div class="post-list-header">
          <span style="text-align:center">No.</span>
          <span>제목</span>
          <span>작성자</span>
          <span>조회</span>
          <span>좋아요</span>
          <span>날짜</span>
        </div>
        <div
          v-for="post in posts"
          :key="post.id"
          class="post-item"
          @click="goDetail(post.id)"
        >
          <span class="pn">{{ post.id }}</span>
          <span class="pt">{{ post.title }}</span>
          <span class="pa">{{ post.nickname }}</span>
          <span class="pc">{{ post.viewCount }}</span>
          <span class="pc">{{ post.likeCount }}</span>
          <span class="pd">{{ formatDate(post.createdAt) }}</span>
        </div>

        <div v-if="posts.length === 0" class="empty">
          아직 게시글이 없습니다.
        </div>
      </div>

      <div class="pagination">
        <button
          v-for="p in totalPages"
          :key="p"
          class="pgb"
          :class="{ on: p === currentPage }"
          @click="loadPosts(p)"
        >{{ p }}</button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useAuthStore } from '@/stores/auth'
import { getPostList } from '@/api/board'

const route = useRoute()
const router = useRouter()
const authStore = useAuthStore()

const posts = ref([])
const currentPage = ref(1)
const totalPages = ref(1)
const boardName = ref('')
const boardDesc = ref('')

// letter 고정 경로일 때 slug가 undefined가 되는 문제 해결
const currentSlug = computed(() => route.params.slug || 'letter')

const boardMeta = {
  notice: { name: '공지사항', desc: '중대 공지사항을 확인하세요' },
  free:   { name: '자유게시판', desc: '자유롭게 이야기해요' },
  fanart: { name: '팬아트', desc: '팬아트를 공유해요' },
  letter: { name: '팬레터', desc: '혈액님께 팬레터를 보내요' },
}

onMounted(() => {
  setMeta()
  loadPosts(1)
})

watch(() => route.params.slug, () => {
  setMeta()
  loadPosts(1)
})

function setMeta() {
  boardName.value = boardMeta[currentSlug.value]?.name || currentSlug.value
  boardDesc.value = boardMeta[currentSlug.value]?.desc || ''
}

async function loadPosts(page) {
  try {
    const res = await getPostList(currentSlug.value, page)
    posts.value = res.data.posts
    currentPage.value = res.data.page
    totalPages.value = res.data.totalPages
  } catch (e) { console.error(e) }
}

function goDetail(id) {
  router.push(`/board/${currentSlug.value}/${id}`)
}

function goWrite() {
  router.push(`/board/${currentSlug.value}/write`)
}

function formatDate(d) {
  if (!d) return ''
  return new Date(d).toLocaleDateString('ko-KR', { month: '2-digit', day: '2-digit' }).replace('. ', '.').replace('.', '')
}
</script>

<style scoped>
.page { padding-top: 62px; min-height: 100vh; }
.inner { max-width: 1100px; margin: 0 auto; padding: 44px 32px 88px; }

.brd-header {
  display: flex; justify-content: space-between; align-items: flex-end;
  margin-bottom: 24px; padding-bottom: 20px;
  border-bottom: 1px solid var(--border);
}
.brd-title {
  font-family: 'Bebas Neue', sans-serif;
  font-size: 42px; letter-spacing: 0.05em; line-height: 1;
}
.brd-desc { font-size: 12px; color: var(--grey); margin-top: 4px; }

.btn-write {
  padding: 10px 22px; border-radius: 999px;
  border: 1px solid var(--sand-border); background: var(--sand-dim);
  color: var(--sand); font-size: 12px; font-weight: 700; font-family: inherit;
  letter-spacing: 0.04em; cursor: pointer; transition: all 0.15s;
}
.btn-write:hover { background: rgba(212,194,126,0.22); transform: translateY(-1px); }

.post-table-wrap {
  background: var(--card); border: 1px solid var(--border);
  border-radius: var(--r); overflow: hidden;
}

.post-list-header {
  display: grid;
  grid-template-columns: 56px 1fr 96px 56px 56px 96px;
  gap: 16px; padding: 12px 22px; border-bottom: 1px solid var(--border);
  background: rgba(0,0,0,0.18);
}
.post-list-header span {
  font-size: 10px; color: var(--grey); letter-spacing: 0.1em; text-transform: uppercase;
}
.post-list-header span:not(:nth-child(2)) { text-align: center; }
.post-list-header span:last-child { text-align: right; }

.post-item {
  display: grid;
  grid-template-columns: 56px 1fr 96px 56px 56px 96px;
  gap: 16px; align-items: center; padding: 15px 22px;
  border-bottom: 1px solid var(--border); cursor: pointer; transition: background 0.12s;
}
.post-item:last-child { border-bottom: none; }
.post-item:hover { background: rgba(255,255,255,0.03); }

.pn { font-size: 12px; color: var(--grey); text-align: center; }
.pt { font-size: 14px; color: var(--white); }
.pa { font-size: 12px; color: var(--grey-light); text-align: center; }
.pc { font-size: 12px; color: var(--grey); text-align: center; }
.pd { font-size: 12px; color: var(--grey); text-align: right; }

.empty { padding: 48px; text-align: center; color: var(--grey); font-size: 14px; }

.pagination { display: flex; gap: 6px; justify-content: center; margin-top: 32px; }
.pgb {
  width: 36px; height: 36px; border-radius: 999px;
  border: 1px solid var(--border); background: transparent;
  color: var(--grey-light); font-size: 13px; cursor: pointer;
  font-family: inherit; transition: all 0.15s;
}
.pgb.on { background: var(--sand-dim); border-color: var(--sand-border); color: var(--sand); }
.pgb:hover:not(.on) { border-color: var(--border-hover); color: var(--white); }
</style>