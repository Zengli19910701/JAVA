package com.example.demo.LPG3300.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
 * 
 * @TableName LPG3300DEV_OPS_PLAN
 */
@TableName(value ="LPG3300DEV_OPS_PLAN")
@Data
public class Lpg3300devOpsPlan implements Serializable {
    /**
     * 维修id,在所有运维计划中唯一
     */
    @TableId
    private String repairId;

    /**
     * 计划ID
     */
    private String planId;

    /**
     * 所需维护的设备id
     */
    private String devId;

    /**
     * 电子运维计划处理的状态,其值有:processed,表示已运维;processing,表示正在运维中;unprocessed,表示没进行运维;unknown,表示运维状态未知
     */
    private String state;

    /**
     * 运维计划的类型,其值有:weekly,表示周计划;monthly,表示月计划;temporarily表示临时计划
     */
    private String planType;

    /**
     * 运维计划的类别,其值有:FaultAlarm,故障报警的类别;FaultDetermination,表示故障判定的类别;Manual,表示手动的类别
     */
    private String planCa;

    /**
     * 字符串类型,表示设备的故障模式,如果plan_type!=temporarily且plan_ca!=fault_alarm时可能为空
     */
    private String faultMode;

    /**
     * 电子手册id
     */
    private String ehandbookId;

    /**
     * 创建此运维计划的时间戳
     */
    private Long ts;

    /**
     * 此运维计划的计划开始的时间戳
     */
    private Long startingTs;

    /**
     * 运维计划的计划结束的时间戳
     */
    private Long endingTs;

    /**
     * 运维计划的发起者
     */
    private String initiator;

    /**
     * 运维计划的责任人
     */
    private String personInCharge;

    /**
     * 运维计划的审核人
     */
    private String auditor;

    /**
     * 运维计划的批准人
     */
    private String authorizer;

    /**
     * 运维计划对应任务的类型,此字段待定
     */
    private String taskType;

    /**
     * 运维计划是否需要定期提醒
     */
    private String reminded;

    /**
     * 如果reminded字段为true,则非0,无符号整形,表示定期提醒此运维计划的时间间隔
     */
    private Long interval;

    /**
     * 描述此运维计划
     */
    private String description;

    /**
     * 运维计划的具体内容,数组类型,表示运维计划的具体内容,数组中的每一条元素在船端APP中显示成每一行;由计划提出者或操作者填写;
     */
    private String jobContents;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}