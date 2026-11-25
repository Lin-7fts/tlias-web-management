package com.hyl.filter;

import com.hyl.pojo.JwtUtils;
import com.hyl.utils.CurrentHolder;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

//令牌校验过滤器
@Slf4j
//@WebFilter(urlPatterns = "/*")
public class TokenFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        //获取请求路径
        String path = req.getRequestURI();

        //判断是否是登录请求，如果路径中包含/login，是登录请求则放行
        if (path.contains("/login")) {
            log.info("登录请求，放行");
            chain.doFilter(request, response);
            return;
        }

        //判断token是否存在，不存在则没有登录，返回401
        String token = req.getHeader("token");
        if (token == null || token.isEmpty()) {
            log.info("token不存在，返回401");
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        //存在则校验令牌，校验失败则返回401
        try {
            Claims claims = JwtUtils.parseToken(token);
            //获取员工id
            Integer empId = Integer.valueOf(claims.get("id").toString());
            //存入ThreadLocal
            CurrentHolder.setCurrentId(empId);
            log.info("当前线程的员工id是：{}，将其存入ThreadLocal", empId);
        } catch (Exception e) {
            log.info("token校验失败,非法令牌，返回401");
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        //校验通过放行
        log.info("token校验通过，合法令牌，放行");
        chain.doFilter(request, response);

        //放行之后，移除ThreadLocal中的数据
        CurrentHolder.remove();

    }
}
