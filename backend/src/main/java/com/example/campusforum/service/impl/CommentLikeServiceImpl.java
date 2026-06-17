package com.example.campusforum.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.campusforum.entity.CommentLike;
import com.example.campusforum.mapper.CommentLikeMapper;
import com.example.campusforum.service.CommentLikeService;
import org.springframework.stereotype.Service;

@Service
/*
* ServiceImpl是Mybatis plus提供的通用类 泛型中第一个参数代表对应的mapper 第二个参数代表对应的实体类
* 此时虽然没有写autowired 但是spring已经自动帮我们将commentLikeMapper注入进来了
*
* 现在已经有了很多基本的方法 如count 根据条件查总数
*
* 对于带条件的查询 mp提供了条件构造器Wrapper
* */

public class CommentLikeServiceImpl extends ServiceImpl<CommentLikeMapper, CommentLike> implements CommentLikeService {

    @Override
    public boolean isLiked(Long commentId, Long userId) {
        return this.count(new LambdaQueryWrapper<CommentLike>()
                .eq(CommentLike::getCommentId, commentId)
                .eq(CommentLike::getUserId, userId)) > 0;
    }

    @Override
    public boolean toggleLike(Long commentId, Long userId) {
        LambdaQueryWrapper<CommentLike> query = new LambdaQueryWrapper<>();
        query.eq(CommentLike::getCommentId, commentId).eq(CommentLike::getUserId, userId);
        CommentLike like = this.getOne(query);

        if (like != null) {
            this.removeById(like.getId());
            return false;
        }

        CommentLike newLike = new CommentLike();
        newLike.setCommentId(commentId);
        newLike.setUserId(userId);
        this.save(newLike);
        return true;
    }

    @Override
    public int countByCommentId(Long commentId) {
        return (int) this.count(new LambdaQueryWrapper<CommentLike>().eq(CommentLike::getCommentId, commentId));
    }

}
