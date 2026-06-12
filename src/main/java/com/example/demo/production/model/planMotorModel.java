package com.example.demo.production.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
public class planMotorModel {

    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 工序ID
     */
    private String procId;

    /**
     * 工艺编码
     */
    private String procRoutcode;

    /**
     * 工序名称
     */
    private String procName;

    /**
     * 工序号
     */
    private String procnumber;

    /**
     * 顺序号
     */
    private String orderNumber;

    /**
     * 生产订单号
     */
    private String prodNumber;

    /**
     * 生产批号
     */
    private String batchNumber;

    /**
     * 电机规格
     */
    private String motoType;

    /**
     * 出库数量
     */
    private String outNumber;

    /**
     * 电机编码
     */
    private String motoCode;

    /**
     * 电机条码
     */
    private String motoBarcode;

    /**
     * 电机名称
     */
    private String motoName;

    /**
     * 备料名称
     */
    private String prepmateName;

    /**
     * 备料条码
     */
    private String prepmateCode;


    /**
     * 是否绑定
     */
    private String isBinding;

    /**
     * 制单人
     */
    private String createdBy;

    /**
     * 创建时间
     */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date createdTime;

    /**
     * 更新人
     */
    private String updateBy;

    /**
     * 更新时间
     */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

}
