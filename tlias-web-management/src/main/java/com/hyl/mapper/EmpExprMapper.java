package com.hyl.mapper;

import com.hyl.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

//员工工作经历操作的mapper接口
@Mapper
public interface EmpExprMapper {

    //新增员工的工作经历批量保存
    //动态sql实现批量保存，经历不确定有多少段
    //使用xml配置文件实现
    //前端的请求json中并没有传递该经历的员工编号，如何获取呢？
    //主键返回@Options获取到生成的主键
    // Service调用执行完保存员工基本信息方法新增该员工，Emp就有了主键id赋值给EmpExper.empId
    // 接下来再保存的工作经历就都知道是这个员工的
    void saveBatch(List<EmpExpr> exprList);

    //根据员工编号删除该员工对应的工作经历
    void delete(List<Integer> ids);
}
