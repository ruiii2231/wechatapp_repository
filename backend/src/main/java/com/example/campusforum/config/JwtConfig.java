package com.example.campusforum.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

//该类用于配置数据容器 会从配置文件中读取
@Data
@Configuration
@ConfigurationProperties(prefix = "jwt")
public class JwtConfig {

    //这是一种设计方式 虽然会从配置文件读取 但是这里也先赋一个值
    //配置文件中参数的优先级大于此处值的优先级
    private String secret = "campus_forum_jwt_secret_key_2024";

    private long expire = 86400000;

}
