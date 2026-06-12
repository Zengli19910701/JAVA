package com.example.demo.trainmanage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.trainmanage.entity.StudentRole;
import com.example.demo.trainmanage.model.StudentRoleModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface StudentRoleService extends IBaseService<StudentRole> {
    // 角色人员清单
    IPage<StudentRoleModel> AllStudentRoleList(Page<StudentRoleModel> page,StudentRoleModel search);
}
