package com.example.campusforum.config;

import com.example.campusforum.dto.response.Result;
import com.example.campusforum.util.JwtUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class JwtInterceptor implements HandlerInterceptor {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final JwtUtil jwtUtil;

    //在拦截器中注入工具类 调用方法进行使用
    public JwtInterceptor(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String uri = request.getRequestURI();
        String method = request.getMethod();

        if (isPublicRequest(uri, method)) {
            return true;
        }

        String token = request.getHeader("Authorization");

        if (token == null || !token.startsWith("Bearer ")) {
            response.setContentType("application/json;charset=UTF-8");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write(objectMapper.writeValueAsString(Result.fail(401, "未登录或token无效")));
            return false;
        }

        token = token.replace("Bearer ", "");

        try {
            String userId = jwtUtil.verifyToken(token);
            request.setAttribute("userId", userId);
            return true;
        } catch (Exception e) {
            response.setContentType("application/json;charset=UTF-8");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write(objectMapper.writeValueAsString(Result.fail(401, "token已过期或无效")));
            return false;
        }
    }

    private boolean isPublicRequest(String uri, String method) {
        if ("GET".equals(method)) {
            if (uri.startsWith("/api/posts")) {
                return true;
            }
            if (uri.startsWith("/api/comments")) {
                return true;
            }
        }
        if (uri.startsWith("/api/user/login")) {
            return true;
        }
        if (uri.startsWith("/api/user/register")) {
            return true;
        }
        if (uri.startsWith("/doc.html")) {
            return true;
        }
        if (uri.startsWith("/webjars/")) {
            return true;
        }
        if (uri.startsWith("/swagger-resources/")) {
            return true;
        }
        if (uri.startsWith("/v3/api-docs/")) {
            return true;
        }
        return false;
    }
}
