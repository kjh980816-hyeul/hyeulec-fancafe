<template>
  <div class="page">
    <div class="inner">
      <div class="wtop">
        <h1 class="wtitle">게시글 수정</h1>
        <p class="wdesc">{{ boardName }}</p>
      </div>

      <div class="wform" v-if="loaded">
        <input
          v-model="title"
          type="text"
          placeholder="제목을 입력하세요"
          maxlength="100"
          class="winput"
        />
        <textarea
          v-model="content"
          placeholder="내용을 입력하세요"
          rows="16"
          class="wtextarea"
        />
        <p v-if="errorMsg" class="error">{{ errorMsg }}</p>
        <div class="wbtns">
          <button class="btn-cancel" @click="goBack">취소</button>
          <button class="btn-submit" @click="submit">수정완료</button>
        </div>
      </div>

      <div v-else class="loading">불러오는 중...</div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { getPost, updatePost } from '@/api/board'

const route = useRoute()
const router = useRouter()

const title = ref('')
const content = ref('')
const errorMsg = ref('')
const loaded = ref(false)

const boardMeta = {
  notice: '공지사항',
  free: '자유게시판',
  fanart: '팬아트',
  video: '영상/클립',
  letter: '팬레터',
}
const boardName = computed(() => boardMeta[route.params.slug] || '')

onMounted(async () => {
  try {
    const res = await getPost(route.params.id)
    title.value = res.data.title
    content.value = res.data.content
    loaded.value = true
  } catch (e) {
    errorMsg.value = '게시글을 불러오지 못했습니다.'
  }
})

async function submit() {
  if (!title.value.trim()) { errorMsg.value = '제목을 입력해주세요.'; return }
  if (!content.value.trim()) { errorMsg.value = '내용을 입력해주세요.'; return }
  try {
    await updatePost(route.params.id, { title: title.value, content: content.value })
    router.push(`/board/${route.params.slug}/${route.params.id}`)
  } catch (e) {
    errorMsg.value = '수정에 실패했습니다.'
  }
}

function goBack() {
  router.push(`/board/${route.params.slug}/${route.params.id}`)
}
</script>

<style scoped>
.page { padding-top: 62px; min-height: 100vh; }
.inner { max-width: 820px; margin: 0 auto; padding: 44px 32px 88px; }
.loading { padding-top: 80px; text-align: center; color: var(--grey); }

.wtop {
  margin-bottom: 28px; padding-bottom: 20px;
  border-bottom: 1px solid var(--border);
}
.wtitle {
  font-family: 'Bebas Neue', sans-serif;
  font-size: 42px; letter-spacing: 0.05em; line-height: 1;
}
.wdesc { font-size: 12px; color: var(--grey); margin-top: 4px; }

.wform { display: flex; flex-direction: column; gap: 12px; }

.winput {
  width: 100%; padding: 14px 18px;
  background: var(--card); border: 1px solid var(--border); border-radius: var(--r-sm);
  color: var(--white); font-size: 15px; font-family: inherit;
  outline: none; transition: border-color 0.15s;
}
.winput:focus { border-color: var(--sand-border); }
.winput::placeholder { color: var(--grey); }

.wtextarea {
  width: 100%; padding: 14px 18px;
  background: var(--card); border: 1px solid var(--border); border-radius: var(--r-sm);
  color: var(--white); font-size: 14px; font-family: inherit;
  outline: none; transition: border-color 0.15s;
  resize: vertical; line-height: 1.7;
}
.wtextarea:focus { border-color: var(--sand-border); }
.wtextarea::placeholder { color: var(--grey); }

.error { color: var(--red); font-size: 13px; }

.wbtns { display: flex; justify-content: flex-end; gap: 8px; margin-top: 8px; }

.btn-cancel {
  padding: 10px 24px; border-radius: 999px;
  border: 1px solid var(--border-hover); background: transparent;
  color: var(--grey-light); font-size: 13px; font-family: inherit;
  cursor: pointer; transition: all 0.15s;
}
.btn-cancel:hover { border-color: rgba(255,255,255,0.25); color: var(--white); }

.btn-submit {
  padding: 10px 28px; border-radius: 999px;
  background: var(--sand); color: #111; border: none;
  font-size: 13px; font-weight: 700; font-family: inherit;
  cursor: pointer; transition: all 0.15s;
}
.btn-submit:hover { background: #ddd0a0; transform: translateY(-1px); }
</style>