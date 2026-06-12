package com.example.demo.production.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("PROCCHECK")
public class ProcCheck {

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
    private String deptname;

    /**
     * 生产订单号
     */
    private String prodnumber;

    /**
     * 生产批号
     */
    private String batchnumber;

    /**
     * 行号
     */
    private String linenumber;

    /**
     * 来源订单号
     */
    private String resonumber;

    /**
     * 派工单号
     */
    private String disporder;

    /**
     * 派工数量
     */
    private String dispnumber;

    /**
     * 工序号
     */
    private String procnumber;

    /**
     * 是否关键工序
     */
    private String iskeyprocess;

    /**
     * 工序名称
     */
    private String procname;

    /**
     * 检验记录
     */
    private String checkrecord;

    /**
     * 专检记录
     */
    private String speccheckrecord;

    /**
     * 自检结果
     */
    private String checkresult;

    /**
     * 专检结果
     */
    private String speccheckresult;

    /**
     * 自检备注
     */
    private String zjremarks;

    /**
     * 专检备注
     */
    private String specremarks;

    /**
     * 自检人
     */
    private String zjman;

    /**
     * 自检时间
     */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date zjtime;

    /**
     * 专检人
     */
    private String specman;

    /**
     * 自检时间
     */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date spectime;

    /**
     * 检验类型
     */
    private String checktype;



}
