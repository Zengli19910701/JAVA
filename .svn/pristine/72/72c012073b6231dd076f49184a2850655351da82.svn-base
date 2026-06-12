package com.example.demo.storage.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
public class InStorageDetailModel {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        private String inStorageId;
        private String inStorageNo;
        private String inventoryId;
        private String orderNo;
        /**
         * 批次编号
         */
        private String batchNo;
        /**
         * 数量
         */
        private String quantity;
        /**
         * 存储位置编码
         */
        private String locationCode;
        /**
         * 存货的编码（单件编码/批量编码）
         */
        private String storageCode;
        /**
         * DETAIL备注
         */
        private String remarks;
        //存货编号
        private String code;
        //存货名称
        private String inventoryName;
        //单位
        private String mainUnit;
        //存货规格
        private String isSelfMade;
        //是否单件管理
        private Integer attributeFlag;
        //仓库名称
        private String roomName;
        private String type;
        private String supplierName;
        private String opinion;

}

