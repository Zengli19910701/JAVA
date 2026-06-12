package com.example.demo.trainmanage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.trainmanage.entity.CourseManage;
import com.example.demo.trainmanage.model.CourseManageModel;
import com.example.demo.trainmanage.model.PlateModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CourseManageMapper extends BaseMapper<CourseManage> {
    //  题库清单
    IPage<CourseManageModel> queryCourseManage(Page<CourseManageModel> page, @Param("searchModel") CourseManageModel search);

    //  课程类别清单
    List<PlateModel> queryPlate();
}
