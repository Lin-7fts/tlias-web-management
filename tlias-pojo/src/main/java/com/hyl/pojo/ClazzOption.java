package com.hyl.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

//学生班级统计结果
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClazzOption {
    private List clazzList; //班级列表
    private List dataList; //数据列表
}
