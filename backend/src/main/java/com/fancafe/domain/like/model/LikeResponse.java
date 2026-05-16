package com.fancafe.domain.like.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LikeResponse {
    private boolean liked;      // 현재 좋아요 여부
    private int likeCount;      // 총 좋아요 수
}