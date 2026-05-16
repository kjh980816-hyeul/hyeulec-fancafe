package com.fancafe.domain.post;

import com.fancafe.domain.post.model.PostRequest;
import com.fancafe.domain.post.model.PostResponse;
import com.fancafe.global.jwt.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;
    private final JwtUtil jwtUtil;

    // 게시글 목록
    @GetMapping("/{slug}")
    public ResponseEntity<Map<String, Object>> getPostList(
            @PathVariable String slug,
            @RequestParam(defaultValue = "1") int page) {
        return ResponseEntity.ok(postService.getPostList(slug, page));
    }

    // 게시글 상세
    @GetMapping("/detail/{id}")
    public ResponseEntity<PostResponse.Detail> getPost(@PathVariable Long id) {
        return ResponseEntity.ok(postService.getPost(id));
    }

    // 게시글 작성
    @PostMapping
    public ResponseEntity<String> createPost(
            @RequestHeader("Authorization") String token,
            @RequestBody PostRequest.Create req) {
        Long userId = jwtUtil.getUserId(token.replace("Bearer ", ""));
        postService.createPost(userId, req);
        return ResponseEntity.ok("게시글 작성 완료");
    }

    // 게시글 수정
    @PutMapping("/{id}")
    public ResponseEntity<String> updatePost(
            @PathVariable Long id,
            @RequestHeader("Authorization") String token,
            @RequestBody PostRequest.Update req) {
        Long userId = jwtUtil.getUserId(token.replace("Bearer ", ""));
        postService.updatePost(id, userId, req);
        return ResponseEntity.ok("게시글 수정 완료");
    }

    // 게시글 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePost(
            @PathVariable Long id,
            @RequestHeader("Authorization") String token) {
        Long userId = jwtUtil.getUserId(token.replace("Bearer ", ""));
        postService.deletePost(id, userId);
        return ResponseEntity.ok("게시글 삭제 완료");
    }
}