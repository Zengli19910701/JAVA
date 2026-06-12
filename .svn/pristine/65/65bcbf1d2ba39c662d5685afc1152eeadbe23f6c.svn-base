package com.example.demo.afterservice.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
public class PlanLogModel {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private long logId;			             //ID
    private Date finishDate;			     //预计完工时间
    private String logContent;				//日志内容
    private String remark;					//备注
    private Date reportDate;				//填报日期
    private Long userId;				    //填报人
    private Long planId;			        //

    /**
     * 填报时间
     */
    private String [] datelist;
    private String areaName;				//大区
    private String reporterName;			//填报人姓名
    private String userNumber;				//填报人工号
    private String reporterDeptName;		//部门
    private String serviceTypeName;		//服务类型
    private String originalProject;		//原工号
    private String serviceProject;		//服务工号
    private String planNum;		//计划编号
    private String planStatus;		//状态
    /**
     * 完工
     */
    private String [] datelist1;


}
