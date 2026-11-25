package com.hyl.service;

import com.hyl.pojo.PageResult;
import com.hyl.pojo.Student;
import com.hyl.pojo.StudentQueryParam;

import java.util.List;

//学生管理service接口
public interface StudentService {

    //根据条件分页查询学生
    public PageResult<Student> getStudentByPage(StudentQueryParam studentQueryParam);

    //添加学生
    void addStudent(Student student);

    //根据id查询学生
    Student getStudentById(Integer id);

    //修改学生
    void updateStudent(Student student);

    //删除学生
    void deleteStudent(List<Integer> ids);

    //违纪处理
    void punishStudent(Integer id, Integer score);
}
