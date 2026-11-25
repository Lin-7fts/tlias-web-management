package com.hyl.service;

import com.hyl.pojo.Emp;
import com.hyl.pojo.EmpQueryParam;
import com.hyl.pojo.LoginInfo;
import com.hyl.pojo.PageResult;

import java.time.LocalDate;
import java.util.List;

public interface EmpService {
    /**
     * 分页查询员工信息
     * @param empQueryParam
     */
    //PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end);

    PageResult<Emp> page(EmpQueryParam empQueryParam);

    //新增员工
    void save(Emp emp);

    //删除员工
    void delete(List<Integer> ids);

    //根据id查询员工信息,查询回显
    Emp getInfo(Integer id);

    //修改员工信息
    void update(Emp emp);

    //查询全部员工
    List<Emp> getAll();

    //员工登录
    LoginInfo login(Emp emp);
}
