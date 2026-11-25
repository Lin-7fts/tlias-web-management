package com.hyl.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

//过滤器
//@WebFilter(urlPatterns = "/*")  //拦截所有请求
@Slf4j
public class DomeFilter implements Filter {

    //初始化,在web启动时执行，只执行一次
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        log.info("init");
    }

    //过滤器执行方法，每次请求都会执行
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        log.info("拦截到请求...");
        //放行
        chain.doFilter(request, response);

    }
    //销毁，当web销毁时执行，只执行一次
    @Override
    public void destroy() {
        log.info("destroy");
    }
}
