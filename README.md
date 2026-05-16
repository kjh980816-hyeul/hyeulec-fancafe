# 혈액 중대 팬카페

치지직/유튜브 스트리머 **혈액**의 팬 커뮤니티 사이트. "탈영병을 잡아라" 군대 감성 컨셉.

- 치지직: https://chzzk.naver.com/5e3c8cabda51d938ca9d1ceda9680203
- 유튜브: https://www.youtube.com/@혈액-g8x

---

## 기능

- 회원 (네이버 OAuth2 로그인 + JWT)
- 자유게시판 / 공지 / 팬레터 / 팬아트 / 클립스
- 댓글, 좋아요, 파일 업로드
- 대회 오버레이 (WebSocket, OCR 클라이언트 연동 — 배그 킬피드 실시간 송출)
- 관리자 페이지

---

## 빠른 시작 (로컬 개발)

### 사전 요구
- Java 17
- Node.js 20 이상
- MySQL 8 (DB명 `fancafe`)

### 1. 백엔드

```bash
cd backend
cp src/main/resources/application.yaml.example src/main/resources/application.yaml
# application.yaml의 placeholder (DB 계정, 네이버 client id/secret, JWT secret) 채우기
./gradlew bootRun
# http://localhost:8080
```

> 업로드 디렉토리 기본값은 `/var/www/uploads`. 로컬 개발 시 yaml의 `file.upload-dir` / `spring.servlet.multipart.location`을 본인 경로로 바꾸세요.

### 2. 프런트엔드

```bash
cd frontend
npm install
npm run dev
# http://localhost:5173 → /api 호출은 백엔드(:8080)로 프록시 필요
```

---

## 구조

```
hyeulec-fancafe/
├── backend/                 Spring Boot 3.2 + Java 17
│   └── src/main/
│       ├── java/com/fancafe/
│       │   └── domain/{user,board,post,comment,like,file,tournament,vshingyo}/
│       └── resources/
│           ├── application.yaml.example
│           ├── db/
│           └── mapper/      MyBatis XML
└── frontend/                Vue 3 + Vite 7
    └── src/
        ├── api/             axios 함수
        ├── views/           화면 (auth, board, home)
        ├── components/
        ├── router/
        └── stores/          Pinia
```

---

## 스택

**Backend**: Spring Boot 3.2.3 / Java 17 / Spring Security + OAuth2 Client / JJWT 0.12 / MyBatis 3.0 / MySQL / WebSocket (대회 오버레이용)

**Frontend**: Vue 3.5 (Composition API) / Vite 7 / Pinia / Vue Router / Axios

**Auth**: 네이버 OAuth 2.0 + JWT (localStorage)

---

## 대회 오버레이

`tournament` 도메인 + WebSocket으로 OBS Browser Source에 실시간 송출. 배그 킬피드는 별도 OCR 클라이언트(파이썬, 별도 저장소)가 화면 캡처 → OCR → 백엔드로 전송.
