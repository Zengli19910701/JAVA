package com.example.demo.technology.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * @Description: 生产Bom管理    BIZ_ERP_ORDER
 * @Author: jeecg-boot
 * @Date:   2020-02-11
 * @Version: V1.0
 */
@Data
@TableName("biz_erp_order")
public class BomManagement implements Serializable {
    private static final long serialVersionUID = 1L;
    
	/**
     * createTime
     **/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    private Date createTime;
	/**
     * createUser
     **/
    private String createUser;
	/**
     * id
     **/
	@TableId(type = IdType.ID_WORKER_STR)
    private String id;
	/**
     * 工作令号
     **/
    private String orderNo;
	/**
     * 产品数量
     **/
    private Integer qty;
	/**
     * 开始时间
     **/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    private Date startTime;
	/**
     * 结束时间
     **/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    private Date endTime;
	/**
     * 订单状态
     **/
    private String state;
	/**
     * 当前进度
     **/
    private String schedule;
	/**
     * moid
     **/
    private String moid;
	/**
     * hideflag
     **/
    private String hideflag;
	/**
     * socode
     **/
    private String socode;
	/**
     * iserp
     **/
    private String iserp;
	/**
     * bomstate
     **/
    private String bomstate;
	/**
     * routestate
     **/
    private String routestate;
	/**
     * planstate
     **/
    private String planstate;
	/**
     * inspectionstate
     **/
    private String inspectionstate;
}
