package com.example.demo.production.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;
import java.util.Date;

@Data
public class ProdMissionModel {

    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 工艺编码
     */
    private String procroutCode;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 班组名称
     */
    private String groupName;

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
     * 派工数量
     */
    private String dispNumber;

    /**
     * 工序号
     */
    private String procnumber;

    /**
     * 是否关键工序
     */
    private String iskeyProcess;

    /**
     * 是否需要备料
     */
    private String isneedMaterials;

    /**
     * 是否最后一道序
     */
    private String islastProcess;

    /**
     * 工序名称
     */
    private String procName;

    /**
     * 任务状态
     */
    private String missState;

    /**
     * 物料编码
     */
    private String mateCode;

    /**
     * 物料名称
     */
    private String mateName;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 派工人
     */
    private String dispMan;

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



}
