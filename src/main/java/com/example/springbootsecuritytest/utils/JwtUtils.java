package com.example.springbootsecuritytest.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.Map;

public class JwtUtils {

    private static String signKey = "SVRIRUlNQQ==";
    private static Long expire = 43200000L;

    /**
     * 生成JWT令牌
     *
     * @return
     */
    public static String generateJwt(Map<String, Object> claims) {
        String jwt = Jwts.builder()
                .addClaims(claims)
                .signWith(SignatureAlgorithm.HS256, signKey)
                .setExpiration(new Date(System.currentTimeMillis() + expire))
                .compact();
        return jwt;
    }

    /**
     * 生成JWT令牌（重载方法），使用字符串类型的 subject（例如用户名、用户ID 等）
     *
     * @param subject 主题内容，如用户名、用户ID
     * @return JWT令牌
     */
    public static String generateJwt(String subject) {
        return Jwts.builder()
                .setSubject(subject) // 将 subject 设置为 JWT 的 "sub" 字段
                .signWith(SignatureAlgorithm.HS256, signKey) // 签名算法和密钥
                .setExpiration(new Date(System.currentTimeMillis() + expire)) // 过期时间
                .compact(); // 生成字符串形式的 JWT
    }

    /**
     * 解析JWT令牌
     *
     * @param jwt JWT令牌
     * @return JWT第二部分负载 payload 中存储的内容
     */
    public static Claims parseJWT(String jwt) {
        Claims claims = Jwts.parser()
                .setSigningKey(signKey)
                .parseClaimsJws(jwt)
                .getBody();
        return claims;
    }
}
