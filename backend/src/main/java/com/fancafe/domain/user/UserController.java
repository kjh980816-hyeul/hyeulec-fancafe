package com.fancafe.domain.user;

import com.fancafe.domain.user.model.UserRequest;
import com.fancafe.domain.user.model.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // 일반 회원가입
    @PostMapping("/signup")
    public ResponseEntity<String> signUp(@RequestBody UserRequest.SignUp request) {
        userService.signUp(request);
        return ResponseEntity.ok("회원가입 성공");
    }

    // 일반 로그인
    @PostMapping("/login")
    public ResponseEntity<UserResponse.Token> login(@RequestBody UserRequest.Login request) {
        return ResponseEntity.ok(userService.login(request));
    }

    // 회원 정보 조회
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse.Info> getUser(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    // 프로필 수정
    @PutMapping("/{id}")
    public ResponseEntity<String> updateProfile(@PathVariable Long id,
                                                @RequestBody UserRequest.UpdateProfile request) {
        userService.updateProfile(id, request);
        return ResponseEntity.ok("프로필 수정 성공");
    }
    // 네이버 로그인 후 추가정보 입력 완료
    @PostMapping("/complete-signup")
    public ResponseEntity<String> completeSignUp(@RequestBody UserRequest.CompleteSignUp request) {
        userService.completeSignUp(request);
        return ResponseEntity.ok("회원가입 완료");
    }
}