package com.example.demo.trainmanage.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.trainmanage.entity.Student;
import com.example.demo.trainmanage.mapper.StudentMapper;
import com.example.demo.trainmanage.model.StudentModel;
import com.example.demo.trainmanage.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@DS("slave1")
@Service
public class StudentServiceImpl extends BaseServiceImpl<StudentMapper, Student> implements StudentService {
    // 培训角色清单
    public IPage<StudentModel> queryRoleList(Page<StudentModel> page, StudentModel search){
        return baseMapper.queryRoleList(page, search);
    }
    //  导出按条件搜索的所有数据
    public List<StudentModel> getAlltoExcel(StudentModel searchModel){
        return baseMapper.getAlltoExcel(searchModel);
    }

    // 角色人员清单
    public IPage<StudentModel> queryStudentRoleList(Page<StudentModel> page,long trainroleId,StudentModel search){
        return baseMapper.queryStudentRoleList(page, trainroleId, search);
    }
//    //人员清单
//    public IPage<StudentModel> queryStudentList(Page<StudentModel> page,StudentModel search){
//        return baseMapper.queryStudentList(page, search);
//    }
    //部门清单
    public List<StudentModel> queryDeptList(){
        return baseMapper.queryDeptList();
    }
    //部门人员清单
    public IPage<StudentModel> DeptStudentList(Page<StudentModel> page,String searchString,String deptnum){
        return baseMapper.DeptStudentList(page, searchString, deptnum);
    }
}
