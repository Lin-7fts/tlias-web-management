package com.hyl.service;

import com.hyl.pojo.Clazz;
import com.hyl.pojo.ClazzQueryParam;
import com.hyl.pojo.PageResult;

import java.util.List;

// 班级管理service接口
public interface ClazzService {

    // 班级分页查询
    PageResult<Clazz> getClazzs(ClazzQueryParam queryQueryParam);

    // 添加班级
    void addClazz(Clazz clazz);

    // 根据id查询班级
    Clazz getClazzById(Integer id);

    // 修改班级
    void updateClazz(Clazz clazz);

    // 删除班级
    void deleteClazz(Integer id);

    // 查询所有班级
    List<Clazz> getAllClazzs();
}
