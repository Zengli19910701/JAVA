package com.example.demo.production.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;
import java.util.Date;

//生产订单批次信息
@Data
@TableName("WS_MANUBATCHS")
public class ManuOrder {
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
     * 顺序号 计划订单进行批次拆分的第几次
     */
    private int sx;

}
