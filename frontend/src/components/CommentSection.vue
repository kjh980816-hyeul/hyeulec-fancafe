<template>
  <div class="csec">
    <div class="ctrow">
      <div class="clabel">댓글</div>
      <div class="ccnt">{{ comments.length }}개</div>
    </div>

    <!-- 댓글 작성 -->
    <div v-if="authStore.isLoggedIn()" class="ciw">
      <textarea v-model="newContent" placeholder="댓글을 남겨보세요" rows="3" />
      <div class="cif">
        <button class="btn-cmt" @click="submitComment">등록</button>
      </div>
    </div>
    <p v-else class="login-msg">댓글을 작성하려면 로그인이 필요합니다.</p>

    <!-- 댓글 목록 -->
    <div class="clist">
      <div v-for="comment in comments" :key="comment.id" class="citem">
        <div class="ctop">
          <span class="cnick">{{ comment.nickname }}</span>
          <span class="cdate">{{ formatDate(comment.createdAt) }}</span>
        </div>

        <div v-if="editingId === comment.id" class="cedit">
          <textarea v-model="editContent" rows="2" />
          <div class="cedit-btns">
            <button class="btn-cmt" @click="submitEdit(comment.id)">수정완료</button>
            <button class="btn-cancel" @click="cancelEdit">취소</button>
          </div>
        </div>
        <p v-else class="cbody">{{ comment.content }}</p>

        <div class="cacts">
          <button v-if="authStore.isLoggedIn()" class="cbtn" @click="toggleReply(comment.id)">답글</button>
          <template v-if="isMyComment(comment)">
            <button class="cbtn" @click="startEdit(comment)">수정</button>
            <button class="cbtn" @click="removeComment(comment.id)">삭제</button>
          </template>
        </div>

        <!-- 대댓글 작성 -->
        <div v-if="replyingTo === comment.id" class="ciw reply-input">
          <textarea v-model="replyContent" placeholder="답글을 입력하세요" rows="2" />
          <div class="cif">
            <button class="btn-cancel" @click="replyingTo = null">취소</button>
            <button class="btn-cmt" @click="submitReply(comment.id)">등록</button>
          </div>
        </div>

        <!-- 대댓글 목록 -->
        <div v-if="comment.replies?.length > 0" class="creply-list">
          <div v-for="reply in comment.replies" :key="reply.id" class="citem reply">
            <div class="ctop">
              <span class="cnick">↳ {{ reply.nickname }}</span>
              <span class="cdate">{{ formatDate(reply.createdAt) }}</span>
            </div>

            <div v-if="editingId === reply.id" class="cedit">
              <textarea v-model="editContent" rows="2" />
              <div class="cedit-btns">
                <button class="btn-cmt" @click="submitEdit(reply.id)">수정완료</button>
                <button class="btn-cancel" @click="cancelEdit">취소</button>
              </div>
            </div>
            <p v-else class="cbody">{{ reply.content }}</p>

            <div class="cacts">
              <template v-if="isMyComment(reply)">
                <button class="cbtn" @click="startEdit(reply)">수정</button>
                <button class="cbtn" @click="removeComment(reply.id)">삭제</button>
              </template>
            </div>
          </div>
        </div>
      </div>

      <p v-if="comments.length === 0" class="empty">첫 댓글을 작성해보세요!</p>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useAuthStore } from '@/stores/auth'
import { getComments, createComment, updateComment, deleteComment } from '@/api/comment'

const props = defineProps({ postId: { type: Number, required: true } })
const authStore = useAuthStore()

const comments = ref([])
const newContent = ref('')
const replyingTo = ref(null)
const replyContent = ref('')
const editingId = ref(null)
const editContent = ref('')

onMounted(() => loadComments())

async function loadComments() {
  try {
    const res = await getComments(props.postId)
    comments.value = res.data
  } catch (e) { console.error(e) }
}

async function submitComment() {
  if (!newContent.value.trim()) return
  try {
    await createComment({ postId: props.postId, parentId: null, content: newContent.value })
    newContent.value = ''
    loadComments()
  } catch (e) { alert('댓글 작성 실패') }
}

