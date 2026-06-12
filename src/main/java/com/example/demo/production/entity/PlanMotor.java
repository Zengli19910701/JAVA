package com.example.demo.production.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("PLANMOTOR")
public class PlanMotor {

    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 工序ID
     */
    private String procid;

    /**
     * 工艺编码
     */
    private String procroutcode;

    /**
     * 工序名称
     */
    private String procname;

    /**
     * 工序号
     */
    private String procnumber;

    /**
     * 顺序号
     */
    private String ordernumber;

    /**
     * 生产订单号
     */
    private String prodnumber;

    /**
     * 生产批号
     */
    private String batchnumber;

    /**
     * 电机规格
     */
    private String mototype;

    /**
     * 出库数量
     */
    private String outnumber;

    /**
     * 电机编码
     */
    private String motocode;

    /**
     * 电机条码
     */
    private String motobarcode;

    /**
     * 电机名称
     */
    private String motoname;

    /**
     * 备料名称
     */
    private String prepmatename;

    /**
     * 备料条码
     */
    private String prepmatecode;


    /**
     * 是否绑定
     */
    private String isbinding;

    /**
     * 制单人
     */
    private String createdby;

    /**
     * 创建时间
     */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date createdtime;

    /**
     * 更新人
     */
    private String updateby;

    /**
     * 更新时间
     */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date updatetime;

}
