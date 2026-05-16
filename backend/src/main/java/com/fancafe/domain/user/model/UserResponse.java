package com.fancafe.domain.user.model;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDateTime;

public class UserResponse {

    // 회원 정보
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Info {
        private Long id;
        private String email;
        private String nickname;
        private String profileImage;
        private String role;
        private boolean isCompleted; // 추가정보 입력 완료 여부
        private LocalDateTime createdAt;
    }

    // 로그인 성공 시 토큰 + 회원 정보
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Token {
        private String accessToken;
        private Info user;
    }
}