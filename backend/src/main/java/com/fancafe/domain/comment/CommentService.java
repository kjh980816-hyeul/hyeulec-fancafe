package com.fancafe.domain.comment;

import com.fancafe.domain.comment.model.CommentRequest;
import com.fancafe.domain.comment.model.CommentResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentMapper commentMapper;

    // 댓글 목록 조회 (대댓글 포함)
    public List<CommentResponse.Info> getComments(Long postId) {
        List<CommentResponse.Info> comments = commentMapper.findByPostId(postId);
        for (CommentResponse.Info comment : comments) {
            List<CommentResponse.Info> replies = commentMapper.findRepliesByParentId(comment.getId());
            comment.setReplies(replies);
        }
        return comments;
    }

    // 댓글 작성
    public void createComment(Long userId, CommentRequest.Create req) {
        commentMapper.insert(userId, req);
        commentMapper.updateCommentCount(req.getPostId());
    }

    // 댓글 수정
    public void updateComment(Long id, Long userId, CommentRequest.Update req) {
        CommentResponse.Info comment = commentMapper.findById(id);
        if (comment == null) throw new IllegalArgumentException("존재하지 않는 댓글입니다.");
        if (!comment.getUserId().equals(userId)) throw new IllegalArgumentException("수정 권한이 없습니다.");
        commentMapper.update(id, req);
    }

    // 댓글 삭제
    public void deleteComment(Long id, Long userId) {
        CommentResponse.Info comment = commentMapper.findById(id);
        if (comment == null) throw new IllegalArgumentException("존재하지 않는 댓글입니다.");
        if (!comment.getUserId().equals(userId)) throw new IllegalArgumentException("삭제 권한이 없습니다.");
        commentMapper.delete(id);
        commentMapper.updateCommentCount(comment.getPostId());
    }
}