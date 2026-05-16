package com.fancafe.domain.like;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface LikeMapper {

    boolean exists(@Param("postId") Long postId, @Param("userId") Long userId);

    void insert(@Param("postId") Long postId, @Param("userId") Long userId);

    void delete(@Param("postId") Long postId, @Param("userId") Long userId);

    int countByPostId(@Param("postId") Long postId);

    void updateLikeCount(@Param("postId") Long postId);
}