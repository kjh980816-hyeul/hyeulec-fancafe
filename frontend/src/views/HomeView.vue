<template>
  <div class="home">
    <!-- 히어로 -->
    <div class="hero">
      <div class="hbg"></div>
      <div class="hgrad"></div>

      <!-- 상단 텍스트 -->
      <div class="hcontent">
        <div class="htag">혈액 중대 팬카페</div>
        <h1 class="htitle">
          보고 또 봐도<br>
          또 보고 싶은<br>
          <span class="ac">그 방송</span>
        </h1>
        <p class="hdesc">탈영병을 잡아라, 군대 감성 컨셉 스트리머 혈액과 함께하는 공간</p>
        <div class="hbtns">
          <a href="https://chzzk.naver.com/5e3c8cabda51d938ca9d1ceda9680203" target="_blank">
            <button class="btn-p">치지직 바로가기</button>
          </a>
          <a href="https://www.youtube.com/@%ED%98%88%EC%95%A1-g8x" target="_blank">
            <button class="btn-g">유튜브 보러가기</button>
          </a>
        </div>
      </div>

      <!-- 하단 인기글 미리보기 -->
      <div class="hpreview">
        <div class="hprow">
          <!-- 자유게시판 인기글 -->
          <div class="hpcard" @click="router.push('/board/free')">
            <div class="hplabel">자유게시판 인기글</div>
            <div class="hplist">
              <div
                v-for="post in freePosts"
                :key="post.id"
                class="hpitem"
                @click.stop="router.push(`/board/free/${post.id}`)"
              >
                <span class="hpitem-title">{{ post.title }}</span>
                <span class="hpitem-nick">{{ post.nickname }}</span>
              </div>
              <div v-if="freePosts.length === 0" class="hpitem">
                <span class="hpitem-title" style="color:var(--grey)">게시글이 없습니다</span>
              </div>
            </div>
          </div>

          <!-- 팬아트 인기글 -->
          <div class="hpcard" @click="router.push('/board/fanart')">
            <div class="hplabel">팬아트 인기글</div>
            <div class="hpfanart">
              <div
                v-for="post in fanartPosts"
                :key="post.id"
                class="hpthumb"
                @click.stop="router.push(`/board/fanart/${post.id}`)"
              >
                <img
                  v-if="post.imageUrl"
                  :src="post.imageUrl"
                  :alt="post.title"
                />
                <div v-else class="hpthumb-empty"></div>
              </div>
              <div v-if="fanartPosts.length === 0" style="color:var(--grey);font-size:12px;">
                팬아트가 없습니다
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getPostList } from '@/api/board'

const router = useRouter()
const freePosts = ref([])
const fanartPosts = ref([])

onMounted(async () => {
  try {
    const freeRes = await getPostList('free', 1)
    freePosts.value = freeRes.data.posts.slice(0, 3)
  } catch (e) { console.error(e) }

  try {
    const fanartRes = await getPostList('fanart', 1)
    fanartPosts.value = fanartRes.data.posts.slice(0, 4)
  } catch (e) { console.error(e) }
})
</script>

<style scoped>
.home { min-height: 100vh; }

/* 히어로 */
.hero {
  height: 100vh;
  position: relative; overflow: hidden;
  display: flex; flex-direction: column;
  padding-top: 62px;
}

.hbg {
  position: absolute; inset: 0; transform: scale(1.04);
  background: url('https://t3.ftcdn.net/jpg/06/36/02/38/360_F_636023830_9zcvXIrPlFe4OsftSjDChjkC9oUuBGsy.jpg') center/cover no-repeat;
  filter: brightness(0.42) saturate(0.6);
}

.hgrad {
  position: absolute; inset: 0;
  background:
    linear-gradient(to right, rgba(19,21,15,0.85) 0%, rgba(19,21,15,0.05) 58%),
    linear-gradient(to top, rgba(19,21,15,1) 0%, transparent 45%);
}

.hcontent {
  position: relative; z-index: 1;
  max-width: 1280px; margin: 0 auto; padding: 0 36px; width: 100%;
  flex: 1; display: flex; flex-direction: column; justify-content: center;
}

.htag {
  display: inline-flex; align-items: center; gap: 10px;
  font-size: 10px; letter-spacing: 0.3em; text-transform: uppercase;
  color: var(--sand); margin-bottom: 16px;
}
.htag::before { content: ''; width: 24px; height: 1px; background: var(--sand); }

.htitle {
  font-family: 'Bebas Neue', sans-serif;
  font-size: clamp(3rem, 6.5vw, 6.5rem);
  line-height: 0.93; letter-spacing: 0.015em;
  color: var(--white); margin-bottom: 16px;
}
.ac { color: var(--sand); }

.hdesc {
  font-size: 13.5px; color: var(--grey-light);
  line-height: 1.75; max-width: 400px;
  margin-bottom: 26px; font-weight: 300;
}

.hbtns { display: flex; gap: 10px; }
.hbtns a { text-decoration: none; }

.btn-p {
  padding: 12px 26px; background: var(--sand); color: #111;
  border: none; border-radius: 999px; font-size: 13px; font-weight: 700;
  font-family: inherit; letter-spacing: 0.05em; cursor: pointer; transition: all 0.2s;
}
.btn-p:hover { background: #ddd0a0; transform: translateY(-2px); box-shadow: 0 10px 28px rgba(212,194,126,0.28); }

.btn-g {
  padding: 12px 26px; background: rgba(255,255,255,0.08); color: var(--white);
  border: 1px solid var(--border-hover); border-radius: 999px;
  font-size: 13px; font-family: inherit; cursor: pointer; transition: all 0.2s;
  backdrop-filter: blur(8px);
}
.btn-g:hover { background: rgba(255,255,255,0.14); transform: translateY(-2px); }

/* 하단 인기글 */
.hpreview {
  position: relative; z-index: 1;
  max-width: 1280px; margin: 0 auto; padding: 0 36px 28px; width: 100%;
}

.hprow { display: grid; grid-template-columns: 1fr 1fr; gap: 14px; }

.hpcard {
  background: rgba(28,31,22,0.82); border: 1px solid rgba(255,255,255,0.1);
  border-radius: var(--r); padding: 16px 20px;
  backdrop-filter: blur(18px); cursor: pointer; transition: all 0.2s;
}
.hpcard:hover { background: rgba(34,37,28,0.96); border-color: var(--sand-border); transform: translateY(-2px); }

.hplabel {
  font-size: 10px; letter-spacing: 0.18em; text-transform: uppercase;
  color: var(--sand); margin-bottom: 10px;
  display: flex; align-items: center; gap: 8px;
}
.hplabel::before { content: ''; width: 14px; height: 1px; background: var(--sand); }

.hplist { display: flex; flex-direction: column; gap: 7px; }

.hpitem { display: flex; justify-content: space-between; align-items: center; gap: 12px; }
.hpitem:hover .hpitem-title { color: var(--sand); }

.hpitem-title {
  font-size: 13px; color: var(--white);
  white-space: nowrap; overflow: hidden; text-overflow: ellipsis; flex: 1;
  transition: color 0.15s;
}
.hpitem-nick { font-size: 11px; color: var(--grey); flex-shrink: 0; }

.hpfanart { display: flex; gap: 8px; }

.hpthumb {
  flex: 1; aspect-ratio: 1; border-radius: 10px;
  overflow: hidden; min-width: 0;
}
.hpthumb img { width: 100%; height: 100%; object-fit: cover; }
.hpthumb-empty { width: 100%; height: 100%; background: var(--dark); }
</style>