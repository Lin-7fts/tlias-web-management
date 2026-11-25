package com.hyl.controller;

import com.hyl.pojo.Emp;
import com.hyl.pojo.EmpQueryParam;
import com.hyl.pojo.PageResult;
import com.hyl.pojo.Result;
import com.hyl.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

//员工管理的Controller类
@RequestMapping("/emps")
@Slf4j
@RestController
public class EmpController {

    @Autowired
    private EmpService empService;

    //分页查询员工信息
    //接收简单参数
    //用pageresult接收结果，然后传递给Result
    //添加条件分页参数，接收条件参数,条件属性形参名称与请求参数一致所以不用加注解
    //日期要指定前端传入的日期格式@DataTimeFormat
    /*@GetMapping
    public Result page(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer pageSize,
                       String name,Integer gender,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end){
        log.info("分页查询员工信息, page: {}, pageSize: {}, name: {}, gender: {}, begin: {}, end: {}", page, pageSize, name, gender, begin, end);
        PageResult<Emp> pageResult = empService.page(page,pageSize,name,gender,begin,end);
        return Result.success(pageResult);
    }*/
    //封装请求参数
    @GetMapping
    public Result page(EmpQueryParam empQueryParam) {
        log.info("分页查询员工信息：{}", empQueryParam);
        PageResult<Emp> pageResult = empService.page(empQueryParam);
        return Result.success(pageResult);
    }


    //新增员工
    //json格式的数据要封装到Emp对象中，注解@RequestBody
    @PostMapping
    public Result save(@RequestBody Emp emp){
        log.info("新增员工：{}", emp);
        empService.save(emp);
        return Result.success();
    }

    //删除员工
    //数组接收id /list集合接收，一般用后者
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids){
        log.info("删除员工：{}", ids);
        empService.delete(ids);
        return Result.success();
    }

    //修改：查询回显
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("查询员工：{}", id);
        Emp emp = empService.getInfo(id);
        return Result.success(emp);
    }

    //修改：提交修改
    @PutMapping
    public Result update(@RequestBody Emp emp){
        log.info("修改员工：{}", emp);
        empService.update(emp);
        return Result.success();
    }

    //查询全部员工
    @GetMapping("/list")
    public Result getAll(){
        log.info("查询全部员工");
        List<Emp> empList = empService.getAll();
        return Result.success(empList);
    }
}
