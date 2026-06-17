package com.example.campusforum.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.campusforum.entity.CommentLike;

public interface CommentLikeService extends IService<CommentLike> {

    boolean isLiked(Long commentId, Long userId);

    boolean toggleLike(Long commentId, Long userId);

    int countByCommentId(Long commentId);

}
