package com.hyl.service;

import com.hyl.pojo.Dept;

import java.util.List;

public interface DeptService {

    //创建findAll方法
    List<Dept> findAll();

    //删除部门
    void deleteDept(Integer id);

    //添加部门
    void addDept(Dept dept);

    //根据id查询部门
    Dept getById(Integer id);

    //修改部门
    void update(Dept dept);
}
