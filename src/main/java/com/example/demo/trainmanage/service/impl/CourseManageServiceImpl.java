package com.example.demo.trainmanage.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.trainmanage.entity.CourseManage;
import com.example.demo.trainmanage.mapper.CourseManageMapper;
import com.example.demo.trainmanage.model.CourseManageModel;
import com.example.demo.trainmanage.model.PlateModel;
import com.example.demo.trainmanage.service.CourseManageService;
import org.springframework.stereotype.Service;

import java.util.List;

@DS("slave1")
@Service
public class CourseManageServiceImpl extends BaseServiceImpl<CourseManageMapper, CourseManage> implements CourseManageService {
    //  题库清单
    public IPage<CourseManageModel> queryCourseManage(Page<CourseManageModel> page, CourseManageModel search){
        return baseMapper.queryCourseManage(page, search);
    }
    //  课程类别清单
    public List<PlateModel> queryPlate(){
        return baseMapper.queryPlate();
    }
}
