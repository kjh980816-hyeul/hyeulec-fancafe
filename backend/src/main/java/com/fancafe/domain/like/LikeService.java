package com.fancafe.domain.like;

import com.fancafe.domain.like.model.LikeResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LikeService {

    private final LikeMapper likeMapper;

    public LikeResponse toggle(Long postId, Long userId) {
        boolean alreadyLiked = likeMapper.exists(postId, userId);

        if (alreadyLiked) {
            likeMapper.delete(postId, userId);
        } else {
            likeMapper.insert(postId, userId);
        }

        // posts 테이블 like_count 업데이트
        likeMapper.updateLikeCount(postId);

        int likeCount = likeMapper.countByPostId(postId);
        return new LikeResponse(!alreadyLiked, likeCount);
    }

    public LikeResponse getStatus(Long postId, Long userId) {
        boolean liked = likeMapper.exists(postId, userId);
        int likeCount = likeMapper.countByPostId(postId);
        return new LikeResponse(liked, likeCount);
    }
}