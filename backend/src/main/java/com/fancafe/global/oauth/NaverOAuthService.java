package com.fancafe.global.oauth;

import com.fancafe.domain.user.UserMapper;
import com.fancafe.domain.user.model.UserResponse;
import com.fancafe.global.jwt.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class NaverOAuthService extends DefaultOAuth2UserService {

    private final UserMapper userMapper;
    private final JwtUtil jwtUtil;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) {
        OAuth2User oAuth2User = super.loadUser(userRequest);

        // 네이버는 response 안에 실제 유저 정보가 있음
        Map<String, Object> response = (Map<String, Object>) oAuth2User.getAttributes().get("response");

        String socialId     = (String) response.get("id");
        String email        = (String) response.get("email");
        String nickname     = (String) response.get("nickname");
        String profileImage = (String) response.get("profile_image");

        // 기존 회원인지 확인
        UserResponse.Info user = userMapper.findBySocialId("naver", socialId);

        if (user == null) {
            // 최초 로그인 → 임시 저장 (is_completed = 0)
            // 닉네임은 나중에 추가정보 입력 페이지에서 받음
            userMapper.insertSocialUser(email, socialId + "_naver", profileImage, "naver", socialId);
            user = userMapper.findBySocialId("naver", socialId);
        }

        return new NaverOAuthUser(user, oAuth2User.getAttributes());
    }
}