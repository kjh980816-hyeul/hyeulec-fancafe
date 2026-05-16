package com.fancafe.domain.post.model;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

public class PostRequest {
    // 게시글 작성
    @Getter
    @Setter
    @NoArgsConstructor
    public static class Create {
        private Long boardId;
        private String title;
        private String content;
        private String imageUrl;
    }

    // 게시글 수정
    @Getter
    @Setter
    @NoArgsConstructor
    public static class Update {
        private String title;
        private String content;
    }
}