package com.hyl.controller;

import com.hyl.pojo.Clazz;
import com.hyl.pojo.ClazzQueryParam;
import com.hyl.pojo.PageResult;
import com.hyl.pojo.Result;
import com.hyl.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// 班级管理controller
@Slf4j
@RequestMapping("/clazzs")
@RestController
public class ClazzController {

    @Autowired
    private ClazzService clazzService;

    //班级条件分页查询
    //将查询参数封装为ClazzQueryParam对象方便接收参数
    @GetMapping
    public Result getClazzs(ClazzQueryParam queryQueryParam) {
        log.info("班级分页查询{}", queryQueryParam);
        PageResult<Clazz> pageResult = clazzService.getClazzs(queryQueryParam);
        return Result.success(pageResult);
    }

    //添加班级
    @PostMapping
    public Result addClazz(@RequestBody Clazz clazz) {
        log.info("添加班级{}", clazz);
        clazzService.addClazz(clazz);
        return Result.success();
    }

    //根据id查班级
    @GetMapping("/{id}")
    public Result getClazzById(@PathVariable Integer id) {
        log.info("根据id查询班级{}", id);
        Clazz clazz = clazzService.getClazzById(id);
        return Result.success(clazz);
    }

    //修改班级
    @PutMapping
    public Result updateClazz(@RequestBody Clazz clazz) {
        log.info("修改班级{}", clazz);
        clazzService.updateClazz(clazz);
        return Result.success();
    }

    //删除班级
    @DeleteMapping("/{id}")
    public Result deleteClazz(@PathVariable Integer id) {
        log.info("删除班级{}", id);
        clazzService.deleteClazz(id);
        return Result.success();
    }

    //查询所有班级
    @GetMapping("/list")
    public Result getAllClazzs() {
        log.info("查询所有班级");
        List<Clazz> clazzs = clazzService.getAllClazzs();
        return Result.success(clazzs);
    }
}
