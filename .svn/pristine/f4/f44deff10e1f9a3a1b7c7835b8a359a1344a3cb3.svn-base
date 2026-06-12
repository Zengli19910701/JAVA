package com.example.demo.trainmanage.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.trainmanage.entity.StudentRole;
import com.example.demo.trainmanage.mapper.StudentRoleMapper;
import com.example.demo.trainmanage.model.StudentRoleModel;
import com.example.demo.trainmanage.service.StudentRoleService;
import org.springframework.stereotype.Service;

@DS("slave1")
@Service
public class StudentRoleServiceImpl extends BaseServiceImpl<StudentRoleMapper, StudentRole> implements StudentRoleService {
    // 角色人员清单
    public IPage<StudentRoleModel> AllStudentRoleList(Page<StudentRoleModel> page, StudentRoleModel search){
        return baseMapper.AllStudentRoleList(page, search);
    }
}
