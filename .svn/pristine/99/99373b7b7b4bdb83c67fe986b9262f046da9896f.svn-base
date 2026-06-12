package com.example.demo.production.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
@TableName("ERP_ORDER_OFFER")
public class Offer {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * jointId
         */
        private String jointId;
        /**
         * 供应商ID
         */
        @JsonIgnore
        private String supplierId;
        /**
         * 供应商名称
         */
        private String supplierName;
        /**
         * 报价
         */
        private Float price;
        /**
         * 单位
         */
        private String unit;
        /**
         * 供应商类型
         */
        private Integer type;
        /**
         * 排序号
         */
        private Integer sequence;
}

