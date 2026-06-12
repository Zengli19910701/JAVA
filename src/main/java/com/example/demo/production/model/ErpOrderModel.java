package com.example.demo.production.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
public class ErpOrderModel {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 订单编号
     */
    private String orderNo;
    /**
     * 订单数量
     */
    private Integer qty;
    /**
     * 销售订单编码
     */
    private String soCode;
    /**
     * 开始时间
     */
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date planStartTime;
    /**
     * 结束时间
     */
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date planEndTime;
    /**
     * 订单状态
     */
    private String state;
    /**
     * 订单来源标识
     */
    private Integer originFlag;
    /**
     * 隐藏标识
     */
    private Integer hideFlag;
    /**
     * 备注
     */
    private String remark;
    /**
     * 存货ID
     */
    private String inventoryId;
    /**
     * 实际结束时间
     */
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date actualStartTime;
    /**
     * 实际结束时间
     */
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date actualEndTime;
    /**
     * 创建人ID
     */
    private String createUserId;
    /**
     * 创建人
     */
    private String createUserName;
    /**
     * 创建时间
     */
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date createTime;
    /**
     * 工艺版本ID
     */
    private String tecVersionId;
    /**
     * 剩余的未拆单数量
     */
    private Integer remainQty;
    /**
     * 采购时间
     */
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date purchaseTime;
    /**
     * 项目代码/项目编码
     */
    private String projectCode;
    /**
     * 班组ID
     */
    private String teamId;
    /**
     * 合同额
     */
    private Float contractPrice;

    //订单的 产品编号
    private String versionId;
    //订单的 产品编号
    private String inventoryNo;
    //订单的 产品名称
    private String inventoryName;
    //订单 绑定的工艺版本号
    private String versionNo;

    private String progress;
}

