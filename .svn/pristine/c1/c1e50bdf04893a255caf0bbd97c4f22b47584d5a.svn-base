package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.basic.entity.BasDepartment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BaseDeptMapper extends BaseMapper<BasDepartment> {
    //根据登录人id获取部门信息
    BasDepartment getDeptInfoByCode(@Param("id")  String id);
    //根据部门编码获取部门信息
    BasDepartment getDeptInfoByDtCode(@Param("dt")  String dtcode);

    //根据名称获取部门信息
    BasDepartment getDeptInfoByDtName(@Param("dm")  String dtname);

    //获取所有一级部门列表
    List<BasDepartment> getAlldepts();

}
