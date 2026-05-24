package com.xyuan.mapper;

import com.xyuan.pojo.Dept;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DeptMapper {

    //1.手动结果映射
    /*@Results(id = "deptMap", value = {
            @Result(property = "createTime", column = "create_time"),
            @Result(property = "updateTime", column = "update_time")
    })*/

    //2.起别名
    //@Select("SELECT id, name, create_time createTime, update_time updateTime FROM dept ORDER BY update_time DESC;")
    @Select("SELECT id, name, create_time, update_time FROM dept ORDER BY update_time DESC;")
    List<Dept> findAll();
}
