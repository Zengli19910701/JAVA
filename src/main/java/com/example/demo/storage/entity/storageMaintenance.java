package com.example.demo.storage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

//库位
@Data
@TableName("ST_LOCATORCONFIG")
public class storageMaintenance {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 库房类型编码 1/材料库，2/成品/配套库，4/道具工装，5/设备备件库，6/半成品库，7/废品库，8/售后备件装
     */
    private String whId;
    /**
     * 库位编码
     */
    private String psName;
    /**
     * 创建时间
     */
    private Date createDate;
    /**
     * 最大存放数量/批次 默认9999
     */
    private Float maxQty;
    /**
     * 库位名称
     */
    private String psDesc;
    /**
     * 所属库房
     */
    private String psNote;
    /**
     * 部门编码
     */
    private String department;
    /**
     * 部门名称
     */
    private String deptname;
    /**
     * 库位类别 1普通，0机床
     */
    private String kType;/**
     * 创建人
     */
    private String createman;
    /**
     * AGV位置
     */
    private String agvLocation;


}

