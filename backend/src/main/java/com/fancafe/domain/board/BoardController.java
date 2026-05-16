package com.fancafe.domain.board;

import com.fancafe.domain.board.model.BoardResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/boards")
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;

    // 전체 게시판 목록
    @GetMapping
    public ResponseEntity<List<BoardResponse.Info>> getAllBoards() {
        return ResponseEntity.ok(boardService.getAllBoards());
    }

    // 특정 게시판 조회
    @GetMapping("/{slug}")
    public ResponseEntity<BoardResponse.Info> getBoard(@PathVariable String slug) {
        return ResponseEntity.ok(boardService.getBoardBySlug(slug));
    }
}