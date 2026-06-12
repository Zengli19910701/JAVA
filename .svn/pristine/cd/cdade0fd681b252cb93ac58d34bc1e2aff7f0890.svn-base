package com.example.demo.trainmanage.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
public class CourseModel {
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
    private String teacherName;				//教师名称
    private Long classHour;					//课时
    private Long trainNum;					//参培人数
    private String trainMode;			//培训方式：线上/线下
    private Long plateId;					//板块id
    private String plate;					//板块
    private Long trainroleId;				//角色id
    private String role;					//角色
    private String [] trainroleIdList;				//角色id
    private String examType;				//考试类型：必考、选考
    private String evaluateType;		//评价类型：必评、选评
    private Date closeDate;					//截止日期
    private boolean recommendFlag;				//推荐标识
    private Date createDate;					//生成课程时间
    private String classRoom;					//上课地点
    private String paperId;					//试卷ID
    /**
     * 日期范围
     */
    private String [] datelist;

    /**
     * 签到表
     */
    private String signindept;					//部门
    private String signinname;					//姓名
    /**
     * 考试表
     */
    private String scoredept;					//部门
    private String scorename;					//姓名
    private String score;					    //得分
    private String scoreid;					    //得分id
    /**
     * 评估表
     */
    private String item1;					//评估得分1
    private String item2;					//评估得分2
    private String item3;					//评估得分3
    private String item4;					//评估得分4
    private String item5;					//评估得分5
    private String item6;					//评估得分6
    private String item7;					//评估得分7
    private String item8;					//得分小计1+2
    private String item9;					//得分小计3+4+5+6
    private String item10;				//得分小计1+2+3+4+5+6
    private String item11;					//评估人人数
}
