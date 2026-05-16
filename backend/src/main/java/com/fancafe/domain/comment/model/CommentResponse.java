package com.fancafe.domain.comment.model;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

public class CommentResponse {

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Info {
        private Long id;
        private Long postId;
        private Long userId;
        private Long parentId;
        private String nickname;
        private String profileImage;
        private String content;
        private LocalDateTime createdAt;
        private List<Info> replies; // 대댓글 목록
    }
}