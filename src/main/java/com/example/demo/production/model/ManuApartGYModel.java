package com.example.demo.production.model;

import lombok.Data;

@Data
public class ManuApartGYModel {
    /**
     * 工序序号
     */
    private String sequence;
    /**
     * 工序编码
     */
    private String processnum;
    /**
     * 工序名称
     */
    private String processname;
    /**
     * 部门编码
     */
    private String deptnum;
    /**
     * 部门名称
     */
    private String deptname;
    /**
     * 工作中心编码
     */
    private String wcnum;
    /**
     * 工作中心名称
     */
    private String wcname;
    /**
     * 定额工时
     */
    private double degs;
    /**
     * 是否新增 默认0
     */
    private String isnew;
}
