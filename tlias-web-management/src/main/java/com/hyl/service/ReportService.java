package com.hyl.service;

import com.hyl.pojo.ClazzOption;
import com.hyl.pojo.JobOption;

import java.util.List;
import java.util.Map;

public interface ReportService {

    /**
     * 获取员工职位数据
     */
    JobOption getEmpJobData();

    /**
     * 获取员工性别数据
     */
    List<Map<String, Object>> getEmpGenderData();

    /**
     * 获取学生班级数据
     */
    ClazzOption getStudentCountData();

    /**
     * 获取学生学历数据
     */
    List<Map<String, Object>> getStudentDegreeData();
}
