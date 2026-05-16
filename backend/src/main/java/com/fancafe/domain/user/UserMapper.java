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

    // 이메일 중복 체크
    boolean existsByEmail(String email);

    // 닉네임 중복 체크
    boolean existsByNickname(String nickname);

    // 비밀번호 조회 (로그인 시 비교용)
    String findPasswordByEmail(String email);

    // 일반 회원가입
    void insertUser(UserRequest.SignUp request);

    // 프로필 수정
    void updateProfile(@Param("id") Long id,
                       @Param("nickname") String nickname,
                       @Param("profileImage") String profileImage);
}