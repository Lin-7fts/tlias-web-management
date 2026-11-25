package com.hyl.service;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.hyl.mapper.EmpExprMapper;
import com.hyl.pojo.*;
import com.hyl.mapper.EmpMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.*;

@Slf4j
@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private EmpExprMapper empExprMapper;

    //分页查询
    //先查总记录数
    //再查结果列表，这一步记得把Controller传过来的页码转为起始索引再传给Mapper
    //封装结果到PageResult并返回
    //PageResult要接收总记录数和结果列表，所以要传参，记得给PageResult写构造方法
    /*@Override
    public PageResult page(Integer page, Integer pageSize) {
        Long total = empMapper.count();
        Integer start = (page - 1) * pageSize;
        List<Emp> list = empMapper.list(start, pageSize);
        return new PageResult<Emp>(total, list);
    }*/
    //基于PageHelper的分页查询
    @Override
    public PageResult page(EmpQueryParam empQueryParam) {
        //设置分页参数
        PageHelper.startPage(empQueryParam.getPage(), empQueryParam.getPageSize());
        //查询所有员工
        List<Emp> empList = empMapper.list(empQueryParam);
        //返回结果
        //PageHelper会把结果封装到一个对象中Page中，Page中包含总记录数和结果列表
        //page是List的子类，可以强转
        Page<Emp> p = (Page<Emp>) empList;
        return new PageResult<Emp>(p.getTotal(), p.getResult());
    }

    //新增员工
    //事物管理注解
    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void save(Emp emp) {

        //保存员工基本信息，记得为创建时间赋值
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.save(emp);

        //保存员工所有工作经历
        //先接收工作经历列表，判断工作经历（判断集合CollectionUtils.isEmpty()）是否为空，如果不为空则保存
        //这里要操作的是EmpExprMapper,记得注入
        List<EmpExpr> exprList = emp.getExprList();
        // Service调用执行完保存员工基本信息方法新增该员工，Emp就有了主键id赋值给EmpExper.empId（forEach遍历工作经历赋值该字段）
        if(!CollectionUtils.isEmpty(exprList)){
            exprList.forEach(empExpr -> {
                empExpr.setEmpId(emp.getId());
            });
            empExprMapper.saveBatch(exprList);
        }
    }

    //删除员工
    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void delete(List<Integer> ids) {
        //记得用事物控制
        //1、删除员工基本信息
        empMapper.delete(ids);
        //2、删除员工地经历信息
        empExprMapper.delete(ids);
    }

    //修改员工
    //1、查询回显
    @Override
    public Emp getInfo(Integer id) {
        return empMapper.getInfo(id);
    }

    //2、修改保存

    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void update(Emp emp) {
        //1、修改员工基本信息
        //记得更新修改时间
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);

        //2、修改员工工作经历信息
        //先删后加
        //删除使用之前的 批量删除员工经历 的方法（接收的是id集合）
        empExprMapper.delete(Arrays.asList(emp.getId()));
        //接收前端传来的员工的工作经历列表，判断是否为空，不为空就加入数据库
        //加入前给工作经历的empId赋值
        List<EmpExpr> exprList = emp.getExprList();
        if(!CollectionUtils.isEmpty(exprList)){
            exprList.forEach(empExpr -> {
                empExpr.setEmpId(emp.getId());
            });
            empExprMapper.saveBatch(exprList);
        }
    }

    //查询所有员工
    @Override
    public List<Emp> getAll() {
        return empMapper.getAll();
    }

    //员工登录
    @Override
    public LoginInfo login(Emp emp) {
        //调用Mapper，根据用户名和密码查询员工
        Emp e = empMapper.selectByUsernameAndPassword(emp);

        //判断员工是否存在，如果存在则组装登录成功信息并返回
        if(e != null){
            log.info("登录成功，员工信息{}", e);
            //生成Jwt令牌
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", e.getId());
            claims.put("username", e.getUsername());
            String jwt = JwtUtils.generateToken(claims);
            //返回登录信息、令牌
            return new LoginInfo(e.getId(), e.getUsername(), e.getName(),jwt);
        }
        //不存在则返回null
        return null;
    }
}
