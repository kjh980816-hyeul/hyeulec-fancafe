<template>
  <div class="page">
    <div class="inner" v-if="post">
      <div class="dey">{{ boardName }}</div>
      <h1 class="dtitle">{{ post.title }}</h1>
      <div class="dmeta">
        <span>{{ post.nickname }}</span>
        <span>{{ formatDate(post.createdAt) }}</span>
        <span>조회 {{ post.viewCount }}</span>
        <span
          class="like-badge"
          :class="{ liked: liked }"
          @click="onLike"
        >좋아요 {{ likeCount }}</span>
      </div>

      <img
        v-if="post.imageUrl"
        :src="`http://www.치지직혈액.kr:8080${post.imageUrl}`"
        class="dimg"
        alt="첨부 이미지"
      />

      <div class="dbody">{{ post.content }}</div>

      <div class="dact">
        <button class="btn-back" @click="goBack">목록</button>
        <template v-if="isMyPost">
          <button class="btn-edit" @click="goEdit">수정</button>
          <button class="btn-del" @click="removePost">삭제</button>
        </template>
      </div>

      <CommentSection :postId="post.id" />
    </div>

    <div v-else class="loading">불러오는 중...</div>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useAuthStore } from '@/stores/auth'
import { getPost, deletePost } from '@/api/board'
import { toggleLike, getLikeStatus } from '@/api/like'
import CommentSection from '@/components/CommentSection.vue'

const route = useRoute()
const router = useRouter()
const authStore = useAuthStore()

const post = ref(null)
const liked = ref(false)
const likeCount = ref(0)

const boardMeta = {
  notice: '공지사항',
  free: '자유게시판',
  fanart: '팬아트',
  video: '영상/클립',
  letter: '팬레터',
}

const boardName = computed(() => boardMeta[route.params.slug] || '')
const isMyPost = computed(() => authStore.user?.id === post.value?.userId)

onMounted(async () => {
  try {
    const res = await getPost(route.params.id)
    post.value = res.data
    likeCount.value = res.data.likeCount
  } catch (e) {
    console.error(e)
  }

  if (authStore.isLoggedIn()) {
    try {
      const likeRes = await getLikeStatus(route.params.id)
      liked.value = likeRes.data.liked
      likeCount.value = likeRes.data.likeCount
    } catch (e) {
      console.error(e)
    }
  }
})

async function onLike() {
  if (!authStore.isLoggedIn()) {
    alert('로그인이 필요합니다.')
    return
  }
  try {
    const res = await toggleLike(route.params.id)
    liked.value = res.data.liked
    likeCount.value = res.data.likeCount
  } catch (e) {
    console.error(e)
  }
}

function goBack() {
  router.push(`/board/${route.params.slug}`)
}

function goEdit() {
  router.push(`/board/${route.params.slug}/${route.params.id}/edit`)
}

async function removePost() {
  if (!confirm('정말 삭제하시겠습니까?')) return
  try {
    await deletePost(route.params.id)
    router.push(`/board/${route.params.slug}`)
  } catch (e) {
    alert('삭제 실패했습니다.')
  }
}

function formatDate(d) {
  if (!d) return ''
  return new Date(d).toLocaleDateString('ko-KR', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit'
  })
}
</script>

<style scoped>
.page { padding-top: 62px; min-height: 100vh; }
.inner { max-width: 820px; margin: 0 auto; padding: 44px 32px 88px; }
.loading { padding-top: 120px; text-align: center; color: var(--grey); }

.dey {
  font-size: 10px; letter-spacing: 0.22em; color: var(--sand);
  text-transform: uppercase; margin-bottom: 12px;
  display: flex; align-items: center; gap: 10px;
}
.dey::before { content: ''; width: 18px; height: 1px; background: var(--sand); }

.dtitle {
  font-family: 'Bebas Neue', sans-serif;
  font-size: 48px; letter-spacing: 0.03em; line-height: 1.05; margin-bottom: 16px;
}

.dmeta {
  display: flex; gap: 6px; font-size: 12px; color: var(--grey);
  padding-bottom: 22px; border-bottom: 1px solid var(--border);
  margin-bottom: 32px; flex-wrap: wrap;
}
.dmeta span {
  background: var(--card); border: 1px solid var(--border);
  padding: 5px 14px; border-radius: 999px;
}

.like-badge {
  cursor: pointer;
  transition: all 0.15s;
  user-select: none;
}
.like-badge:hover {
  border-color: rgba(200, 80, 80, 0.4) !important;
  color: #e07070;
}
.like-badge.liked {
  background: rgba(200, 80, 80, 0.15) !important;
  border-color: rgba(200, 80, 80, 0.4) !important;
  color: #e07070;
}

.dimg {
  max-width: 600px; width: 100%; height: auto;
  border-radius: var(--r); margin-bottom: 28px;
  border: 1px solid var(--border);
}

.dbody {
  font-size: 15px; line-height: 1.9;
  color: rgba(240, 237, 229, 0.75); font-weight: 300;
  margin-bottom: 32px; white-space: pre-wrap;
}

.dact {
  display: flex; gap: 8px; padding-top: 22px;
  border-top: 1px solid var(--border);
}

.btn-back {
  padding: 10px 22px; border-radius: 999px;
  border: 1px solid var(--border-hover); background: transparent;
  color: var(--grey-light); font-size: 12px; font-family: inherit;
  cursor: pointer; transition: all 0.15s;
}
.btn-back:hover { border-color: rgba(255, 255, 255, 0.25); color: var(--white); }

.btn-edit {
  padding: 10px 22px; border-radius: 999px;
  border: 1px solid var(--sand-border); background: var(--sand-dim);
  color: var(--sand); font-size: 12px; font-family: inherit; cursor: pointer;
}

.btn-del {
  padding: 10px 22px; border-radius: 999px;
  border: 1px solid rgba(200, 80, 80, 0.3); background: rgba(200, 80, 80, 0.08);
  color: var(--red); font-size: 12px; font-family: inherit; cursor: pointer;
}
</style>