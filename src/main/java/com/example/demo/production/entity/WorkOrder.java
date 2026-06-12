package com.example.demo.production.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("SC_WORK_ORDER")
public class WorkOrder {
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
         * 产品ID
         */
        private String productId;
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
        private String  orderState;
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
}

