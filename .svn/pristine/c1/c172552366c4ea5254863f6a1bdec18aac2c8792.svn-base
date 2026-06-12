package com.example.demo.station.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("WIP_TASK_RECEIVE_MATERIAL")
public class WipTaskReceiveMaterial {
    private static final long serialVersionUID=1L;

    @TableId(type = IdType.ID_WORKER_STR)
    private String id;

    private String taskId;

    private String materialId;

    private String materialBatchNo;

    private Float receiveQty;

    private String operatorId;

    private Date receiveDate;

    private String workOrderId;

    private String state;

    private Float requireQty;

    private Integer isReceive;

    private String scanCode;

    @TableField(exist = false)
    private String code;
    @TableField(exist = false)
    private String name;
}
