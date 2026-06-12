package com.example.demo.production.model;

import lombok.Data;
import java.util.Date;

@Data
public class ManuOrderModel {
    private String olId;

    /**
     * 批次号
     */
    private String olCodice;
    /**
     * 计划订单ID
     */
    private String rcId;
    /**
     * 零件图号
     */
    private String arCodice;
    /**
     * 订单类型
     */
    private String toCodice;
    /**
     * 计划开始时间
     */
    private Date olDtinprv;

    /**
     * 计划结束时间
     */
    private Date olDtfiprv;

    /**
     * 数量
     */
    private double olQta;
    /**
     * 单号描述
     */
    private String olDesodl;
    /**
     * 生产订单状态 05/未计划，10/已计划，15/进行中，20/正在检验，25/完工，30/已入库
     */
    private String olStatus;
    /**
     * 实际开始时间
     */
    private Date factStart;

    /**
     * 实际结束时间
     */
    private Date factEnd;
    /**
     * 当前工序
     */
    private String currentOp;
    /**
     * 当前工序人
     */
    private String currentMan;
    /**
     * 合格数量
     */
    private double goodQty;
    /**
     * 报废数量
     */
    private double badQty;
    /**
     * 暂停状态 0：不暂停，1：暂停
     */
    private int olStopStatus;
    /**
     * 停工专用标识
     */
    private int lockoutFlag;
    /**
     * 炉批号
     */
    private String batchno;

    /**
     * 创建时间
     */
    private Date createDate;
      /**
     * 注释
     */
    private String olNote;
    /**
     * 是否在用
     */
    private int isValue;

    /**
     * 工程编号
     */
    private String projectno;
    /**
     * 工程名称
     */
    private String projectname;
    /**
     * 工号交货期
     */
    private Date codtconfprv;
    /**
     * 生产订单号
     */
    private String scnum;
    /**
     * 节点ID
     */
    private String snodeid;
    /**
     * 二级部套编码
     */
    private String partnum;
    /**
     * 计术员
     */
    private String rounter;
    /**
     * 零件图号
     */
    private String  arcodice;
    /**
     *零件编码
     */
    private String arudm;
    /**
     *零部件名称
     */
    private String ardesart;

    /**
     * 物料属性
     */
    private String ctcodice;
    /**
     * BOM路径
     */
    private String bomurl;
    /**
     * 成本对象编码
     */
    private String objectcode;
    /**
     * 重量（净重）
     */
    private String weights;
    /**
     * 生产批次编号
     */
    private String lotno;
    /**
     * 船检钢印标识
     */
    private String boatcheck;
    /**
     * 主承制部门编号
     */
    private String deptno;
    /**
     * 主承制部门名称
     */
    private String deptname;
    /**
     * 装配工艺版本号
     */
    private String ciclicodice;
    /**
     * APS排产优先级
     */
    private String yxj;
    /**
     * BOM序号
     */
    private String bomorder;
    /**
     * 炉批号
     */
    private String pbatchno;
    /**
     * 关重属性
     */
    private String arweight;
    /**
     * BOM编码
     */
    private String bomnum;
    /**
     * 工艺路线编码
     */
    private String lanum;
    /**
     * 顺序号 计划订单进行批次拆分的第几次
     */
    private int sx;
}
