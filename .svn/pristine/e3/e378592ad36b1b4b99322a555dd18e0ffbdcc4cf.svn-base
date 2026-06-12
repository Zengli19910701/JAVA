package com.example.demo.production.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
public class ManufOrderDetailsListModel {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 生产订单号
         */
        private String prodNumber;
        /**
         * 部门名称
         */
        private String deptName;
        /**
         * 生产批号
         */
        private String batchNumber;
        /**
         * 行号
         */
        private String lineNumber;
        /**
         * 来源订单号
         */
        private String resoNumber;
        /**
         * 数量
         */
        private String ordeNumber;
        //物料规格
        private String mateSpec;
        //技术要求
        private String techRequest;
        //技术图号(白图)
        private String techPictNumb;
        //客户名称
        private String clientName;
        //需求交货期'
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date needDelitime;
        //合同交货期'
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date contDelitime;
        //实际交货期
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date actualDelitime;
        //物料编码
        private String mateCode;
        //物料名称
        private String mateName;
        //销售订单号
        private String sellNumber;
        //计划完工日期
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date preFiniDate;
        //未完成数量
        private String unfinishNumb;
        //流水线'
        private String asseLine;
        //计划属性
        private String planType;
        //订单状态
        private String orderState;
        //备注
        private String remarks;
        //制单人'
        private String createdBy;
        //创建时间
        private Date createdTime;
        //制单人'
        private String updateBy;
        //更新时间
        private Date UpdateTime;

}

