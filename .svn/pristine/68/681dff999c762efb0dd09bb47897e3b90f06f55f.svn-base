package com.example.demo.afterservice.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.example.demo.afterservice.entity.PlanStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.util.Date;

@Data
public class PlanModel {
    /**
     * 主键,任务id
     */
    @Id
    @TableId(type = IdType.UUID)
    private Long planId;			//ID
    private String planNum;			//服务计划编号，根据年份+服务类型+流水号（3位）自动生成
    private String area;					//区域城市
    private Long areacityId;
    private String address;						//具体地点
    private String originalProject;				//原工号
    private String serviceProject;				//服务工号
    private Long servicetypeId;			//服务类型
    private String workContent;					//工作内容
    private Date planDate;						//计划时间
    private Integer planCycle;					//计划周期，整数
    private Integer userCount;					//需要人数，整数
    private Long userId;							//管理员
    @Enumerated(EnumType.STRING)
    private PlanStatus planStatus;				//计划状态
    private String planStatusName;				//计划状态
    private String remark;				//备注
    private long createId;
    private Long updateId;
    private Date createTime;
    private String userName;
    private String areaName;
    private String serviceTypeName;

    /**
     * 日期范围
     */
    private String [] datelist;
    private String endtime;//完成时间
}
