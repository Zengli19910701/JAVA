package com.example.demo.production.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
public class MotorDetailModel {

    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 工艺编码
     */
    private String procRoutcode;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 班组名称
     */
    private String groupName;

    /**
     * 电机条码
     */
    private String motoBarcode;

    /**
     * 序列号
     */
    private String serialCode;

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
     * 来源订单号
     */
    private String resoNumber;

    /**
     * 客户名称
     */
    private String clientName;

    /**
     * 物料规格
     */
    private String mateSpec;

    /**
     * 技术要求
     */
    private String techRequest;

    /**
     * 技术图号
     */
    private String techPictNumb;

    /**
     * 电机规格
     */
    private String motoType;

    /**
     * 电机编码
     */
    private String motoCode;

    /**
     * 电机名称
     */
    private String motoName;

    /**
     * 入库标识
     */
    private String inStorageFlag;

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
