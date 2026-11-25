package com.hyl.service;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.hyl.mapper.StudentMapper;
import com.hyl.pojo.PageResult;
import com.hyl.pojo.Student;
import com.hyl.pojo.StudentQueryParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

//学生管理service实现类
@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentMapper studentMapper;

    //根据条件分页查询学生
    @Override
    public PageResult<Student> getStudentByPage(StudentQueryParam studentQueryParam) {
        //利用pageHelper得到分页参数
        PageHelper.startPage(studentQueryParam.getPage(), studentQueryParam.getPageSize());

        //获取数据
        List<Student> studentList = studentMapper.getStudentByPage(studentQueryParam);
        Page<Student> p = (Page<Student>) studentList;

        //返回结果
        return new PageResult<>(p.getTotal(), p.getResult());
    }

    //添加学生
    @Override
    public void addStudent(Student student) {
        //设置创建时间
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());

        studentMapper.addStudent(student);
    }

    //根据id查询学生
    @Override
    public Student getStudentById(Integer id) {
        return studentMapper.getStudentById(id);
    }

    //修改学生
    @Override
    public void updateStudent(Student student) {
        //设置更新时间
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.updateStudent(student);
    }

    //删除学生
    @Override
    public void deleteStudent(List<Integer> ids) {
        studentMapper.deleteStudent(ids);
    }

    //违纪处理
    @Override
    public void punishStudent(Integer id, Integer score) {
        //更新修改时间
        LocalDateTime now = LocalDateTime.now();
        studentMapper.punishStudent(id, score, now);
    }
}
