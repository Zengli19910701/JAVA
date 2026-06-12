package com.example.demo.trainmanage.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.trainmanage.entity.Course;
import com.example.demo.trainmanage.entity.Teacher;
import com.example.demo.trainmanage.mapper.CourseMapper;
import com.example.demo.trainmanage.model.CourseModel;
import com.example.demo.trainmanage.model.PlateModel;
import com.example.demo.trainmanage.service.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;

@DS("slave1")
@Service
public class CourseServiceImpl extends BaseServiceImpl<CourseMapper, Course> implements CourseService {
    // 课程清单
    public IPage<CourseModel> queryCourseList(Page<CourseModel> page, CourseModel search){
        return baseMapper.queryCourseList(page,search);
    }
    //  导出按条件搜索的所有数据
    public List<CourseModel> getAlltoExcel(CourseModel searchModel){
        return baseMapper.getAlltoExcel(searchModel);
    }

    //  课程清单-按课程编码查询培训班学员签到表
    public List<CourseModel> querysignInList(String courseNumber){
        return baseMapper.querysignInList(courseNumber);
    }
    //  课程清单-按课程编码查询培训班学员考试表
    public List<CourseModel> queryscoreList(String courseNumber){
        return baseMapper.queryscoreList(courseNumber);
    }
    //按分数id修改分数
    public int setScoreByid(Integer scoreid,Integer score){
        return baseMapper.setScoreByid(scoreid,score );
    }
    //  课程清单-按课程编码查询培训班学员评估表
    public List<CourseModel> queryevaluateList(String courseNumber){
        return baseMapper.queryevaluateList(courseNumber);
    }

    //  教师清单
    public List<Teacher> queryTeacher(){
        return baseMapper.queryTeacher();
    }
    //  课程类别清单
    public List<PlateModel> queryPlate(){
        return baseMapper.queryPlate();
    }

    //  根据UserId查询UserNum
    public String getUserNumByUserId(String userId){
        return baseMapper.getUserNumByUserId(userId);
    }
}
