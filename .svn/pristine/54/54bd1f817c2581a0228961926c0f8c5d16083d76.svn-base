package com.example.demo.cargoDataAnalysis.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("DEV_ALARM_INFO")//数据表模型
public class CargoAlarmInfo {

    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 设备编号
     */
    private String equiId;

    /**
     * 设备状态
     */
    private String mStatus;

    /**
     * 状态开始时间
     */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date statusStartTime;

    /**
     * 状态结束时间
     */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date statusEndTime;

    /**
     * 状态持续时间
     */
    private String duration;

    //创建人
    private String createdBy;

    //创建时间
    private Date createdTime;

    //更新人
    private String updatedBy;

    //更新时间
    private Date updatedTime;
}
