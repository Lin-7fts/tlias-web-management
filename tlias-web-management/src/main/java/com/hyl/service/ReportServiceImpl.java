package com.hyl.service;

import com.hyl.mapper.EmpMapper;
import com.hyl.mapper.StudentMapper;
import com.hyl.pojo.ClazzOption;
import com.hyl.pojo.JobOption;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private StudentMapper studentMapper;

    //获取员工职位数据
    @Override
    public JobOption getEmpJobData() {
        //1.调用Mapper接口，获取数据
        List<Map<String, Object>> list = empMapper.countJob();

        //2.组装结果并返回
        List<Object> jobList = list.stream().map(dataMap -> dataMap.get("pos")).toList();
        List<Object> dataList = list.stream().map(dataMap -> dataMap.get("num")).toList();
        return new JobOption(jobList, dataList);
    }

    //获取员工性别数据
    @Override
    public List<Map<String, Object>> getEmpGenderData() {
        //1.调用Mapper接口，获取数据
        return empMapper.countGender();
    }

    //获取学生班级数据
    @Override
    public ClazzOption getStudentCountData() {
        //1.调用Mapper接口，获取数据
        List<Map<String, Object>> list = studentMapper.countStudent();

        //2.组装结果并返回
        List<Object> clazzList = list.stream().map(dataMap -> dataMap.get("clazz")).toList();
        List<Object> dataList = list.stream().map(dataMap -> dataMap.get("num")).toList();
        return new ClazzOption(clazzList, dataList);
    }

    //获取学生学历数据
    @Override
    public List<Map<String, Object>> getStudentDegreeData() {
        //1.调用Mapper接口，获取数据
        return studentMapper.countDegree();
    }

}