async function submitReply(parentId) {
  if (!replyContent.value.trim()) return
  try {
    await createComment({ postId: props.postId, parentId, content: replyContent.value })
    replyContent.value = ''
    replyingTo.value = null
    loadComments()
  } catch (e) { alert('답글 작성 실패') }
}

function startEdit(comment) { editingId.value = comment.id; editContent.value = comment.content }
function cancelEdit() { editingId.value = null; editContent.value = '' }

async function submitEdit(id) {
  if (!editContent.value.trim()) return
  try {
    await updateComment(id, { content: editContent.value })
    cancelEdit(); loadComments()
  } catch (e) { alert('수정 실패') }
}

async function removeComment(id) {
  if (!confirm('댓글을 삭제하시겠습니까?')) return
  try { await deleteComment(id); loadComments() }
  catch (e) { alert('삭제 실패') }
}

function toggleReply(id) { replyingTo.value = replyingTo.value === id ? null : id; replyContent.value = '' }
function isMyComment(c) { return authStore.user?.id === c.userId }
function formatDate(d) {
  if (!d) return ''
  return new Date(d).toLocaleDateString('ko-KR', { month: '2-digit', day: '2-digit' }).replace('. ', '.').replace('.', '')
}
</script>

<style scoped>
.csec { margin-top: 56px; }

.ctrow { display: flex; align-items: baseline; gap: 10px; margin-bottom: 18px; }
.clabel { font-family: 'Bebas Neue', sans-serif; font-size: 26px; letter-spacing: 0.06em; }
.ccnt { font-size: 12px; color: var(--sand); }

.ciw {
  border: 1px solid var(--border); border-radius: var(--r);
  background: var(--card); margin-bottom: 20px; overflow: hidden; transition: border-color 0.15s;
}
.ciw:focus-within { border-color: var(--sand-border); }
.ciw textarea {
  width: 100%; padding: 16px 18px; background: transparent;
  border: none; color: var(--white); font-size: 14px;
  font-family: inherit; resize: none; outline: none; line-height: 1.65;
}
.ciw textarea::placeholder { color: var(--grey); }

.reply-input { margin-top: 12px; }

.cif {
  padding: 10px 16px; border-top: 1px solid var(--border);
  display: flex; justify-content: flex-end; gap: 8px;
}

.btn-cmt {
  padding: 8px 20px; border-radius: 999px; background: var(--sand); color: #111;
  border: none; font-size: 12px; font-weight: 700; font-family: inherit;
  cursor: pointer; transition: all 0.15s;
}
.btn-cmt:hover { background: #ddd0a0; }

.btn-cancel {
  padding: 8px 16px; border-radius: 999px;
  border: 1px solid var(--border-hover); background: transparent;
  color: var(--grey-light); font-size: 12px; font-family: inherit; cursor: pointer;
}

.login-msg { font-size: 13px; color: var(--grey); margin-bottom: 24px; }

.clist { display: flex; flex-direction: column; }

.citem { padding: 18px 0; border-bottom: 1px solid var(--border); }
.citem.reply { padding: 12px 0; border-bottom: none; }

.ctop { display: flex; gap: 10px; align-items: center; margin-bottom: 8px; }
.cnick { font-size: 13px; font-weight: 700; }
.cdate { font-size: 11px; color: var(--grey); }

.cbody { font-size: 14px; color: rgba(240,237,229,0.72); line-height: 1.7; font-weight: 300; }

.cacts { display: flex; gap: 12px; margin-top: 8px; }
.cbtn {
  font-size: 11px; color: var(--grey); background: none; border: none;
  cursor: pointer; font-family: inherit; padding: 0; transition: color 0.15s;
}
.cbtn:hover { color: var(--grey-light); }

.cedit { margin-top: 4px; }
.cedit textarea {
  width: 100%; padding: 10px 14px; background: var(--card);
  border: 1px solid var(--sand-border); border-radius: var(--r-sm);
  color: var(--white); font-size: 14px; font-family: inherit;
  resize: none; outline: none; line-height: 1.65;
}
.cedit-btns { display: flex; gap: 8px; margin-top: 8px; }

.creply-list {
  margin-left: 20px; margin-top: 8px;
  padding-left: 16px; border-left: 2px solid var(--border);
}

.empty { padding: 32px 0; text-align: center; color: var(--grey); font-size: 14px; }
</style>