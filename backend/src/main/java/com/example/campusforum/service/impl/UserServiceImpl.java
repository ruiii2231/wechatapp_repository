package com.example.campusforum.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.campusforum.entity.User;
import com.example.campusforum.mapper.UserMapper;
import com.example.campusforum.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public User findByOpenid(String openid) {
        return this.getOne(new LambdaQueryWrapper<User>().eq(User::getOpenid, openid));
    }

    @Override
    public User findByUsername(String username) {
        return this.getOne(new LambdaQueryWrapper<User>().eq(User::getUsername, username));
    }

    @Override
    public User createOrUpdate(User user) {
        if (user.getId() != null) {
            this.updateById(user);
            return user;
        }
        this.save(user);
        return user;
    }

}
