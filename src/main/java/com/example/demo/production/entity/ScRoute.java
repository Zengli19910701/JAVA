package com.example.demo.production.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("SC_ROUTE")
public class ScRoute {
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
}

