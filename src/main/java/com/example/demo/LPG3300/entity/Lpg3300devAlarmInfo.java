package com.example.demo.LPG3300.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
 * 
 * @TableName LPG3300DEV_ALARM_INFO
 */
@TableName(value ="LPG3300DEV_ALARM_INFO")
@Data
public class Lpg3300devAlarmInfo implements Serializable {
    /**
     * 发生报警的报警模型下的报警id
     */
    @TableId
    private String alarmId;

    /**
     * 设备ID
     */
    private String devId;

    /**
     * 设备模型ID
     */
    private String devModelId;

    /**
     * 报警信息：true表示正在发生报警,false表示报警已经消除
     */
    private String alarming;

    /**
     * 报警开始时间
     */
    private Long startedTs;

    /**
     * 报警结束时间
     */
    private Long endedTs;

    /**
     * 值为single,multi和fault,分别表示单点报警,综合报警和故障报警
     */
    private String alarmCa;

    /**
     * 报警处理的状态,其值为processed,processing,auto_processed,unprocessed和cloud_processed,分别表示已手工处理,正在处理中,已自动处理,未处理和云端更新模型而导致的中断性处理
     */
    private String state;

    /**
     * 报警已经发生的次数
     */
    private Long occurred;

    /**
     * 用户设置产生报警时的时间间隔
     */
    private Long customInterval;

    /**
     * 发生报警的报警模型id
     */
    private String alarmModelId;

    /**
     * 报警时数据值
     */
    private String devData;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}