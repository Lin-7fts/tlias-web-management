package com.hyl.pojo;

//工具类，用于生成和解析JWT
/*1. 工具类中有两个方法，一个方法生成令牌，另一个是解析令牌。
        2. 生成令牌时使用的密钥，和测试类中的一致即可。
        3. 令牌的过期时间设置12小时。*/

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.Map;

public class JwtUtils {
    private static final String SECRET_KEY = "aHls";
    private static final long EXPIRATION_TIME = 12 * 60 * 60 * 1000; // 12 hours

    //生成令牌
    public static String generateToken(Map<String, Object> claims) {
        return Jwts.builder()
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .addClaims(claims)
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .compact();
    }

    //解析令牌
    public static Claims parseToken(String token) throws Exception {
        return Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .parseClaimsJws(token)
                .getBody();
    }
}
