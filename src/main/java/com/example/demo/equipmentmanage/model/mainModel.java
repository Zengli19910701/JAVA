package com.example.demo.equipmentmanage.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
public class mainModel {
    /**
     * 主键,保养id
     */
    @Id
    @TableId(type = IdType.UUID)
    private Long maintaintaskId;

    private String deptName;            //部门名称
    private String assetNumber;            //固定资产编号
    private String assetName;            //固定资产名称
    private String assetClass;        //资产一级分类
    private String assettype;        //设备类别
    private String maintainType;        //保养类型
    private Date planBeginDate;        //保养开始时间
    private String taskStatus;        //保养情况

    /**
     * 日期范围
     */
    private String [] datelist;
}
