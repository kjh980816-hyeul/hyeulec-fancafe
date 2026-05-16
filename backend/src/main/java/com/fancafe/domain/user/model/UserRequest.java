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

    // 네이버 로그인 후 추가정보 입력
    @Getter
    @Setter
    @NoArgsConstructor
    public static class AdditionalInfo {
        private String nickname;
        private String profileImage; // 선택사항
    }

    // 프로필 수정
    @Getter
    @Setter
    @NoArgsConstructor
    public static class UpdateProfile {
        private String nickname;
        private String profileImage;
    }

    // 네이버 로그인 후 추가정보 입력
    @Getter
    @Setter
    @NoArgsConstructor
    public static class CompleteSignUp {
        private Long userId;      // 임시 저장된 회원 ID
        private String nickname;  // 사용할 닉네임
    }
}