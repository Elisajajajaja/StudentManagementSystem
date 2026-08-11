package com.itheima.utils;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.Map;

/**
 * JWT工具类
 * 用于生成和解析JWT令牌
 */
public class JwtUtils {

    // 密钥（实际项目中应配置在配置文件中）
    private static final String SECRET_KEY = "elisa";

    // 过期时间：12小时（单位：毫秒）
    private static final long EXPIRATION_TIME = 12 * 3600 * 1000L;

    /**
     * 生成JWT令牌
     * @param claims 自定义数据（用户信息等）
     * @return JWT令牌字符串
     */
    public static String generateJwt(Map<String, Object> claims) {
        return Jwts.builder()
                .setClaims(claims)  // 设置自定义数据
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))  // 设置过期时间
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)  // 设置加密算法和密钥
                .compact();  // 生成令牌
    }

    /**
     * 解析JWT令牌
     * @param token JWT令牌字符串
     * @return 解析后的Claims对象（包含自定义数据）
     * @throws io.jsonwebtoken.JwtException 如果令牌无效或已过期
     */
    public static Claims parseJwt(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET_KEY)  // 设置密钥用于验证
                .parseClaimsJws(token)  // 解析令牌
                .getBody();  // 获取自定义数据
    }

    /**
     * 验证令牌是否有效
     * @param token JWT令牌字符串
     * @return true-有效，false-无效或已过期
     */
    public static boolean validateToken(String token) {
        try {
            parseJwt(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}