package com.fancafe.domain.like;

import com.fancafe.domain.like.model.LikeResponse;
import com.fancafe.global.jwt.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/likes")
@RequiredArgsConstructor
public class LikeController {

    private final LikeService likeService;
    private final JwtUtil jwtUtil;

    // 좋아요 토글
    @PostMapping("/{postId}")
    public ResponseEntity<LikeResponse> toggle(
            @PathVariable Long postId,
            @RequestHeader("Authorization") String token) {
        Long userId = jwtUtil.getUserId(token.replace("Bearer ", ""));
        return ResponseEntity.ok(likeService.toggle(postId, userId));
    }

    // 좋아요 상태 조회
    @GetMapping("/{postId}")
    public ResponseEntity<LikeResponse> getStatus(
            @PathVariable Long postId,
            @RequestHeader("Authorization") String token) {
        Long userId = jwtUtil.getUserId(token.replace("Bearer ", ""));
        return ResponseEntity.ok(likeService.getStatus(postId, userId));
    }
}