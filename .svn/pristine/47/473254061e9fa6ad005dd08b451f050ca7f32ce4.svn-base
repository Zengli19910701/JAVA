package com.example.demo.trainmanage.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
public class TrainerModel {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private long trainerId;				                        //培训人员ID
    private boolean examFlag;		                            //考试标识
    private Date examTime;			                            //考试时间
    private Date sigTime;		                                //签到时间
    private boolean signFlag;	                                //签到标识
    private long courseId;				                        //课程id
    private long trainuserId;		                  		    //人员id
    private Float totalLearningProgress;				        //总体学习进度，当所有课件学习完成，总体进度为1，课程学习完成
    private Long fileCount;					                    //课件数量
    private Long finishCount;			                        //学习完课件数量
    private boolean leaveFlag;					                //是否请假
    private Date leaveTime;					                    //请假时间
    private boolean finishAllCourseAttachment;			    	//是否学完所有课程附件
    private boolean isExtraStudent;		                        //额外加入学生
    private Date totalFinisheTime;					            //截止日期
    private String fingerPrint;				                    //推荐标识

    /**
     * 日期范围
     */
    private String [] datelist;

    /**
     * 人员
     */
    private String trainuserdept;					//部门
    private String trainusername;					//姓名

    /**
     * 课程
     */
    private String coursenum;					//课程编号
    private String coursename;					//课程名称
}