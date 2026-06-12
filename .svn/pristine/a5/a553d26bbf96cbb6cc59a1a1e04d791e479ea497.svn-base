package com.example.demo.technology.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import javax.persistence.Id;
import java.time.LocalDateTime;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TecTempChanGxzbModel {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 父表ID
     */
    private String parentid;

    /**
     * 任务ID
     */
    private String laid;

    /**
     * 委外类型
     */
    private String entrusttype;

    /**
     * 工序号
     */
    private String wpseq;

    /**
     * 工序
     */
    private String operation;

    /**
     * 工序名称
     */
    private String oprationname;

    /**
     * 工序名称(新)
     */
    private String newoprationname;

    /**
     * 工作中心(新)
     */
    private String newworkcenter;

    /**
     * 工作中心（旧）
     */
    private String oldworkcenter;

    /**
     * 委外厂商
     */
    private String supplier;

    /**
     * 加工批量
     */
    private String processbatch;

    /**
     * 加工时间
     */
    private String machingtime;

    /**
     * 加工要求
     */
    private String processreq;

    /**
     * 技术专业
     */
    private String protechnology;

    /**
     * 工序组
     */
    private String operationgroupne;

    /**
     * 修改类型
     */
    private String edittype;

    /**
     * 当前工序状态
     */
    private String currentflag;

    /**
     * 创建人
     */
    private String createdBy;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdTime;

    /**
     * 更新人
     */
    private String updatedBy;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedTime;

}