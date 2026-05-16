package com.fancafe.domain.post;

import com.fancafe.domain.board.BoardMapper;
import com.fancafe.domain.board.model.BoardResponse;
import com.fancafe.domain.post.model.PostRequest;
import com.fancafe.domain.post.model.PostResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostMapper postMapper;
    private final BoardMapper boardMapper;

    // 게시글 목록 (페이징)
    public Map<String, Object> getPostList(String slug, int page) {
        BoardResponse.Info board = boardMapper.findBySlug(slug);
        if (board == null) throw new IllegalArgumentException("존재하지 않는 게시판입니다.");

        int limit = 10;
        int offset = (page - 1) * limit;

        List<PostResponse.Summary> posts = postMapper.findAllByBoardId(board.getId(), offset, limit);
        int total = postMapper.countByBoardId(board.getId());

        Map<String, Object> result = new HashMap<>();
        result.put("board", board);
        result.put("posts", posts);
        result.put("total", total);
        result.put("page", page);
        result.put("totalPages", (int) Math.ceil((double) total / limit));
        return result;
    }

    // 게시글 상세
    public PostResponse.Detail getPost(Long id) {
        PostResponse.Detail post = postMapper.findById(id);
        if (post == null) throw new IllegalArgumentException("존재하지 않는 게시글입니다.");
        postMapper.incrementViewCount(id);
        return post;
    }

    // 게시글 작성
    public void createPost(Long userId, PostRequest.Create req) {
        postMapper.insert(userId, req);
    }

    // 게시글 수정
    public void updatePost(Long id, Long userId, PostRequest.Update req) {
        PostResponse.Detail post = postMapper.findById(id);
        if (post == null) throw new IllegalArgumentException("존재하지 않는 게시글입니다.");
        if (!post.getUserId().equals(userId)) throw new IllegalArgumentException("수정 권한이 없습니다.");
        postMapper.update(id, req);
    }

    // 게시글 삭제
    public void deletePost(Long id, Long userId) {
        PostResponse.Detail post = postMapper.findById(id);
        if (post == null) throw new IllegalArgumentException("존재하지 않는 게시글입니다.");
        if (!post.getUserId().equals(userId)) throw new IllegalArgumentException("삭제 권한이 없습니다.");
        postMapper.delete(id);
    }
}