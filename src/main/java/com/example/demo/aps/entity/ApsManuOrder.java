package com.example.demo.aps.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

//生产订单批次信息
@Data
@TableName("APS_WS_MANUBATCHS")
public class ApsManuOrder {
    /**
     * 批次ID 主键-zm
     */
    @Id
    @TableId(type = IdType.UUID)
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
     * 单号描述,拆单前源单号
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
     * APS排程属性
     */

    /**
     * 排程开始时间
     */
    private Date scheduleBeginTime;
    /**
     * 排程结束时间
     */
    private Date scheduleEndTime;
    /**
     * 优先级
     */
    private int Priorita;
    /**
     * 加权优先级
     */
    private int weightPriorita;
    /**
     * 当前工序
     */
    private String currentProcess;

    /**
     * 上道工序完成时间
     */
    private String prevProceFinishTime;
    /**
     * 下道工序完成时间
     */
    private String nextProceFinishTime;
    /**
     * 生产订单排程状态标识 05/未分派，10/待分派，15/已分派
     */
    private String  scheduleOrderStatus;
    /**
     * 上级订单
     */
    private String  parentOrder;
    /**
     * 下级订单
     */
    private String  subordinateOrder;
    /**
     * 首序
     */
    private String  firstProcess;
    /**
     * 末序
     */
    private String  endProcess;
    /**
     * 锁定标识
     */
    private int isLocked;
    /**
     * 主零标识
     */
    private int mainPart;
    /**
     * 项目名称
     */
    private String projectNum;
    /**
     * 项目交货期
     */
    private Date projectDeliverDate;

}
