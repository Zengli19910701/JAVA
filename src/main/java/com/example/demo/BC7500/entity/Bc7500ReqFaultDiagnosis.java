package com.example.demo.BC7500.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

@TableName(value ="BC7500_REQ_FAULT_DIAGNOSIS")
@Data
public class Bc7500ReqFaultDiagnosis implements Serializable {
    /**
     * 请求ID
     */
    @TableId
    private String requestId;

    /**
     * 请求类型
     */
    private String requestType;

    /**
     * 产生请求时的时间戳
     */
    private Long ts;

    /**
     * 请求的超时时间
     */
    private Long timeout;

    /**
     * 设备ID
     */
    private String devId;

    /**
     * 设备属性ID
     */
    private String devModelId;

    /**
     * 设备类型
     */
    private String devType;

    /**
     * 产品型号
     */
    private String productModel;

    /**
     * 排查责任人id
     */
    private String personInChargeId;

    /**
     * 申请人id
     */
    private String applicantId;

    /**
     * 
     */
    private String description;

    /**
     * 1为处理；0为未处理
     */
    private Long modified;

    /**
     * 设备数据
     */
    private String devData;

    /**
     * 产生故障的现象
     */
    private String events;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}