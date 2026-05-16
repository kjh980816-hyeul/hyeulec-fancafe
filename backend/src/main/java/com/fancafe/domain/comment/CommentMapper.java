package com.fancafe.domain.comment;

import com.fancafe.domain.comment.model.CommentRequest;
import com.fancafe.domain.comment.model.CommentResponse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CommentMapper {

    // 게시글의 댓글 목록 (부모 댓글만)
    List<CommentResponse.Info> findByPostId(Long postId);

    // 대댓글 목록
    List<CommentResponse.Info> findRepliesByParentId(Long parentId);

    // 댓글 작성
    void insert(@Param("userId") Long userId, @Param("req") CommentRequest.Create req);

    // 댓글 조회 (권한 확인용)
    CommentResponse.Info findById(Long id);

    // 댓글 수정
    void update(@Param("id") Long id, @Param("req") CommentRequest.Update req);

    // 댓글 삭제
    void delete(Long id);

    // 게시글 댓글 수 업데이트
    void updateCommentCount(Long postId);
}