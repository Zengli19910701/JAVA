package com.example.demo.trainmanage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.trainmanage.entity.Student;
import com.example.demo.trainmanage.model.StudentModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface StudentMapper extends BaseMapper<Student> {
    // 培训角色清单
    IPage<StudentModel> queryRoleList(Page<StudentModel> page, @Param("searchModel") StudentModel search);
    //  导出按条件搜索的所有数据
    List<StudentModel> getAlltoExcel(@Param("searchModel")StudentModel searchModel);

    // 角色人员清单
    IPage<StudentModel> queryStudentRoleList(Page<StudentModel> page, @Param("trainroleId") long trainroleId,@Param("searchModel") StudentModel search);
//    //人员清单
//    IPage<StudentModel> queryStudentList(Page<StudentModel> page, @Param("searchModel") StudentModel search);
    //部门清单
    List<StudentModel> queryDeptList();
    //部门人员清单
    IPage<StudentModel> DeptStudentList(Page<StudentModel> page, @Param("searchString") String searchString,@Param("deptnum") String deptnum);
}
