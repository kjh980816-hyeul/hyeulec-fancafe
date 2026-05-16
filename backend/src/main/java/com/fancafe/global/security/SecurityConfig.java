package com.fancafe.global.security;

import com.fancafe.global.jwt.JwtFilter;
import com.fancafe.global.jwt.JwtUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtUtil jwtUtil;

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))

                // ✅ JWT 기반이므로 세션 사용 안 함
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                // ✅ 인증 실패 시 OAuth로 리다이렉트하지 않고 401 반환
                .exceptionHandling(exception ->
                        exception.authenticationEntryPoint(
                                (request, response, authException) ->
                                        response.sendError(HttpServletResponse.SC_UNAUTHORIZED)
                        )
                )

                .authorizeHttpRequests(auth -> auth
                        // 누구나 접근 가능
                        .requestMatchers(
                                "/api/users/signup",
                                "/api/users/login",
                                "/api/posts/**",
                                "/api/boards/**",
                                "/api/comments/**",
                                "/api/files/**",
                                "/api/vshingyo/**",
                                "/api/tournament/**",
                                "/ws/**",
                                "/uploads/**"
                        ).permitAll()

                        // 관리자만 접근
                        .requestMatchers("/api/boards/fanletter/**").hasRole("ADMIN")

                        // 로그인 필요
                        .requestMatchers("/api/likes/**").authenticated()

                        // 그 외는 로그인 필요
                        .anyRequest().authenticated()
                )

                // ✅ JWT 필터 등록
                .addFilterBefore(new JwtFilter(jwtUtil),
                        UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    // ✅ CORS 설정
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();

        config.setAllowedOrigins(List.of(
                "http://localhost:5173",
                // Unicode 도메인 (브라우저가 Unicode로 보낼 경우)
                "https://치지직혈액.kr",
                "https://www.치지직혈액.kr",
                "http://치지직혈액.kr",
                "http://www.치지직혈액.kr",
                // Punycode 도메인 (실제 브라우저는 대부분 이 형태로 Origin 헤더 전송)
                "https://xn--bf5bz3fda218bhrl.kr",
                "https://www.xn--bf5bz3fda218bhrl.kr",
                "http://xn--bf5bz3fda218bhrl.kr",
                "http://www.xn--bf5bz3fda218bhrl.kr"
        ));

        config.setAllowedMethods(List.of(
                "GET", "POST", "PUT", "DELETE", "OPTIONS"
        ));

        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration("/**", config);
        return source;
    }
}