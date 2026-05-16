package com.fancafe.global.oauth;

import com.fancafe.domain.user.model.UserResponse;
import com.fancafe.global.jwt.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private final JwtUtil jwtUtil;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException {

        NaverOAuthUser oAuthUser = (NaverOAuthUser) authentication.getPrincipal();
        UserResponse.Info userInfo = oAuthUser.getUserInfo();

        String token = jwtUtil.generateToken(
                userInfo.getId(),
                userInfo.getEmail(),
                userInfo.getRole(),
                userInfo.getNickname()
        );

        String domain = "https://www.치지직혈액.kr";

        if (!userInfo.isCompleted()) {
            getRedirectStrategy().sendRedirect(request, response,
                    domain + "/oauth/complete?token=" + token + "&userId=" + userInfo.getId());
        } else {
            getRedirectStrategy().sendRedirect(request, response,
                    domain + "/oauth/callback?token=" + token);
        }
    }
}