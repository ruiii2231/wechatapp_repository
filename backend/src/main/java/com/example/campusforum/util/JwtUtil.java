package com.example.campusforum.util;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.example.campusforum.config.JwtConfig;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {

    private final JwtConfig jwtConfig;

    public JwtUtil(JwtConfig jwtConfig) {
        this.jwtConfig = jwtConfig;
    }

    public String generateToken(String userId) {
        return JWT.create()
                .withAudience(userId)
                .withExpiresAt(new Date(System.currentTimeMillis() + jwtConfig.getExpire()))
                .sign(Algorithm.HMAC256(jwtConfig.getSecret()));
    }

    public String verifyToken(String token) {
        try {
            JWTVerifier verifier = JWT.require(Algorithm.HMAC256(jwtConfig.getSecret())).build();
            return verifier.verify(token).getAudience().get(0);
        } catch (JWTVerificationException e) {
            throw new JWTVerificationException("Token无效或已过期");
        }
    }

    public boolean isValidToken(String token) {
        try {
            JWTVerifier verifier = JWT.require(Algorithm.HMAC256(jwtConfig.getSecret())).build();
            verifier.verify(token);
            return true;
        } catch (JWTVerificationException e) {
            return false;
        }
    }

}
