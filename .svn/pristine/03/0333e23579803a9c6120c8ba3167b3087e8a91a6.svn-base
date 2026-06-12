package com.example.demo.safaproduction.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("spring_safeproduction.t_zm_wxddklist")
public class wxddk {
    /**
     * 主键,任务id
     */
    @Id
    @TableId(type = IdType.UUID)
    private Long id;
    private Long wxdId;                //危险点id
    private String dd;                //危险源地点
    private String wxy;                //危险源描述

    private Long deptId;                //所属部门id
//    private Deptment deptment;        //所属部门id
    private String dept;            //所属部门名称
    private Long ahsaferId;        //安环处安全员id
    private String ahsafer;            //安环处安全员名称
    private Long saferId;            //部门安全员id/责任人id
    private String safer;            //安全员名称
    private Long fgldId;            //分管领导id
    private String fgld;            //分管领导名称
    private Long zgldId;            //主管领导id
    private String zgld;            //主管领导名称
    private String dkzq;            //打卡周期
    private String xcqk;            //现场情况
    private String dkqk;            //打卡情况
    private Date dksj;                //打卡时间
    private String bz;                //备注
    private Long gsldId;            //公司领导id
    private String gsld;            //公司领导名称
    private Date sjdksj;            //实际打卡时间
    private Long qrrId;            //确认人id
    private String qrr;                //确认人名称
    private Date qrsj;                //确认时间

    private String bh;                //危险点编号
    private String wxdmc;            //危险点名称
    private String jzmj;            //建筑面积
    private String wxxlb;            //危险性类别
    private String wxddj;            //危险点等级
    private Date jdrq;                //建点日期
    private String jzwjg;            //建筑物结构
    private String nhdj;            //耐火等级
    private String dy;                //定员
    private String dl;                //定量
    private String wxpm;            //危险品名
    private String wxsl;            //危险数量
    private String wxtx;            //危险物特性及安全要求
    private String aqfh;            //安全防护装置情况
    private String xfss;            //消防设施情况
}
