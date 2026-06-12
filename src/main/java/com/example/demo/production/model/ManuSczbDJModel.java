package com.example.demo.production.model;

import lombok.Data;
import java.util.Date;

@Data
public class ManuSczbDJModel {
    private String id;
    /**
     * 生产订单号
     */
    private String scnum;
    /**
     * 单件编号
     */
    private String singlenum;
    /**
     * 批次号
     */
    private String smnum;
    /**
     * 转运人
     */
    private String moveman;
    /**
     * 创建时间
     */
    private Date createtime;
    /**
     * 单件Id
     */
    private String singleid;
    /**
     * 零件号
     */
    private String orderno;
    /**
     * 库位
     */
    private String kw;
    /**
     * 是否扫码
     */
    private String ischeck;
    /**
     * 配送状态
     */
    private String pssta;
    /**
     * 派工单Id，关联WS_ORDERJOBS
     */
    private String laId;
    /**
     * 物料编码/零件图号
     */
    private String mNo;
    /**
     * 物料名称/零件名称
     */
    private String mName;
}
