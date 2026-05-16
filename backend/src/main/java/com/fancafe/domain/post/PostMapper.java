package com.fancafe.domain.post;

import com.fancafe.domain.post.model.PostRequest;
import com.fancafe.domain.post.model.PostResponse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PostMapper {

    // 게시글 목록 조회 (boardId로)
    List<PostResponse.Summary> findAllByBoardId(
            @Param("boardId") Long boardId,
            @Param("offset") int offset,
            @Param("limit") int limit
    );

    // 게시글 총 개수
    int countByBoardId(Long boardId);

    // 게시글 상세 조회
    PostResponse.Detail findById(Long id);

    // 게시글 작성
    void insert(@Param("userId") Long userId, @Param("req") PostRequest.Create req);

    // 게시글 수정
    void update(@Param("id") Long id, @Param("req") PostRequest.Update req);

    // 게시글 삭제
    void delete(Long id);

    // 조회수 증가
    void incrementViewCount(Long id);

    // 좋아요 수 업데이트
    void updateLikeCount(Long id);
}