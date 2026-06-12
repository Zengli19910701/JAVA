package com.example.demo.technology.model;

import lombok.Data;

@Data
public class RouteModel {
    private String id;
    /**
     * 工艺路线编码
     */
    private String routenum;
    /**
     * 工艺路线名称
     */
    private String routename;
    /**
     * 分类-10-设计，20-制造
     */
    private String categoryid;
    /**
     * 隐藏标识
     */
    private String hideflag;
    /**
     * 生产订单号
     */
    private String smno;
    /**
     * 备注
     */
    private String remark;
    /**
     * 项目名称
     */
    private String projectname;
    /**
     * 零件名称
     */
    private String ardesart;
    /**
     * 零件编码
     */
    private String arudm;
}
