package com.hyl.controller;

import com.hyl.pojo.PageResult;
import com.hyl.pojo.Result;
import com.hyl.pojo.Student;
import com.hyl.pojo.StudentQueryParam;
import com.hyl.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//学生管理controller
@Slf4j
@RequestMapping("/students")
@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    //学生条件分页查询
    @GetMapping
    public Result getStudentByPage(StudentQueryParam studentQueryParam) {
        log.info("学生条件分页查询: {}", studentQueryParam);
        PageResult pageResult = studentService.getStudentByPage(studentQueryParam);
        return Result.success(pageResult);
    }

    //添加学员
    @PostMapping
    public Result addStudent(@RequestBody Student student) {
        log.info("添加学员{}", student);
        studentService.addStudent(student);
        return Result.success();
    }

    //根据id查询学员
    @GetMapping("/{id}")
    public Result getStudentById(@PathVariable Integer id) {
        log.info("根据id查询学员: {}", id);
        Student student = studentService.getStudentById(id);
        return Result.success(student);
    }

    //修改学员
    @PutMapping
    public Result updateStudent(@RequestBody Student student) {
        log.info("修改学员{}", student);
        studentService.updateStudent(student);
        return Result.success();
    }

    //批量删除学员
    @DeleteMapping("/{ids}")
    public Result deleteStudent(@PathVariable List<Integer> ids) {
        log.info("删除学员: {}", ids);
        studentService.deleteStudent(ids);
        return Result.success();
    }

    //违纪处理
    @PutMapping("/violation/{id}/{score}")
    public Result punishStudent(@PathVariable Integer id, @PathVariable Integer score) {
        log.info("违纪处理{}", id, score);
        studentService.punishStudent(id, score);
        return Result.success();
    }
}
