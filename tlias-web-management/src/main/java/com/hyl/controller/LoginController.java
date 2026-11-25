package com.hyl.controller;

import com.hyl.pojo.Emp;
import com.hyl.pojo.LoginInfo;
import com.hyl.pojo.Result;
import com.hyl.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class LoginController {

    @Autowired
    private EmpService empService;

    //登录
    @PostMapping("/login")
    public Result login(@RequestBody Emp emp) {
        log.info("登录：{}", emp);
        //本质校验员工身份
        LoginInfo Info = empService.login(emp);
        //判断是否登录成功
        if(Info != null){
            return Result.success(Info);
        }
        return Result.error("用户名或密码错误");
    }
}
