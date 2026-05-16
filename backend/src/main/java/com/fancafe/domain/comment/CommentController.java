package com.fancafe.domain.comment;

import com.fancafe.domain.comment.model.CommentRequest;
import com.fancafe.domain.comment.model.CommentResponse;
import com.fancafe.global.jwt.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;
    private final JwtUtil jwtUtil;

    // 댓글 목록 조회
    @GetMapping("/{postId}")
    public ResponseEntity<List<CommentResponse.Info>> getComments(@PathVariable Long postId) {
        return ResponseEntity.ok(commentService.getComments(postId));
    }

    // 댓글 작성
    @PostMapping
    public ResponseEntity<String> createComment(
            @RequestHeader("Authorization") String token,
            @RequestBody CommentRequest.Create req) {
        Long userId = jwtUtil.getUserId(token.replace("Bearer ", ""));
        commentService.createComment(userId, req);
        return ResponseEntity.ok("댓글 작성 완료");
    }

    // 댓글 수정
    @PutMapping("/{id}")
    public ResponseEntity<String> updateComment(
            @PathVariable Long id,
            @RequestHeader("Authorization") String token,
            @RequestBody CommentRequest.Update req) {
        Long userId = jwtUtil.getUserId(token.replace("Bearer ", ""));
        commentService.updateComment(id, userId, req);
        return ResponseEntity.ok("댓글 수정 완료");
    }

    // 댓글 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteComment(
            @PathVariable Long id,
            @RequestHeader("Authorization") String token) {
        Long userId = jwtUtil.getUserId(token.replace("Bearer ", ""));
        commentService.deleteComment(id, userId);
        return ResponseEntity.ok("댓글 삭제 완료");
    }
}