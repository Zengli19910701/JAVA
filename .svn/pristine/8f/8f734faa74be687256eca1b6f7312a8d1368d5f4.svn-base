package com.example.demo.safaproduction.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
public class yhdModel {
    /**
     * 主键,任务id
     */
    @Id
    @TableId(type = IdType.UUID)
    private Integer id;

    /**
     * 隐患点id
     */
    private Integer yhId;

    /**
     * 隐患点描述
     */
    private String yhdms;

    /**
     * 发生部位
     */
    private String fsbw;

    /**
     * 隐患点类型
     */
    private String yhdlx;

    /**
     * 整改责任部门
     */
    private String zrbm;

    /**
     * 责任部门领导
     */
    private String zrld;

    /**
     * 整改责任人
     */
    private String zrr;

    /**
     * 整改措施
     */
    private String zgcs;

    /**
     * 发生时间
     */
    private Date fssj;

    /**
     * 整改完成时间
     */
    private Date zgwcsj;

    /**
     * 状态
     */
    private String status;

    /**
     * 上传人ID
     */
    private String scrId;

    /**
     * 整改结果
     */
    private String zgjg;

    /**
     * 发起人ID
     */
    private Long fqrId;
    /**
     * 发起人
     */
    private String fqr;

    /**
     * 整改责任人ID
     */
    private Long zrrId;

    /**
     * 安环处安全员ID
     */
    private String qrrId;

    /**
     * 责任部门领导ID
     */
    private Long zrbmldId;

    /**
     * 整改状态
     */
    private String zgzt;

    /**
     * 确认时间
     */
    private Date qrsj;

    /**
     * 不符合项
     */
    private String bfhx;

    /**
     * 照片数量
     */
    private Long zpsl;

    /**
     * 是否分发到公司领导督办
     */
    private String isdb;

    /**
     * 所属部门id
     */
    private Long deptId;
    private String dept;//所属部门
//    private Deptment deptment;//所属部门

    /**
     * 隐患点分类id
     */
    private Long yhflId;
    private String yhfl;//隐患点分类
//    private Yhfl yhfl;//隐患点分类

    /**
     * 安环处安全员1ID
     */
    private Long qrr1Id;

    /**
     * 实际整改完成时间
     */
    private Date sjwcsj;

    /**
     * 隐患照片1
     */
    private String yhzp1;
    /**
     * 隐患照片2
     */
    private String yhzp2;
    /**
     * 隐患照片3
     */
    private String yhzp3;
    /**
     * 整改照片1
     */
    private String zgzp1;
    /**
     * 整改照片2
     */
    private String zgzp2;
    /**
     * 整改照片3
     */
    private String zgzp3;

    /**
     * 日期范围
     */
    private String [] datelist;
}
