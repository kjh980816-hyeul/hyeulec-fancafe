package com.fancafe.domain.post.model;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDateTime;

public class PostResponse {

    // 게시글 목록용 (간략 정보)
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Summary {
        private Long id;
        private String title;
        private String nickname;
        private int viewCount;
        private int likeCount;
        private int commentCount;
        private LocalDateTime createdAt;
        private String imageUrl;
    }

    // 게시글 상세
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Detail {
        private Long id;
        private Long boardId;
        private Long userId;
        private String title;
        private String content;
        private String nickname;
        private String profileImage;
        private int viewCount;
        private int likeCount;
        private int commentCount;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String imageUrl;
    }
}