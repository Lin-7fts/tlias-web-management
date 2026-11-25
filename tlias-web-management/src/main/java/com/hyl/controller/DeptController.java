package com.hyl.controller;

import com.hyl.anno.Log;
import com.hyl.pojo.Dept;
import com.hyl.pojo.Result;
import com.hyl.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {
    //优化日志输出
    //private static final Logger log = LoggerFactory.getLogger(DeptController.class)
    //用lambook简写@Slf4j

    //调用service，service已经通过注解交给了IOC，这里直接注入（直接声明service）使用，记得加上依赖注入的注解
    @Autowired
    private DeptService deptService;

    //返回值：最终要返回一个统一的响应结果
    //定义一个方法处理一个请求，，要注解指定（请求路径）处理的是哪个请求
    //@RequestMapping(value = "/depts", method = RequestMethod.GET)
    @GetMapping
    public Result findAll(){
        //输出日志
        //System.out.println("查询所有部门");
        log.info("查询所有部门");
        //查询所有部门，返回值封装到一个List里
        //代码能走到return说明成功了，最终返回Result.success(结果)
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);
    }

    //删除部门
    //接收参数
    //返回result用无参的success
    @Log
    @DeleteMapping
    public Result deleteDept(Integer id){
        //System.out.println("删除部门" + id);
        //log可用占位符，{}代替
        log.info("删除部门{}", id);
        deptService.deleteDept(id);
        return Result.success();
    }

    //添加部门
    @Log
    @PostMapping
    public Result add(@RequestBody Dept dept){
        //System.out.println("添加部门" + dept);
        //log可用占位符，{}代替
        log.info("添加部门{}", dept);
        deptService.addDept(dept);
        return Result.success();
    }

    //根据id查询部门
    //@PathVariable路径参数
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){
        //System.out.println("根据id查询部门" + id);
        //log可用占位符，{}代替
        log.info("根据id查询部门{}", id);
        Dept dept = deptService.getById(id);
        return Result.success(dept);
    }

    //修改部门
    @Log
    @PutMapping
    public Result update(@RequestBody Dept dept){
        //System.out.println("修改部门" + dept);
        //log可用占位符，{}代替
        log.info("修改部门{}", dept);
        deptService.update(dept);
        return Result.success();
    }

}
