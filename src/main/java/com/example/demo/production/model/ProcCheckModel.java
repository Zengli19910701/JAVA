package com.example.demo.production.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
public class ProcCheckModel {

    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 工序id
     */
    private String processid;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 生产订单号
     */
    private String prodNumber;

    /**
     * 生产批号
     */
    private String batchNumber;

    /**
     * 行号
     */
    private String lineNumber;

    /**
     * 来源订单号
     */
    private String resoNumber;

    /**
     * 派工单号
     */
    private String dispOrder;

    /**
     * 派工数量
     */
    private String dispNumber;

    /**
     * 工序号
     */
    private String procnumber;

    /**
     * 是否关键工序
     */
    private String iskeyProcess;

    /**
     * 工序名称
     */
    private String procName;

    /**
     * 检验记录
     */
    private String checkRecord;

    /**
     * 专检记录
     */
    private String speccheckRecord;

    /**
     * 自检结果
     */
    private String checkResult;

    /**
     * 专检结果
     */
    private String speccheckResult;

    /**
     * 自检备注
     */
    private String zjRemarks;

    /**
     * 专检备注
     */
    private String specRemarks;

    /**
     * 自检人
     */
    private String zjMan;

    /**
     * 自检时间
     */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date zjTime;

    /**
     * 专检人
     */
    private String specMan;

    /**
     * 自检时间
     */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date specTime;

    /**
     * 检验类型
     */
    private String checkType;



}
