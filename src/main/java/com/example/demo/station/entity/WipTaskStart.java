package com.example.demo.station.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("WIP_TASK_START")
public class WipTaskStart {
    private static final long serialVersionUID=1L;

    @TableId(type = IdType.ID_WORKER_STR)
    private String ID;

    private String TASK_ID;

    private Date START_TIME;

    private Integer CLOSE_FLAG;

    private String START_USER_ID;
}
