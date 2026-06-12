package com.example.demo.cargoDataAnalysis.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
public class CargoStatusModel {//数据键值对模型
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
    private Date statusStartTime;

    /**
     * 状态结束时间
     */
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
