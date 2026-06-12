package com.example.demo.technology.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import javax.persistence.Id;
import java.time.LocalDateTime;

@Data
@TableName("HIS_PROCESSCHANGED")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class HisProcessChanged {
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

    /**
     * 工序号（旧）
     */
    private String oldwpseq;

    /**
     * 工艺路线编码
     */
    private String snodeid;

    /**
     * 工艺路线编码（旧）
     */
    private String oldsnodeid;

    /**
     * 工序编码
     */
    private String opcodice;

    /**
     * 工序编码（旧）
     */
    private String oldopcodice;

    /**
     * 工作中心编码
     */
    private String clcodice;

    /**
     * 工作中心编码（旧）
     */
    private String oldclcodice;

    /**
     * 是否关键工序
     */
    private String cpiskey;

    /**
     * 是否关键工序（旧）
     */
    private String oldcpiskey;

    /**
     * 工艺属性
     */
    private String cpattribute;

    /**
     * 工艺属性（旧）
     */
    private String oldcpattribute;

    /**
     * 定额工时
     */
    private Double cpratime;

    /**
     * 定额工时（旧）
     */
    private Double oldcpratime;

    /**
     * 协作属性
     */
    private String cpsynergic;

    /**
     * 协作属性（旧）
     */
    private String oldcpsynergic;

    /**
     * 主承制部门编码
     */
    private String departmentno;

    /**
     * 主承制部门编码（旧）
     */
    private String olddepartmentno;

    /**
     * 资料编号
     */
    private String datanum;

    /**
     * 资料编号（旧）
     */
    private String olddatanum;

    /**
     * 数控程序编号
     */
    private String nc;

    /**
     * 数控程序编号（旧）
     */
    private String oldnc;

}