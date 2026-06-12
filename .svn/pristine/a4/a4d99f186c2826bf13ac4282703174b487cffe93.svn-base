package com.example.demo.trainmanage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.trainmanage.entity.Course;
import com.example.demo.trainmanage.entity.Teacher;
import com.example.demo.trainmanage.model.CourseModel;
import com.example.demo.trainmanage.model.PlateModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CourseMapper extends BaseMapper<Course> {
    //  课程清单
    IPage<CourseModel> queryCourseList(Page<CourseModel> page, @Param("searchModel") CourseModel search);
    //  导出按条件搜索的所有数据
    List<CourseModel> getAlltoExcel(@Param("searchModel") CourseModel searchModel);

    //  课程清单-按课程编码查询培训班学员签到表
    List<CourseModel> querysignInList(String courseNumber);
    //  课程清单-按课程编码查询培训班学员考试表
    List<CourseModel> queryscoreList(String courseNumber);
    //按分数id修改分数
    int setScoreByid(@Param("scoreid")Integer scoreid,@Param("score")Integer score);
    //  课程清单-按课程编码查询培训班学员评估表
    List<CourseModel> queryevaluateList(String courseNumber);

    //  教师清单
    List<Teacher> queryTeacher();
    //  课程类别清单
    List<PlateModel> queryPlate();

    //  根据UserId查询UserNum
    String getUserNumByUserId(@Param("userId")String userId);
}
