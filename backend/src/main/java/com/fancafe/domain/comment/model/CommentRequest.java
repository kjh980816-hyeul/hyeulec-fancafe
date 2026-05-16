package com.fancafe.domain.comment.model;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

public class CommentRequest {

    // 댓글 작성
    @Getter
    @Setter
    @NoArgsConstructor
    public static class Create {
        private Long postId;
        private Long parentId; // null이면 댓글, 값 있으면 대댓글
        private String content;
    }

    // 댓글 수정
    @Getter
    @Setter
    @NoArgsConstructor
    public static class Update {
        private String content;
    }
}