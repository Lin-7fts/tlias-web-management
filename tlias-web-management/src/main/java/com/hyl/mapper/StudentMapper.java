package com.hyl.mapper;

import com.hyl.pojo.Student;
import com.hyl.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {

    //分页查询学生
    List<Student> getStudentByPage(StudentQueryParam studentQueryParam);

    //添加学生
    void addStudent(Student student);

    //根据id查询学生
    @Select("select s.*, c.name as clazzName from student s join clazz c on s.clazz_id = c.id where s.id = #{id}")
    Student getStudentById(Integer id);

    //修改学生
    void updateStudent(Student student);

    //删除学生
    void deleteStudent(List<Integer> ids);

    //违纪处理（修改学生处分记录）
    void punishStudent(Integer id, Integer score, LocalDateTime now);

    //统计各班学生人数
    List<Map<String, Object>> countStudent();

    //统计各学历学生人数
    List<Map<String, Object>> countDegree();
}
