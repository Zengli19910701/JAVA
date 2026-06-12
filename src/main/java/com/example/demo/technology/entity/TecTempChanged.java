package com.example.demo.technology.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import javax.persistence.Id;
import java.time.LocalDateTime;

@Data
@TableName("TEC_TEMPCHANGED")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TecTempChanged {
    
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 变更单号
     */
    private String changeformno;

    /**
     * 申请人
     */
    private String username;

    /**
     * 申请部门
     */
    private String sqdepm;

    /**
     * 工作流发起时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime applytime;
    /**
     * 派工单号
     */
    private String laid;

    /**
     * 批次号
     */
    private String olcodice;

    /**
     * 设备型号（旧）
     */
    private String oldmacodice;

    /**
     * 设备型号（新）
     */
    private String newmacodice;

    /**
     * 工作中心（旧）
     */
    private String oldopcodice;

    /**
     * 工作中心（新）
     */
    private String newopcodice;

    /**
     * 计划数量
     */
    private String lanumber;

    /**
     * 工序属性
     */
    private String cpattribute;

    /**
     * 是否关键工序
     */
    private String iskeycp;

    /**
     * 工序状态
     */
    private String  lastatus;
    /**
     * 工作中心是否变更
     */
    private String  gzzxchangeflag;

    /**
     * 工作流标识
     */
    private String flowcode;

    /**
     * 当前步骤名称
     */
    private String nodeName;

    /**
     * 密级
     */
    private Integer secretlevel;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createtime;

    /**
     * 创建人
     */
    private String createuser;

    /**
     * 生产工号
     */
    private String projectname;

    /**
     * 零件图号
     */
    private String arcodice;

    /**
     * 零件名称
     */
    private String ardesart;

    /**
     * BOM序号
     */
    private String bomorder;

    /**
     * 变更原因
     */
    private String changereason;

    /**
     * 变更内容
     */
    private String changecontent;

}