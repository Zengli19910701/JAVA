package com.example.demo.production.model;

import lombok.Data;

import java.util.Date;

@Data
public class ProcessToolsModel {
    private String id;

    /**
     * 工序ID:关联SC_MANUPROCESSES的ID
     */
    private String smid;
    /**
     * 工具ID:关联BAS_KNIFTOOLS的ID
     */
    private String toolid;
    /**
     * 工具名称
     */
    private String toolname;
    /**
     * 工具型号
     */
    private String toolxh;
    /**
     * 工具规格
     */
    private String toolgg;
    /**
     * 工具品牌
     */
    private String toolpp;
    /**
     * 工具图号
     */
    private String toolth;
    /**
     * 数量
     */
    private int qty;
    /**
     * ERP条码
     */
    private String erpcode;
    /**
     * 配送人
     */
    private String mover;
    /**
     * 配送时间
     */
    private Date movetime;
    /**
     * 状态 :0:保存/1:提交/2:审核/3:关闭
     */
    private String status;
    /**
     * 确认人
     */
    private String confirmer;
    /**
     * 确认时间
     */
    private Date confirmtime;
    /**
     * 类型 :0:工艺/1:手工新增
     */
    private String type;
    /**
     * 创建人
     */
    private String creater;
    /**
     * 创建时间
     */
    private Date createtime;
    /**
     * 备注
     */
    private String remarks;

}
