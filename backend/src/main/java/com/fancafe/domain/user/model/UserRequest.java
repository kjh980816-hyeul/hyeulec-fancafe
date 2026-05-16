package com.fancafe.domain.user.model;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

public class UserRequest {

    // 일반 회원가입
    @Getter
    @Setter
    @NoArgsConstructor
    public static class SignUp {
        private String email;
        private String password;
        private String nickname;
    }

    // 일반 로그인
    @Getter
    @Setter
    @NoArgsConstructor
    public static class Login {
        private String email;
        private String password;
    }

    // 프로필 수정
    @Getter
    @Setter
    @NoArgsConstructor
    public static class UpdateProfile {
        private String nickname;
        private String profileImage;
    }
}