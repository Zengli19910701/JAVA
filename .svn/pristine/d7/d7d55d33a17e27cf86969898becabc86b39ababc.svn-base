package com.example.demo.production.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("PRODPLAN")
public class ManufOrderDetails {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 生产订单号
         */
        private String prodnumber;
        /**
         * 部门名称
         */
        private String deptname;
        /**
         * 班组名称
         */
        private String groupname;
        /**
         * 生产批号
         */
        private String batchnumber;
        /**
         * 行号
         */
        private String linenumber;
        /**
         * 来源订单号
         */
        private String resonumber;
        /**
         * 数量
         */
        private String ordenumber;
        //物料规格
        private String matespec;
        //技术要求
        private String techrequest;
        //技术图号(白图)
        private String techpictnumb;
        //客户名称
        private String clientname;
        //需求交货期'
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date needdelitime;
        //合同交货期'
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date contdelitime;
        //实际交货期
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date actualdelitime;
        //物料编码
        private String matecode;
        //物料名称
        private String matename;
        //销售订单号
        private String sellnumber;
        //计划完工日期
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date prefinidate;
        //未完成数量
        private String unfinishnumb;
        //流水线'
        private String asseline;
        //计划属性
        private String plantype;
        //订单状态
        private String orderstate;
        //备注
        private String remarks;
        //制单人'
        private String createdby;
        //创建时间
        private Date createdtime;
        //制单人'
        private String updateby;
        //更新时间
        private Date updatetime;
//        /**
//         * 入库单ID
//         */
//        private String instorageId;
//        /**
//         * 存货ID
//         */
//        private String inventoryId;
//        /**
//         * 批次编号
//         */
//        private String batchNo;
//        /**
//         * 数量
//         */
//        private Integer quantity;
//        /**
//         * 存储位置编码
//         */
//        private String locationCode;
//        /**
//         * 创建人ID
//         */
//        private String createUserId;
//        /**
//         * 创建人
//         */
//        private String createUserName;
//        /**
//         * 创建时间
//         */
//        private Date createTime;
//        /**
//         * 备注
//         */
//        private String remarks;
//        /**
//         * 存货的编码（单件编码/批量编码）
//         */
//        private String storageCode;
//        /**
//         * 隐藏标识
//         */
//        private String hideFlag;
//        /**
//         * 提交人ID
//         */
//        private String submitUserId;
//        /**
//         * 提交人
//         */
//        private String submitUserName;
//        /**
//         * 提交时间
//         */
//        private Date submitTime;
//
//        private String orderNo;
//
//        private String flowCode;
//        private String opinion;
//        private String flowCodeId;
}

