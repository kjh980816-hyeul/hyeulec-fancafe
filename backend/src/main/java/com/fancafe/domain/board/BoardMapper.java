package com.fancafe.domain.board;

import com.fancafe.domain.board.model.BoardResponse;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BoardMapper {

    // 전체 게시판 목록 조회
    List<BoardResponse.Info> findAll();

    // slug로 게시판 조회
    BoardResponse.Info findBySlug(String slug);

    // ID로 게시판 조회
    BoardResponse.Info findById(Long id);
}