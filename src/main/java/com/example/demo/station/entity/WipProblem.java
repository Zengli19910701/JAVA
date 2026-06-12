package com.example.demo.station.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
@TableName("WIP_PROBLEM")
public class WipProblem {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.ID_WORKER_STR)
    private String id;

    private String groupId;

    private String groupName;

    private String workshopId;

    private String workshopName;

    private String codeNo;

    private String problemName;

    private Integer problemCategory;

    private Integer problemPriority;

    private String problemDescription;

    private String improvementOpinion;

    private String reporterId;

    private String reporterName;

    @JsonFormat(pattern ="yyyy-MM-dd HH:mm")
    private Date reportTime;

    private Integer closeFlag;

    private String treatmentOpinion;

    private String handlerId;

    private String handlerName;

    @JsonFormat(pattern ="yyyy-MM-dd HH:mm")
    private Date handleTime;

    private String taskId;

    private String flowCode;

    private String nodeName;

    private Integer secretLevel;

    private String bmName;
}
