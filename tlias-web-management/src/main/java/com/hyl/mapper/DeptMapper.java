package com.hyl.mapper;

import com.hyl.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {

    //查询所有部门，返回值是一个List集合
    //记得先连上数据库
    @Select("select id, name, create_time, update_time from dept order by update_time desc")
    List<Dept> findAll();

    @Delete("delete from dept where id = #{id}")
    void deleteDept(Integer id);

    //占位符号内要写的是参数的属性名（驼峰而不是下划线）
    @Insert("insert into Dept (name, create_time, update_time) values (#{name}, #{createTime}, #{updateTime})")
    void addDept(Dept dept);

    @Select("select name, create_time, update_time from Dept where id = #{id}")
    Dept getById(Integer id);

    @Update("update dept set name = #{name},update_time = #{updateTime} where id = #{id}")
    void update(Dept dept);

    //根据部门id查询该部门下的员工数量
    @Select("select count(*) from emp where dept_id = #{id}")
    int getEmployeeCountByDeptId(Integer id);
}
