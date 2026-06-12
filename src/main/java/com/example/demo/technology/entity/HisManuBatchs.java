package com.example.demo.technology.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import javax.persistence.Id;
import java.time.LocalDateTime;
import java.util.Date;

@Data
@TableName("HIS_MANUBATCHS")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class HisManuBatchs {
    /**
     * 工作订单
     */
    private String olcodice;

    /**
     * 订单信息ID
     */
    private String rcid;

    /**
     * 零件图号
     */
    private String arcodice;

    /**
     * 订单类型:1/正常订单，2/报废补投，3/丢失补料
     */
    private Integer tocodice;

    /**
     * 计划开始时间
     */
    private Date inprvdate;

    /**
     * 计划结束时间
     */
    private String fiprvdate;

    /**
     * 数量
     */
    private Integer olqta;

    /**
     * 工作订单描述(生产批号)
     */
    private String oldesodl;

    /**
     * 状态:05/未计划，10/已计划，15/进行中，20/正在检验，25/完工，30/已入库
     */
    private String olstatus;

    /**
     * 实际开始时间
     */
    private Date factstart;

    /**
     * 实际结束时间
     */
    private Date factend;

    /**
     * 当前工序
     */
    private String currentop;

    /**
     * 当前工序工人
     */
    private String currentman;

    /**
     * 合格数量
     */
    private Integer goodqty;

    /**
     * 报废数量
     */
    private Integer badqty;

    /**
     * 暂停状态:0/不暂停，1/暂停
     */
    private String olstopstatus;

    /**
     * 停工专用标识:0/正常，1/停工
     */
    private String lockoutflag;

    /**
     * 炉批号
     */
    private String batchno;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createdate;

    /**
     * 注释
     */
    private String olnote;

    /**
     * 修改类型
     */
    private String edittype;

    /**
     * 零件图号（旧）
     */
    private String oldarcodice;

    /**
     * 计划开始时间（旧）
     */
    private Date oldinprvdate;

    /**
     * 计划结束时间（旧）
     */
    private Date oldfiprvdate;

}