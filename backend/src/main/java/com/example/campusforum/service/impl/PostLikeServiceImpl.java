package com.example.campusforum.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.campusforum.entity.PostLike;
import com.example.campusforum.mapper.PostLikeMapper;
import com.example.campusforum.service.PostLikeService;
import org.springframework.stereotype.Service;

@Service
public class PostLikeServiceImpl extends ServiceImpl<PostLikeMapper, PostLike> implements PostLikeService {

    @Override
    public boolean isLiked(Long postId, Long userId) {
        return this.count(new LambdaQueryWrapper<PostLike>()
                .eq(PostLike::getPostId, postId)
                .eq(PostLike::getUserId, userId)) > 0;
    }

    @Override
    public boolean toggleLike(Long postId, Long userId) {
        LambdaQueryWrapper<PostLike> query = new LambdaQueryWrapper<>();
        query.eq(PostLike::getPostId, postId).eq(PostLike::getUserId, userId);
        PostLike like = this.getOne(query);

        if (like != null) {
            this.removeById(like.getId());
            return false;
        }

        PostLike newLike = new PostLike();
        newLike.setPostId(postId);
        newLike.setUserId(userId);
        this.save(newLike);
        return true;
    }

    @Override
    public int countByPostId(Long postId) {
        return (int) this.count(new LambdaQueryWrapper<PostLike>().eq(PostLike::getPostId, postId));
    }

}
