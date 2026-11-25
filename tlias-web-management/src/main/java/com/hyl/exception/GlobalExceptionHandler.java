package com.hyl.exception;

import com.hyl.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

//全局异常处理
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    //处理所有异常，拦截Exception异常，返回Result对象
    @ExceptionHandler
    public Result handleException(Exception e){
        log.error("出现异常了：{}", e);
        //返回错误信息给前端
        return Result.error("出错了，请联系管理员");
    }

    //处理重复异常，例如手机号重复、用户名重复等
    @ExceptionHandler
    public Result handleDuplicateKeyException(DuplicateKeyException e){
        log.error("出现异常了：{}", e);
        //返回错误信息给前端
        String message = e.getMessage();
        //提示重复的值
        int i = message.indexOf("Duplicate entry");
        String errMsg = message.substring(i);
        String[] arr = errMsg.split(" ");
        return Result.error(arr[2] + "已存在");
    }

    /*如果该班级下关联的有学生，是不允许删除的，并提示错误信息：
            "对不起, 该班级下有学生, 不能直接删除"。 */
    @ExceptionHandler
    public Result handleExceptionDeleteClazz(RuntimeException e){
        log.error("出现异常了：{}", e);
        //返回错误信息给前端
        return Result.error(e.getMessage());
    }


}
