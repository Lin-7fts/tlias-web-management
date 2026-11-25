package com.hyl.mapper;

import com.hyl.pojo.Clazz;
import com.hyl.pojo.ClazzQueryParam;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

// 班级管理Mapper接口
@Mapper
public interface ClazzMapper {

    //班级分页查询
    List<Clazz> getClazzs(ClazzQueryParam queryQueryParam);

    //添加班级`
    void addClazz(Clazz clazz);

    //根据id查询班级
    @Select("SELECT c.*,e.name as masterName FROM clazz c LEFT JOIN emp e ON c.master_id = e.id WHERE c.id = #{id}")
    Clazz getClazzById(Integer id);

    //修改班级
    void updateClazz(Clazz clazz);

    //删除班级
    @Delete("DELETE FROM clazz WHERE id = #{id}")
    void deleteClazz(Integer id);

    //根据班级id查询学生数量
    @Select("SELECT COUNT(*) FROM student WHERE clazz_id = #{id}")
    int getStudentCountByClazzId(Integer id);

    //查询所有班级
    @Select("SELECT c.*,e.name as masterName FROM clazz c LEFT JOIN emp e ON c.master_id = e.id")
    List<Clazz> getAllClazzs();
}
