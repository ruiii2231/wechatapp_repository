package com.example.campusforum.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.campusforum.entity.CommentLike;
import org.apache.ibatis.annotations.Mapper;

@Mapper
//直接继承mybatis plus提供的BaseMapper接口参数是对应的实体类
public interface CommentLikeMapper extends BaseMapper<CommentLike> {
    //此时无需编写任何方法，就已具备了基本的增删改查功能
}
