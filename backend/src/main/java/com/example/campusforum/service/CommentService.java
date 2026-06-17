package com.example.campusforum.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.campusforum.entity.Comment;

import java.util.List;

public interface CommentService extends IService<Comment> {

    Page<Comment> findCommentsByPostId(Long postId, Page<Comment> page);

    List<Comment> findByParentId(Long parentId);

    Comment create(Comment comment);

    boolean deleteById(Long id);

    void updateLikeCount(Long id, boolean increment);

}
