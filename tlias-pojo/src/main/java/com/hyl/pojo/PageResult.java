package com.hyl.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

//分页结果封装类
//生成pageresult的时候传递进来泛型T
//PageResult要接收总记录数和结果列表，所以要传参，记得给PageResult写构造方法
//lombok注解,有参构造，无参构造，get和set方法
@AllArgsConstructor
@NoArgsConstructor
@Data
public class PageResult<T> {
    private Long total;
    private List<T> rows;


}
