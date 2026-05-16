package com.fancafe.global.oauth;

import com.fancafe.domain.user.model.UserResponse;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.core.user.OAuth2User;

import java.util.Collection;
import java.util.List;
import java.util.Map;

@Getter
public class NaverOAuthUser implements OAuth2User {

    private final UserResponse.Info userInfo;
    private final Map<String, Object> attributes;

    public NaverOAuthUser(UserResponse.Info userInfo, Map<String, Object> attributes) {
        this.userInfo = userInfo;
        this.attributes = attributes;
    }

    @Override
    public Map<String, Object> getAttributes() {
        return attributes;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + userInfo.getRole()));
    }

    @Override
    public String getName() {
        return String.valueOf(userInfo.getId());
    }
}