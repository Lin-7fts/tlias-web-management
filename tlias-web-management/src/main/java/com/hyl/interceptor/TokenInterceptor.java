package com.hyl.interceptor;

import com.hyl.pojo.JwtUtils;
import com.hyl.utils.CurrentHolder;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;


//拦截器，用于校验令牌
@Slf4j
@Component
public class TokenInterceptor implements HandlerInterceptor {
    //在目标资源方法运行之前校验令牌
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        /*//获取请求路径
        String path = request.getRequestURI();

        //判断是否是登录请求，如果路径中包含/login，是登录请求则放行
        if (path.contains("/login")) {
            log.info("登录请求，放行");
            return true;
        }
*/

        String token = request.getHeader("token");

        //判断token是否存在，不存在则没有登录，返回401
        if (token == null || token.isEmpty()) {
            log.info("token不存在，返回401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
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
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        //校验通过放行
        log.info("token校验通过，合法令牌，放行");
        return true;

    }


    //放行之后，移除ThreadLocal中的数据
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
                           @Nullable ModelAndView modelAndView) throws Exception {
        CurrentHolder.remove();
    }
}
