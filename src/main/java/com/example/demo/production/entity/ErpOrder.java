package com.example.demo.production.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("ERP_ORDER")
public class ErpOrder {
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
     * 来源标识（0。手动添加，1。erp导入）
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
     * 实际开始时间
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
     * 合同额
     */
    private Float contractPrice;
    /**
     * 班组ID
     */
    private String teamId;

}

