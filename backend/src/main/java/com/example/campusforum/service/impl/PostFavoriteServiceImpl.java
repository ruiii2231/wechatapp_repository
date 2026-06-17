package com.example.campusforum.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.campusforum.entity.PostFavorite;
import com.example.campusforum.mapper.PostFavoriteMapper;
import com.example.campusforum.service.PostFavoriteService;
import org.springframework.stereotype.Service;

@Service
public class PostFavoriteServiceImpl extends ServiceImpl<PostFavoriteMapper, PostFavorite> implements PostFavoriteService {

    @Override
    public boolean isFavorited(Long postId, Long userId) {
        return this.count(new LambdaQueryWrapper<PostFavorite>()
                .eq(PostFavorite::getPostId, postId)
                .eq(PostFavorite::getUserId, userId)) > 0;
    }

    @Override
    public boolean toggleFavorite(Long postId, Long userId) {
        LambdaQueryWrapper<PostFavorite> query = new LambdaQueryWrapper<>();
        query.eq(PostFavorite::getPostId, postId).eq(PostFavorite::getUserId, userId);
        PostFavorite favorite = this.getOne(query);

        if (favorite != null) {
            this.removeById(favorite.getId());
            return false;
        }

        PostFavorite newFavorite = new PostFavorite();
        newFavorite.setPostId(postId);
        newFavorite.setUserId(userId);
        this.save(newFavorite);
        return true;
    }

    @Override
    public Page<PostFavorite> findByUserId(Long userId, Page<PostFavorite> page) {
        LambdaQueryWrapper<PostFavorite> query = new LambdaQueryWrapper<>();
        query.eq(PostFavorite::getUserId, userId)
                .orderByDesc(PostFavorite::getCreateTime);
        return this.page(page, query);
    }

}
