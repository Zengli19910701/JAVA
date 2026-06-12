package com.example.demo.storage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("ST_AGVCALLED")
public class StAgvcalled {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 类型
     */
    private Integer type;
    /**
     * 库存明细表任务订单号
     */
    private String code;
    /**
     * 托盘条码
     */
    private String stockBarcode;
    /**
     * 起始位置
     */
    private String startPosition;
    /**
     * 目的位置
     */
    private String endPosition;
    /**
     * 仓库类型
     */
    private Integer whArea;
    /**
     * ERP条码
     */
    private String goodsCode;
    /**
     * 物料名称
     */
    private String goodsName;
    /**
     * 数量
     */
    private Float quantity;
    /**
     * 序号
     */
    private String serialNumber;
    /**
     * 状态
     */
    private Integer status;
    /**
     * 创建时间
     */
    private Date createDate;
    /**
     * 呼叫人
     */
    private String createUser;


}

