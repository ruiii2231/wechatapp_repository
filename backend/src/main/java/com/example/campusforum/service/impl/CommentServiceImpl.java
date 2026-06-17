package com.example.campusforum.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.campusforum.entity.Comment;
import com.example.campusforum.mapper.CommentMapper;
import com.example.campusforum.service.CommentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment> implements CommentService {

    @Override
    public Page<Comment> findCommentsByPostId(Long postId, Page<Comment> page) {
        LambdaQueryWrapper<Comment> query = new LambdaQueryWrapper<>();
        query.eq(Comment::getPostId, postId)
                .eq(Comment::getStatus, 1)
                .eq(Comment::getParentId, 0)
                .orderByDesc(Comment::getCreateTime);
        return this.page(page, query);
    }

    @Override
    public List<Comment> findByParentId(Long parentId) {
        LambdaQueryWrapper<Comment> query = new LambdaQueryWrapper<>();
        query.eq(Comment::getParentId, parentId)
                .eq(Comment::getStatus, 1)
                .orderByAsc(Comment::getCreateTime);
        return this.list(query);
    }

    @Override
    public Comment create(Comment comment) {
        comment.setLikeCount(0);
        comment.setStatus(1);
        if (comment.getParentId() == null) {
            comment.setParentId(0L);
        }
        this.save(comment);
        return comment;
    }

    @Override
    public boolean deleteById(Long id) {
        Comment comment = this.getById(id);
        if (comment != null) {
            comment.setStatus(0);
            return this.updateById(comment);
        }
        return false;
    }

    @Override
    public void updateLikeCount(Long id, boolean increment) {
        Comment comment = this.getById(id);
        if (comment != null) {
            if (increment) {
                comment.setLikeCount(comment.getLikeCount() + 1);
            } else {
                comment.setLikeCount(Math.max(0, comment.getLikeCount() - 1));
            }
            this.updateById(comment);
        }
    }

}
