package com.itheima;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.Data;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {
    @Test
    public void testGenerateJwt(){
        Map<String,Object> dataMap = new HashMap<>();
        dataMap.put("id","1");
        dataMap.put("username","Tom");
        String jwt = Jwts.builder()
            .signWith(SignatureAlgorithm.HS256,"elisa") //调用Jwts类中的builder方法构建令牌,(指定加密算法，密钥)
            .addClaims(dataMap) //添加自定义的信息
            .setExpiration(new Date(System.currentTimeMillis()+3600*1000)) //该令牌的有效期为当前时间后的一个小时
            .compact(); //生成令牌
        System.out.println(jwt);
    }

    @Test
    public void testParseJwt(){
        String token = "eyJhbGciOiJIUzI1NiJ9.eyJpZCI6IjEiLCJ1c2VybmFtZSI6IlRvbSIsImV4cCI6MTc4NjExNTY1Nn0.lt7KRTotTjTDL4DHeDgy41eNqKwjKMh0PtdZKNJOPVI";
        Claims claims = Jwts.parser().setSigningKey("elisa")
                .parseClaimsJws(token)
                .getBody();  //获取自定义信息
        System.out.println(claims);
    }
}
