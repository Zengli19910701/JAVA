package com.example.demo.trainmanage.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.trainmanage.model.CourseManageModel;
import com.example.demo.trainmanage.model.PlateModel;
import com.example.demo.trainmanage.model.StudentModel;
import com.example.demo.trainmanage.service.CourseManageService;
import com.example.demo.trainmanage.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/trainmanage/coursemanage")
public class CourseManageController {
    //题库
    @Autowired
    private CourseManageService courseManageService;
    //    角色
    @Autowired
    private StudentService studentService;

    //    @AceAuth("获取项目信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        CourseManageModel searchModel = JSONObject.parseObject(search,CourseManageModel.class);

        Page<CourseManageModel> page = new Page<>(current, size);
        IPage<CourseManageModel> pageList = courseManageService.queryCourseManage(page, searchModel);
        return R.ok().put("page", pageList);
    }

    //@AceAuth("获取课程类别信息")
    @RequestMapping(value = "/getplateoptions", method = RequestMethod.GET)
    public R getplateoptions() {
        List<PlateModel> get = courseManageService.queryPlate();
        return R.ok().put("instance", get);
    }
    //@AceAuth("获取课程类别信息")
    @RequestMapping(value = "/getroleoptions", method = RequestMethod.GET)
    public R getroleoptions() {
        StudentModel searchModel = new StudentModel();
        Page<StudentModel> page1 = new Page<>(1, 10);
        IPage<StudentModel> pageList1 = studentService.queryRoleList(page1, searchModel);
        Page<StudentModel> page = new Page<>(1, pageList1.getTotal());
        IPage<StudentModel> pageList = studentService.queryRoleList(page, searchModel);
        return R.ok().put("page", pageList);
    }
}
