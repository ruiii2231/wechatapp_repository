package com.example.campusforum.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.campusforum.entity.Post;

public interface PostService extends IService<Post> {

    Page<Post> findPosts(Page<Post> page, String category, String keyword, String sort);

    Post findById(Long id);

    Post create(Post post);

    boolean deleteById(Long id);

    void updateViewCount(Long id);

    void updateLikeCount(Long id, boolean increment);

    void updateCommentCount(Long id, boolean increment);

}
