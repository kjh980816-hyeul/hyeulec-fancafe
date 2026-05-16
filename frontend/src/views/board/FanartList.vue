<template>
  <div class="page">
    <div class="inner">
      <div class="brd-header">
        <div>
          <h1 class="brd-title">팬아트</h1>
          <p class="brd-desc">혈액 중대 팬아트를 공유해요</p>
        </div>
        <button v-if="authStore.isLoggedIn()" class="btn-write" @click="showUpload = !showUpload">
          {{ showUpload ? '✕ 닫기' : '+ 올리기' }}
        </button>
      </div>

      <!-- 업로드 폼 -->
      <div v-if="showUpload" class="upload-form">
        <div class="form-row">
          <input v-model="title" type="text" placeholder="제목을 입력하세요" maxlength="100" />
        </div>
        <div class="form-row">
          <label class="file-label">
            <span>{{ selectedFile ? selectedFile.name : '이미지 선택' }}</span>
            <input type="file" accept="image/*" @change="onFileChange" hidden />
          </label>
        </div>
        <div class="form-row">
          <textarea v-model="content" placeholder="내용을 입력하세요 (선택)" rows="3" />
        </div>
        <p v-if="errorMsg" class="error">{{ errorMsg }}</p>
        <button class="btn-submit" @click="submitPost">등록</button>
      </div>

      <!-- 팬아트 그리드 -->
      <div class="fanart-grid">
        <div
          v-for="post in posts"
          :key="post.id"
          class="fc"
          @click="goDetail(post.id)"
        >
          <div class="fii">
            <img
              v-if="post.imageUrl"
              :src="`http://www.치지직혈액.kr:8080${post.imageUrl}`"
              :alt="post.title"
              class="fimg"
            />
            <div v-else class="fimg-empty"></div>
            <div class="fo">
              <div class="fn">{{ post.nickname }}</div>
              <div class="ft">{{ post.title }}</div>
            </div>
          </div>
        </div>
      </div>

      <p v-if="posts.length === 0" class="empty">아직 팬아트가 없습니다.</p>

      <!-- 페이지네이션 -->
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
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useAuthStore } from '@/stores/auth'
import { getPostList, createPost } from '@/api/board'
import api from '@/api'

const router = useRouter()
const authStore = useAuthStore()

const posts = ref([])
const currentPage = ref(1)
const totalPages = ref(1)
const showUpload = ref(false)
const title = ref('')
const content = ref('')
const selectedFile = ref(null)
const errorMsg = ref('')

const BOARD_SLUG = 'fanart'

onMounted(() => loadPosts(1))

async function loadPosts(page) {
  try {
    const res = await getPostList(BOARD_SLUG, page)
    posts.value = res.data.posts
    currentPage.value = res.data.page
    totalPages.value = res.data.totalPages
  } catch (e) { console.error(e) }
}

function onFileChange(e) { selectedFile.value = e.target.files[0] }

async function submitPost() {
  if (!title.value.trim()) { errorMsg.value = '제목을 입력해주세요.'; return }
  if (!selectedFile.value) { errorMsg.value = '이미지를 선택해주세요.'; return }
  try {
    const formData = new FormData()
    formData.append('file', selectedFile.value)
    const uploadRes = await api.post('/api/files/upload', formData, {
      headers: { 'Content-Type': 'multipart/form-data' }
    })
    const imageUrl = uploadRes.data
    const boardRes = await api.get(`/api/boards/${BOARD_SLUG}`)
    await createPost({ boardId: boardRes.data.id, title: title.value, content: content.value || '', imageUrl })
    title.value = ''; content.value = ''; selectedFile.value = null
    showUpload.value = false; errorMsg.value = ''
    loadPosts(1)
  } catch (e) { errorMsg.value = '업로드에 실패했습니다.' }
}

function goDetail(id) { router.push(`/board/fanart/${id}`) }
</script>

<style scoped>
.page { padding-top: 62px; min-height: 100vh; }
.inner { max-width: 1100px; margin: 0 auto; padding: 44px 32px 88px; }

.brd-header {
  display: flex; justify-content: space-between; align-items: flex-end;
  margin-bottom: 24px; padding-bottom: 20px; border-bottom: 1px solid var(--border);
}
.brd-title { font-family: 'Bebas Neue', sans-serif; font-size: 42px; letter-spacing: 0.05em; line-height: 1; }
.brd-desc { font-size: 12px; color: var(--grey); margin-top: 4px; }

.btn-write {
  padding: 10px 22px; border-radius: 999px;
  border: 1px solid var(--sand-border); background: var(--sand-dim);
  color: var(--sand); font-size: 12px; font-weight: 700; font-family: inherit;
  cursor: pointer; transition: all 0.15s;
}
.btn-write:hover { background: rgba(212,194,126,0.22); transform: translateY(-1px); }

/* 업로드 폼 */
.upload-form {
  background: var(--card); border: 1px solid var(--border);
  border-radius: var(--r); padding: 24px; margin-bottom: 28px;
  display: flex; flex-direction: column; gap: 12px;
}
.form-row input[type="text"],
.form-row textarea {
  width: 100%; padding: 12px 16px; background: var(--dark);
  border: 1px solid var(--border); border-radius: var(--r-sm);
  color: var(--white); font-size: 14px; font-family: inherit;
  outline: none; transition: border-color 0.15s; resize: vertical;
}
.form-row input:focus, .form-row textarea:focus { border-color: var(--sand-border); }
.form-row input::placeholder, .form-row textarea::placeholder { color: var(--grey); }

.file-label {
  display: inline-flex; align-items: center;
  padding: 10px 18px; border-radius: 999px;
  border: 1px solid var(--border-hover); background: transparent;
  color: var(--grey-light); font-size: 12px; cursor: pointer; transition: all 0.15s;
}
.file-label:hover { border-color: var(--sand-border); color: var(--sand); }

.error { color: var(--red); font-size: 13px; }

.btn-submit {
  align-self: flex-end; padding: 10px 24px; border-radius: 999px;
  background: var(--sand); color: #111; border: none;
  font-size: 13px; font-weight: 700; font-family: inherit; cursor: pointer; transition: all 0.15s;
}
.btn-submit:hover { background: #ddd0a0; }

/* 팬아트 그리드 */
.fanart-grid { display: grid; grid-template-columns: repeat(3, 1fr); gap: 14px; margin-top: 4px; }

.fc {
  position: relative; cursor: pointer; overflow: hidden;
  background: var(--card); border-radius: var(--r);
  border: 1px solid var(--border); transition: all 0.25s;
  aspect-ratio: 1;
}
.fc:hover { transform: translateY(-5px); box-shadow: 0 18px 44px rgba(0,0,0,0.38); border-color: var(--sand-border); }

.fii { position: absolute; inset: 0; transition: transform 0.5s cubic-bezier(0.25,0,0,1); }
.fc:hover .fii { transform: scale(1.06); }

.fimg { width: 100%; height: 100%; object-fit: cover; }
.fimg-empty { width: 100%; height: 100%; background: var(--dark); }

.fo {
  position: absolute; inset: 0; border-radius: var(--r);
  background: linear-gradient(to top, rgba(19,21,15,0.92) 0%, transparent 55%);
  opacity: 0; transition: opacity 0.3s;
  display: flex; flex-direction: column; justify-content: flex-end; padding: 18px;
}
.fc:hover .fo { opacity: 1; }
.fn { font-size: 13px; font-weight: 700; }
.ft { font-size: 11px; color: var(--grey-light); margin-top: 2px; }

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