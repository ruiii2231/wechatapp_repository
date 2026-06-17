package com.example.campusforum.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.campusforum.entity.User;

public interface UserService extends IService<User> {

    User findByOpenid(String openid);

    User findByUsername(String username);

    User createOrUpdate(User user);

}
