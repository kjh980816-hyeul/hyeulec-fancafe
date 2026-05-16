package com.fancafe.domain.user;

import com.fancafe.domain.user.model.UserRequest;
import com.fancafe.domain.user.model.UserResponse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {

    // 이메일로 회원 조회
    UserResponse.Info findByEmail(String email);

    // ID로 회원 조회
    UserResponse.Info findById(Long id);

    // 소셜 로그인 회원 조회
    UserResponse.Info findBySocialId(@Param("socialProvider") String socialProvider,
                                     @Param("socialId") String socialId);

    // 이메일 중복 체크
    boolean existsByEmail(String email);

    // 닉네임 중복 체크
    boolean existsByNickname(String nickname);

    // 비밀번호 조회 (로그인 시 비교용)
    String findPasswordByEmail(String email);

    // 일반 회원가입
    void insertUser(UserRequest.SignUp request);

    // 소셜 회원 저장
    void insertSocialUser(@Param("email") String email,
                          @Param("nickname") String nickname,
                          @Param("profileImage") String profileImage,
                          @Param("socialProvider") String socialProvider,
                          @Param("socialId") String socialId);

    // 프로필 수정
    void updateProfile(@Param("id") Long id,
                       @Param("nickname") String nickname,
                       @Param("profileImage") String profileImage);

    // 추가정보 입력 완료 (닉네임 저장 + is_completed = 1)
    void completeSignUp(@Param("id") Long id,
                        @Param("nickname") String nickname);

    // 회원가입 완료 여부 확인
    boolean isCompleted(Long id);
}