package com.example.demo.production.model;

import lombok.Data;
import java.util.Date;

@Data
public class ManuNXinfosModel {
    private String id;
    /**
     * 内协申请单号
     */
    private String nxnum;
    /**
     * 工序序号
     */
    private String gxseq;
    /**
     * 工序名称
     */
    private String gxname;
    /**
     * 生产订单编号
     */
    private String smnum;
    /**
     * 派工任务ID
     */
    private String smpid;
    /**
     * 现工作中心编码
     */
    private String nxwcnum;
    /**
     * 现工作中心名称
     */
    private String nxwcname;
    /**
     * 现设备编码
     */
    private String nxdevnum;
    /**
     * 现设备名称
     */
    private String nxdevname;
    /**
     * 原部门编码
     */
    private String deptnum;
    /**
     * 原部门名称
     */
    private String deptname;
    /**
     * 原工作中心编码
     */
    private String wcnum;
    /**
     * 原工作中心名称
     */
    private String wcname;
    /**
     * 原设备编码
     */
    private String devnum;
    /**
     * 原设备名称
     */
    private String devname;
    /**
     * 计划开始时间
     */
    private Date planstime;
    /**
     * 计划结束时间
     */
    private Date planetime;
    /**
     * 数量
     */
    private double qty;
    /**
     * 检验组
     */
    private String checkgroup;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 项目编号
     */
    private String projectno;
    /**
     * 生产订单号
     */
    private String scnum;
    /**
     * 零件编号
     */
    private String arudm;
    /**
     * 重量
     */
    private double weights;
    /**
     * 二级部套编码
     */
    private String partnum;
    /**
     * 工序编码
     */
    private String gxnum;
    /**
     * 工时（定额）
     */
    private double workhour;
}
