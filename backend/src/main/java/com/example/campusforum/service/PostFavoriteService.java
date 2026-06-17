package com.example.campusforum.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.campusforum.entity.PostFavorite;

public interface PostFavoriteService extends IService<PostFavorite> {

    boolean isFavorited(Long postId, Long userId);

    boolean toggleFavorite(Long postId, Long userId);

    Page<PostFavorite> findByUserId(Long userId, Page<PostFavorite> page);

}
