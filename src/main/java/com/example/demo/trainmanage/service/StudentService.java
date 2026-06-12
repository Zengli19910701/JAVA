package com.example.demo.trainmanage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.trainmanage.entity.Student;
import com.example.demo.trainmanage.model.StudentModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface StudentService extends IBaseService<Student> {
    // 培训角色清单
    IPage<StudentModel> queryRoleList(Page<StudentModel> page, StudentModel search);
    //  导出按条件搜索的所有数据
    List<StudentModel> getAlltoExcel(StudentModel searchModel);

    // 角色人员清单
    IPage<StudentModel> queryStudentRoleList(Page<StudentModel> page,long trainroleId,StudentModel search);
//    //人员清单
//    IPage<StudentModel> queryStudentList(Page<StudentModel> page,StudentModel search);
    //部门清单
    List<StudentModel> queryDeptList();
    //部门人员清单
    IPage<StudentModel> DeptStudentList(Page<StudentModel> page,String searchString,String deptnum);
}
