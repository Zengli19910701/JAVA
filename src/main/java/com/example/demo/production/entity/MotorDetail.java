package com.example.demo.production.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("MOTORDETAIL")
public class MotorDetail {

    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 工艺编码
     */
    private String procroutcode;

    /**
     * 部门名称
     */
    private String deptname;

    /**
     * 班组名称
     */
    private String groupname;

    /**
     * 电机条码
     */
    private String motobarcode;

    /**
     * 序列号
     */
    private String serialcode;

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
     * 来源订单号
     */
    private String resonumber;

    /**
     * 客户名称
     */
    private String clientname;

    /**
     * 物料规格
     */
    private String matespec;

    /**
     * 技术要求
     */
    private String techrequest;

    /**
     * 技术图号
     */
    private String techpictnumb;

    /**
     * 电机规格
     */
    private String mototype;

    /**
     * 电机编码
     */
    private String motocode;

    /**
     * 电机名称
     */
    private String motoname;

    /**
     * 入库标识
     */
    private String instorageflag;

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
