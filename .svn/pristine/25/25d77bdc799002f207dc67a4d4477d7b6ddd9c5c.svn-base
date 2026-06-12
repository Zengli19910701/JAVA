package com.example.demo.trainmanage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("spring_trainmanage.course_lzw")
public class CourseManage {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String generateid;				//课程ID
    private String courseCategory;				//类别
    private String courseCredit;				//课程学分、课时
    private String courseName;			//课程名称
    private String courseNumber;		//课程编码
    private String courseRank;				//课程级次（一级/二级）
    private String courseType;				//培训方式：线上/线下
    private String expiredDate;				//截止日期
    private boolean  requireComment;				//评价类型：必评、选评
    private boolean  requireExamination;				//
    private String seletedStudentRoleIdArr;				//角色编号train_role_num
    private String studyType;				//课程类型（必学obligatory/选学Elective）
    private String teacherId;				//教师id
    private String teacherName;				//教师名称
    private String whetherExamination;				////考试类型：必考examination、选考optionalExamination
}
