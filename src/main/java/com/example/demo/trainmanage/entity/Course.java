package com.example.demo.trainmanage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("spring_trainmanage.t_course")
public class Course {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private long courseId;				//课程ID
    private String courseNumber;		//课程编码
    private String courseName;			//课程名称
    private String courseType;		//课程类型（必学/选学）
    private String courseLevel;	//课程级次（一级/二级）
    private Long teacherId;				//教师id
    //    private String teacher;				//教师
    private Long classHour;					//课时
    private Long trainNum;					//参培人数
    private String trainMode;			//培训方式：线上/线下
    private Long plateId;					//板块id
    //    private String plate;					//板块
    private String examType;				//考试类型：必考、选考
    private String evaluateType;		//评价类型：必评、选评
    private Date closeDate;					//截止日期
    private boolean recommendFlag;				//推荐标识
    private Date createDate;					//生成课程时间
    private String classRoom;					//上课地点
    private String paperId;					//试卷ID
}
