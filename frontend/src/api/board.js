import api from './index'

// 게시판 목록 조회
export const getBoards = () => api.get('/boards')

// 특정 게시판 조회
export const getBoard = (slug) => api.get(`/boards/${slug}`)

// 게시글 목록 조회
export const getPostList = (slug, page = 1) =>
  api.get(`/posts/${slug}`, { params: { page } })

// 게시글 상세 조회
export const getPost = (id) => api.get(`/posts/detail/${id}`)

// 게시글 작성
export const createPost = (data) => api.post('/posts', data)

// 게시글 수정
export const updatePost = (id, data) => api.put(`/posts/${id}`, data)

// 게시글 삭제
export const deletePost = (id) => api.delete(`/posts/${id}`)