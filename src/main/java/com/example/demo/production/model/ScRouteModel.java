package com.example.demo.production.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
public class ScRouteModel {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 工作订单ID
     */
    private String workOrderId;
    /**
     * 工艺路线ID
     */
    private String tecRouteId;
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date planStartTime;
    /**
     * 计划结束时间
     */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date planEndTime;
    /**
     * 实际开始时间
     */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date actualStartTime;
    /**
     * 实际结束时间
     */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date actualEndTime;
    /**
     * 隐藏标识
     */
    private Integer hideFlag;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 订单ID
     */
    private String erpOrderId;

    private Integer ratedHour;


    //排序号
    private Integer sequence;

    // 工序编号
    private String processNo;
    // 工序名称
    private String processName;
    // 工序内容
    private String processContent;
    // 工序周期
    private Integer processCycle;
    // 工序周期
    private Integer productionMode;

    //车间名称
    private String workshopName;
    //工段名称
    private String sectionName;

    private String state;

    private String taskState;

    private String taskNo;

    private String inspectionResult;

}

