package com.example.demo.station.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("WIP_TASK_END")
public class WipTaskEnd {
    private static final long serialVersionUID=1L;

    @TableId(type = IdType.ID_WORKER_STR)
    private String id;

    private String taskId;

    private Date endTime;

    private Integer closeFlag;

    private String endUser;
}
