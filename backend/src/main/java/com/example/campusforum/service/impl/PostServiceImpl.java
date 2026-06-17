package com.example.campusforum.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.campusforum.entity.Post;
import com.example.campusforum.mapper.PostMapper;
import com.example.campusforum.service.PostService;
import org.springframework.stereotype.Service;

@Service
public class PostServiceImpl extends ServiceImpl<PostMapper, Post> implements PostService {

    @Override
    public Page<Post> findPosts(Page<Post> page, String category, String keyword, String sort) {
        LambdaQueryWrapper<Post> query = new LambdaQueryWrapper<>();
        query.eq(Post::getStatus, 1);

        if (category != null && !category.isEmpty()) {
            query.eq(Post::getCategory, category);
        }

        if (keyword != null && !keyword.isEmpty()) {
            query.and(q -> q.like(Post::getTitle, keyword).or().like(Post::getContent, keyword));
        }

        if ("hot".equals(sort)) {
            query.orderByDesc(Post::getLikeCount);
        } else if ("new".equals(sort)) {
            query.orderByDesc(Post::getCreateTime);
        } else {
            query.orderByDesc(Post::getCreateTime);
        }

        return this.page(page, query);
    }

    @Override
    public Post findById(Long id) {
        LambdaQueryWrapper<Post> query = new LambdaQueryWrapper<>();
        query.eq(Post::getId, id).eq(Post::getStatus, 1);
        return this.getOne(query);
    }

    @Override
    public Post create(Post post) {
        post.setViewCount(0);
        post.setLikeCount(0);
        post.setCommentCount(0);
        post.setIsTop(0);
        post.setIsEssence(0);
        post.setStatus(1);
        this.save(post);
        return post;
    }

    @Override
    public boolean deleteById(Long id) {
        Post post = this.getById(id);
        if (post != null) {
            post.setStatus(0);
            return this.updateById(post);
        }
        return false;
    }

    @Override
    public void updateViewCount(Long id) {
        Post post = this.getById(id);
        if (post != null) {
            post.setViewCount(post.getViewCount() + 1);
            this.updateById(post);
        }
    }

    @Override
    public void updateLikeCount(Long id, boolean increment) {
        Post post = this.getById(id);
        if (post != null) {
            if (increment) {
                post.setLikeCount(post.getLikeCount() + 1);
            } else {
                post.setLikeCount(Math.max(0, post.getLikeCount() - 1));
            }
            this.updateById(post);
        }
    }

    @Override
    public void updateCommentCount(Long id, boolean increment) {
        Post post = this.getById(id);
        if (post != null) {
            if (increment) {
                post.setCommentCount(post.getCommentCount() + 1);
            } else {
                post.setCommentCount(Math.max(0, post.getCommentCount() - 1));
            }
            this.updateById(post);
        }
    }

}
