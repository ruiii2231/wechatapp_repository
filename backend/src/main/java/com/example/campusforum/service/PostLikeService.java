package com.example.campusforum.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.campusforum.entity.PostLike;

public interface PostLikeService extends IService<PostLike> {

    boolean isLiked(Long postId, Long userId);

    boolean toggleLike(Long postId, Long userId);

    int countByPostId(Long postId);

}
