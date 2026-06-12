package com.example.demo.production.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.NonNull;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
public class WorkOrderModel {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 订单编号
         */
        private String orderNo;
        /**
         * 数量
         */
        private Integer qty;
        /**
         * ERP_ORDER_ID
         */
        private String erpOrderId;
        /**
         * 计划开始时间
         */
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date planStartTime;
        /**
         * 计划结束时间
         */
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date planEndTime;
        /**
         * 实际开始时间
         */
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date actualStartTime;
        /**
         * 数量
         */
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date actualEndTime;
        /**
         * 订单状态
         */
        private String orderState;
        /**
         * 隐藏标识
         */
        private String hideFlag;
        /**
         * 创建人ID
         */
        private String createUserId;
        /**
         * 创建人
         */
        private String createUserName;
        /**
         * 创建时间
         */
        private Date createTime;
        /**
         * 备注
         */
        private String remark;
        /**
         * 任务状态
         */
        private String taskState;

        //erp订单编码
        private String erpOrderNo;
        //订单的 产品编号
        private String inventoryNo;
        //订单的 产品名称
        private String inventoryName;

        private Float progress;

}

