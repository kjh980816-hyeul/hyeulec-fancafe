package com.fancafe.domain.board.model;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

public class BoardRequest {

    // 게시판 생성 (관리자용)
    @Getter
    @Setter
    @NoArgsConstructor
    public static class Create {
        private String name;
        private String slug;
        private String description;
        private boolean requiresAdmin;
        private int sortOrder;
    }
}