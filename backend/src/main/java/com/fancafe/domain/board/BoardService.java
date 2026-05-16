package com.fancafe.domain.board;

import com.fancafe.domain.board.model.BoardResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardService {

    private final BoardMapper boardMapper;

    // 전체 게시판 목록 조회
    public List<BoardResponse.Info> getAllBoards() {
        return boardMapper.findAll();
    }

    // slug로 게시판 조회
    public BoardResponse.Info getBoardBySlug(String slug) {
        BoardResponse.Info board = boardMapper.findBySlug(slug);
        if (board == null) {
            throw new IllegalArgumentException("존재하지 않는 게시판입니다.");
        }
        return board;
    }
}