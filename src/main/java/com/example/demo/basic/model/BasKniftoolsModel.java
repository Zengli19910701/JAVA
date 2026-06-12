package com.example.demo.basic.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
public class BasKniftoolsModel {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**物料编码*/
    private String materialNumber;

    /**工装名称*/
    private String maNumber;

    /**工作中心名称*/
    private String wcname;

    /**工具状态*/
    private String maStato;

    /**工具描述*/
    private String maDescription;

    /**是否关键件*/
    private String weigh;

    /**标准号*/
    private String drawno;

    /**是否消耗件*/
    private String isused;

    /**一级分类号*/
    private String num1Type;

    /**二级分类号*/
    private String num2Type;

    /**三级分类号*/
    private String num3Type;

    /**四级分类号*/
    private String num4Type;

    /**主参数1*/
    private String param1;

    /**主参数2*/
    private String param2;

    /**主参数3*/
    private String param3;

    /**数量*/
    private String wlToolSl;

    /**单位*/
    private String wlToolDw;

    /**零件图号*/
    private String wlToolLjth;

    /**型号*/
    private String wlToolXh;

    /**材料*/
    private String wlToolCl;

    /**规格*/
    private String wlToolGg;

    /**品牌*/
    private String wlToolDept;

    /**供货商*/
    private String fsupplier;

    /**库位*/
    private String psName;

    /**创建时间*/
    private Date creatime;

    /**领用标识*/
    private int lingyongFlag;

//    ST_MATERIALQCODE(物料条码信息)
    /**创建人*/
    private String createman;
    /**ERP编码*/
    private String erpCode;
    /**工号名称*/
    private String coDescom;
    /**部门编码*/
    private String dept;

}
