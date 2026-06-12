package com.example.demo.trainmanage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.trainmanage.entity.CourseManage;
import com.example.demo.trainmanage.model.CourseManageModel;
import com.example.demo.trainmanage.model.PlateModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface CourseManageService extends IBaseService<CourseManage> {
    //  题库清单
    IPage<CourseManageModel> queryCourseManage(Page<CourseManageModel> page,CourseManageModel search);

    //  课程类别清单
    List<PlateModel> queryPlate();
}
