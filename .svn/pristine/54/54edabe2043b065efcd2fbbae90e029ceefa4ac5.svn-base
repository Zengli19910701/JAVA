package com.example.demo.trainmanage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("spring_trainmanage.t_courseuserstate")
public class Courseuserstate {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private long stateId;				//课程学习情况ID
    private Long trainerId;
    private Long fileId;						//学习资料		情况表-资料，多对一，多个学员学习相同的资料
    private Float learningProgress;				//学习进度，为0-1之间的数字，若为1，表示资料学习完成
    private Float learnDuration;					//已学习时长
    private Boolean studyFinishFlag;			//学习完成标识
    private Date studyFinishTime;				//学习完成时间
}
