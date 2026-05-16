import api from './index'

// 좋아요 토글
export const toggleLike = (postId) => api.post(`/api/likes/${postId}`)

// 좋아요 상태 조회
export const getLikeStatus = (postId) => api.get(`/api/likes/${postId}`)