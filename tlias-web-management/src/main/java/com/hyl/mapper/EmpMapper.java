package com.hyl.mapper;

import com.hyl.pojo.Emp;
import com.hyl.pojo.EmpQueryParam;
import com.hyl.pojo.JobOption;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

//操作员工信息
@Mapper
public interface EmpMapper {

    //分页查询
    /*//查询员工总数量
    @Select("select count(*) from emp e left join dept d on e.dept_id = d.id")
    public Long count();

    //分页查询
    @Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id = d.id " +
            "order by e.update_time desc limit #{start},#{pageSize}")
    public List<Emp> list(Integer start,Integer pageSize);*/

    //使用pagehelper
    //查询所有员工，删掉limit
    //使用pagehelper的sql语句后面不能加分号
    //添加条件分页查询，复杂的sql语句用xml映射配置文件
    /*@Select("select e.*,d.name deptName from emp e left join dept d " +
            "on e.dept_id = d.id order by e.update_time desc")*/
    //public List<Emp> list(String name, Integer gender, LocalDate begin, LocalDate end);
    //条件查询
    //sql语句在EmpMapper.xml中编写，只要属性名和EmpQueryParam的属性名一致即可
    List<Emp> list(EmpQueryParam empQueryParam);

    //新增员工，保存员工基本信息
    /*  "image": "https://web-framework.oss-cn-hangzhou.aliyuncs.com/2022-09-03-07-37-38222.jpg",
              "username": "linpingzhi",
              "name": "林测试",
              "gender": 1,
              "job": 1,
              "entryDate": "2022-09-18",
              "deptId": 1,
              "phone": "18809091234",
              "salary": 8000,*/
    //主键返回@Options获取到生成的主键
    // Service调用执行完这个方法新增该员工，Emp就有了主键id赋值给EmpExper.empId
    // 接下来的保存的工作经历就都知道是这个员工的
    @Options(useGeneratedKeys = true, keyProperty = "id")
    @Insert("insert into emp (image, username, name, gender, job, entry_date, dept_id, create_time, update_time, phone, salary) " +
            "values (#{image}, #{username}, #{name}, #{gender}, #{job}, #{entryDate}, #{deptId}, #{createTime}, #{updateTime}, #{phone}, #{salary})")
    void save(Emp emp);

    //删除员工
    void delete(List<Integer> ids);

    //查询回显，根据id查询员工信息
    Emp getInfo(Integer id);

    //修改员工
    void updateById(Emp emp);

    //统计各职位员工数量
    //将职位和数量分别封装为Map对象，返回List
    //一条数据是一个Map对象，包含职位和数量
    List<Map<String, Object>> countJob();

    //统计各性别员工数量
    List<Map<String, Object>> countGender();

    //查询所有员工信息
    @Select("select * from emp")
    List<Emp> getAll();

    //根据用户名和密码查询员工
    @Select("select id,username,name from emp where username = #{username} and password = #{password}")
    Emp selectByUsernameAndPassword(Emp emp);
}
