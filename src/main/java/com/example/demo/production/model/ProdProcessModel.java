package com.example.demo.production.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
public class ProdProcessModel {

    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String ID;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 生产订单号
     */
    private String prodNumber;

    /**
     * 生产批号
     */
    private String batchNumber;

    /**
     * 行号
     */
    private String lineNumber;

    /**
     * 来源订单号
     */
    private String resoNumber;

    /**
     * 派工单号
     */
    private String dispOrder;

    /**
     * 派工人
     */
    private String dispMan;

    /**
     * 需求数量
     */
    private String ordeNumber;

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
     * 客户名称
     */
    private String clientName;


    /**
     * 出库数量
     */
    private String outNumber;

    /**
     * 派工数量
     */
    private String dispNumber;


    /**
     * 工序号
     */
    private String currProcnumber;

    /**
     * 工序名称
     */
    private String procName;

    /**
     * 任务状态
     */
    private String missState;

    /**
     * 需求交货期
     */
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date needDelitime;

    /**
     * 合同交货期
     */
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date contDelitime;

    /**
     * 实际交货期
     */
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date actualDelitime;

    /**
     * 物料编码
     */
    private String mateCode;

    /**
     * 物料名称
     */
    private String mateName;

    /**
     * 销售订单号
     */
    private String sellNumber;

    /**
     * 计划完工日期
     */
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date preFiniDate;

    /**
     * 未完成数量
     */
    private String unfinishNumb;

    /**
     * 流水线
     */
    private String asseLine;

    /**
     * 计划属性
     */
    private String planType;

    /**
     * 订单状态
     */
    private String orderState;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 制单人
     */
    private String createdBy;

    /**
     * 创建时间
     */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date dispTime;

    /**
     * 更新人
     */
    private String updateBy;

    /**
     * 更新时间
     */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    /**
     * 是否关键工序
     */
    private String iskeyProcess;

    /**
     * 是否需要专检
     */
    private String isneedCheck;

    /**
     * 是否需要备料
     */
    private String isneedMaterials;

    /**
     * 是否最后一道序
     */
    private String islastProcess;

    /**
     * 工序ID
     */
    private String processId;

    /**
     * 工艺路线id
     */
    private String routingId;

    /**
     * 生产订单子件id
     */
    private String modId;

    /**
     * 班组名称
     */
    private String groupName;


}
