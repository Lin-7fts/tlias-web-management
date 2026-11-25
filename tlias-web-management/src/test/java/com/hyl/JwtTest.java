package com.hyl;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {

    // 测试生成JWT
    @Test
    public void testGenJwt() {
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", 10);
        claims.put("username", "admin");

        String jwt = Jwts.builder().signWith(SignatureAlgorithm.HS256, "aHls") // 设置签名算法和密钥
                .addClaims(claims) // 添加自定义信息
                .setExpiration(new Date(System.currentTimeMillis() + 60 * 1000)) // 设置过期时间
                .compact(); // 生成JWT

        System.out.println(jwt);
    }

    // 测试解析JWT
    @Test
    public void testParseJwt() {
        String token = "eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MTAsInVzZXJuYW1lIjoiYWRtaW4iLCJleHAiOjE3OTM5NTQwMTZ9.3gFhI_EEG46dASk1imjR7cevCIubWthNZV-HMj1N-C8";
        Claims claims = Jwts.parser().setSigningKey("aHls") // 设置签名密钥
                .parseClaimsJws(token) // 解析JWT
                .getBody(); // 获取自定义信息
        System.out.println(claims);
    }
}
