package com.hyl.service;

import com.hyl.mapper.DeptMapper;
import com.hyl.pojo.Dept;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {
    @Autowired
    private DeptMapper deptMapper;

    //实现findAll方法
    //调用Mapper方法，记得在前面依赖注入
    //没什么具体的处理逻辑，直接返回Mapper方法的返回值
    public List<Dept> findAll(){
        return deptMapper.findAll();
    }

    //删除部门
    public void deleteDept(Integer id){
        //如果部门下有员工，则不允许删除该部门，并给前端提示错误信息：对不起，当前部门下有员工，不能直接删除！
        if (deptMapper.getEmployeeCountByDeptId(id) > 0) {
            throw new RuntimeException("对不起，当前部门下有员工，不能直接删除！");
        }
        deptMapper.deleteDept(id);
    }

    //添加部门
    //要补全基础属性，再调用mapper接口插入数据
    public void addDept(Dept dept){
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.addDept(dept);
    }

    //根据id查询部门
    public Dept getById(Integer id){
        return deptMapper.getById(id);
    }

    //修改部门
    public void update(Dept dept){
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.update(dept);
    }

}
