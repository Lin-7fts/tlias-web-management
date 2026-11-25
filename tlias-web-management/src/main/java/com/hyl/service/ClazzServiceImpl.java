package com.hyl.service;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.hyl.mapper.ClazzMapper;
import com.hyl.pojo.Clazz;
import com.hyl.pojo.ClazzQueryParam;
import com.hyl.pojo.PageResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

// 班级管理service实现类
@Service
public class ClazzServiceImpl implements ClazzService {
    @Autowired
    private ClazzMapper clazzMapper;

    // 班级条件分页查询
    @Override
    public PageResult<Clazz> getClazzs(ClazzQueryParam queryQueryParam) {
        //使用PageHelper
        PageHelper.startPage(queryQueryParam.getPage(), queryQueryParam.getPageSize());

        //操作数据库获取数据
        List<Clazz> clazzs = clazzMapper.getClazzs(queryQueryParam);
        //处理数据，给status字段赋值
        /*- 当前时间 > 结课时间：状态未 已结课。
        - 当前时间 < 开课时间：状态未 未开班。
        - 否则，就是 在读中。*/
        clazzs.forEach(clazz -> {
            if (clazz.getEndDate().isBefore(LocalDate.now())) {
                clazz.setStatus("已结课");
            } else if (clazz.getBeginDate().isAfter(LocalDate.now())) {
                clazz.setStatus("未开班");
            } else {
                clazz.setStatus("在读中");
            }
        });
        //返回结果
        Page<Clazz> p = (Page<Clazz>) clazzs;
        return new PageResult<Clazz>(p.getTotal(), p.getResult());
    }

    // 添加班级
    @Override
    public void addClazz(Clazz clazz) {
        //设置创建时间
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());

        clazzMapper.addClazz(clazz);
    }

    // 根据id查询班级
    @Override
    public Clazz getClazzById(Integer id) {
        Clazz clazz = clazzMapper.getClazzById(id);
        //处理数据，给status字段赋值
        /*- 当前时间 > 结课时间：状态未 已结课。
        - 当前时间 < 开课时间：状态未 未开班。
        - 否则，就是 在读中。*/
            if (clazz.getEndDate().isBefore(LocalDate.now())) {
                clazz.setStatus("已结课");
            } else if (clazz.getBeginDate().isAfter(LocalDate.now())) {
                clazz.setStatus("未开班");
            } else {
                clazz.setStatus("在读中");
            }
        return clazz;
    }

    // 修改班级
    @Override
    public void updateClazz(Clazz clazz) {
        //更新更新时间
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.updateClazz(clazz);
    }

    // 删除班级
    @Override
    public void deleteClazz(Integer id) {
        //如果该班级下有学生，则不能删除
        if (clazzMapper.getStudentCountByClazzId(id) > 0) {
            throw new RuntimeException("对不起, 该班级下有学生, 不能直接删除");
        }
        clazzMapper.deleteClazz(id);
    }

    // 查询所有班级
    @Override
    public List<Clazz> getAllClazzs() {
        List<Clazz> clazzs = clazzMapper.getAllClazzs();

        //处理数据，给status字段赋值
        /*- 当前时间 > 结课时间：状态未 已结课。
        - 当前时间 < 开课时间：状态未 未开班。
        - 否则，就是 在读中。*/
        clazzs.forEach(clazz -> {
            if (clazz.getEndDate().isBefore(LocalDate.now())) {
                clazz.setStatus("已结课");
            } else if (clazz.getBeginDate().isAfter(LocalDate.now())) {
                clazz.setStatus("未开班");
            } else {
                clazz.setStatus("在读中");
            }
        });
        return clazzs;
    }
}
