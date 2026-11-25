package com.hyl.aop;

import com.hyl.anno.Log;
import com.hyl.mapper.OperateLogMapper;
import com.hyl.pojo.OperateLog;
import com.hyl.utils.CurrentHolder;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.Arrays;

/**日志切面，用于记录操作日志
 */
@Slf4j
@Aspect
@Component
public class LogAspect {
    @Autowired
    private OperateLogMapper operateLogMapper;

    // 切点：拦截加了@Log注解的方法
    @Around("@annotation(com.hyl.anno.Log)")
    public Object recordLog(ProceedingJoinPoint joinPoint) throws Throwable {
        // 1. 开始时间
        long begin = System.currentTimeMillis();

        // 2. 执行目标controller方法
        Object result = joinPoint.proceed();

        // 3. 结束时间，计算耗时
        long costTime = System.currentTimeMillis() - begin;

        // 6. 封装OperateLog实体
        OperateLog operateLog = new OperateLog();
        operateLog.setOperateEmpId(getCurrentUserId()); //根据实际情况获取操作员工ID
        operateLog.setOperateTime(LocalDateTime.now());
        operateLog.setClassName(joinPoint.getTarget().getClass().getName()); //获取类名
        operateLog.setMethodName(joinPoint.getSignature().getName()); //获取方法名
        operateLog.setMethodParams(Arrays.toString(joinPoint.getArgs())); //获取方法参数
        operateLog.setReturnValue(result != null ? result.toString() : "void"); //获取返回值
        operateLog.setCostTime(costTime);

        // 保存日志
        log.info("记录操作日志：{}", operateLog);

        // 7. 插入数据库
        operateLogMapper.insert(operateLog);

        return result;
    }

    private Integer getCurrentUserId() {
        // 根据实际情况获取当前用户ID，例如从SecurityContext中获取
        return CurrentHolder.getCurrentId();
    }
}
