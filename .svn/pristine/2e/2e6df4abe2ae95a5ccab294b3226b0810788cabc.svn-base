package com.example.demo.basic.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasDepartment;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface BaseDeptService extends IBaseService<BasDepartment> {
    //根据员工档案Id获取二级部门信息
    BasDepartment getDeptInfoByCode( String id);

    //根据部门编号获取部门信息
    BasDepartment getDeptInfoByDtCode(String dtcode);

    //根据名称获取部门信息
    BasDepartment getDeptInfoByDtName( String dtname);

    //获取所有一级部门列表
    List<BasDepartment> getAlldepts();
}
