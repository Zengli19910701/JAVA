package com.example.demo.production.model;

import lombok.Data;

import java.util.Date;

@Data
public class ManuWXModel {
    private String id;
    /**
     * 申请单号
     */
    private String wxnum;
    /**
     * 申请部门编码
     */
    private String deptcode;
    /**
     * 申请部门名称
     */
    private String deptname;
    /**
     * 申请人
     */
    private String creater;
    /**
     * 申请人姓名
     */
    private String creatername;
    /**
     * 申请时间
     */
    private Date createdate;
    /**
     * 协作部门编码
     */
    private String xzdeptcode;
    /**
     * 协作部门名称
     */
    private String xzdeptname;
    /**
     * 单据状态
     */
    private String status;
    /**
     * 审核人
     */
    private String auditer;
    /**
     * 审核人姓名
     */
    private String auditername;
    /**
     * 审核时间
     */
    private Date auditdate;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 流程状态
     */
    private String wlstatus;
}
