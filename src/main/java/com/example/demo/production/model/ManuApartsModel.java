package com.example.demo.production.model;

import lombok.Data;
import java.util.Date;

@Data
public class ManuApartsModel {
    /**
     * 零件编码
     */
    private String arudm;
    /**
     * 零件名称
     */
    private String ardesart;
    /**
     * 零件图号
     */
    private String arcodice;
    /**
     * 主承制部门编码
     */
    private String deptno;
    /**
     * 主承制部门名称
     */
    private String deptname;
    /**
     * 零件数量
     */
    private Integer qty;
    /**
     * 是否新增 默认0
     */
    private String isnew;
    /**
     * 交货期
     */
    private Date codtconfprv;
    /**
     * 批次号
     */
    private String olcodice;
}
