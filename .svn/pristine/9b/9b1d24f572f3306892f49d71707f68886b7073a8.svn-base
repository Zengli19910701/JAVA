package com.example.demo.trainmanage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.trainmanage.entity.StudentRole;
import com.example.demo.trainmanage.model.StudentRoleModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface StudentRoleMapper extends BaseMapper<StudentRole> {
    // 角色人员清单
    IPage<StudentRoleModel> AllStudentRoleList(Page<StudentRoleModel> page,@Param("searchModel") StudentRoleModel search);
}
