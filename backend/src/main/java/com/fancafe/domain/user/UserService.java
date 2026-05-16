package com.fancafe.domain.user;

import com.fancafe.domain.user.model.UserRequest;
import com.fancafe.domain.user.model.UserResponse;
import com.fancafe.global.jwt.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserMapper userMapper;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // 일반 회원가입
    public void signUp(UserRequest.SignUp request) {
        if (userMapper.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("이미 사용 중인 이메일입니다.");
        }
        if (userMapper.existsByNickname(request.getNickname())) {
            throw new IllegalArgumentException("이미 사용 중인 닉네임입니다.");
        }
        request.setPassword(passwordEncoder.encode(request.getPassword()));
        userMapper.insertUser(request);
    }

    // ID로 회원 조회
    public UserResponse.Info getUserById(Long id) {
        UserResponse.Info user = userMapper.findById(id);
        if (user == null) {
            throw new IllegalArgumentException("존재하지 않는 회원입니다.");
        }
        return user;
    }

    // 이메일로 회원 조회
    public UserResponse.Info getUserByEmail(String email) {
        return userMapper.findByEmail(email);
    }

    // 프로필 수정
    public void updateProfile(Long id, UserRequest.UpdateProfile request) {
        if (userMapper.existsByNickname(request.getNickname())) {
            throw new IllegalArgumentException("이미 사용 중인 닉네임입니다.");
        }
        userMapper.updateProfile(id, request.getNickname(), request.getProfileImage());
    }

    // 일반 로그인
    public UserResponse.Token login(UserRequest.Login request) {
        String encodedPassword = userMapper.findPasswordByEmail(request.getEmail());
        if (encodedPassword == null || !passwordEncoder.matches(request.getPassword(), encodedPassword)) {
            throw new IllegalArgumentException("이메일 또는 비밀번호가 올바르지 않습니다.");
        }
        UserResponse.Info user = userMapper.findByEmail(request.getEmail());
        String token = jwtUtil.generateToken(user.getId(), user.getEmail(), user.getRole(), user.getNickname());
        return UserResponse.Token.builder().accessToken(token).user(user).build();
    }

    // 네이버 로그인 후 추가정보 입력 완료
    public void completeSignUp(UserRequest.CompleteSignUp request) {
        if (userMapper.existsByNickname(request.getNickname())) {
            throw new IllegalArgumentException("이미 사용 중인 닉네임입니다.");
        }
        userMapper.completeSignUp(request.getUserId(), request.getNickname());
    }
}