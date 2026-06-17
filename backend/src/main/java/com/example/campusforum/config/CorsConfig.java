package com.example.campusforum.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

//浏览器只允许协议 主机 端口都一样的服务端返回请求 否则不允许访问
/*
* 实际上 请求是可以正常发出的 后端也可以正常返回 但是这个响应浏览器不会接收
* 因此只要后端在响应的时候，在响应头中添加一些字段 就能正常响应
* */

@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        config.addAllowedOriginPattern("*"); //允许所有来源的域名访问
        config.addAllowedHeader("*"); //允许所有请求头
        config.addAllowedMethod("*"); //允许所有http方法
        config.setAllowCredentials(true); //允许携带凭证
        config.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config); //-将上述配置应用到所有接口
        return new CorsFilter(source);
    }

}
