import api from './index'

// 댓글 목록 조회
export const getComments = (postId) => api.get(`/api/comments/${postId}`)

// 댓글 작성
export const createComment = (data) => api.post('/api/comments', data)

// 댓글 수정
export const updateComment = (id, data) => api.put(`/api/comments/${id}`, data)

// 댓글 삭제
export const deleteComment = (id) => api.delete(`/api/comments/${id}`)