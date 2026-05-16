package com.fancafe.domain.board.model;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

public class BoardResponse {

    // 게시판 정보
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Info {
        private Long id;
        private String name;
        private String slug;
        private String description;
        private boolean requiresAdmin;
        private int sortOrder;
    }
}