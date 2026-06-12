package com.example.demo.storage.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
public class OutStorageDetailModel {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 出库数量
         */
        private String outNum;
        /**
         * 入库详情中的ID
         */
        private String instorageDetailId;
        /**
         * 批次编号
         */
        private String batchNo;
        /**
         * 单、组件编码
         */
        private String storageCode;
        /**
         * 备注
         */
        private String remarks;
        /**
         * 存货名称
         */
        private String code;
        /**
         * 存货名称
         */
        private String inventoryName;
        /**
         * 单位
         */
        private String mainUnit;
        /**
         * 规格型号
         */
        private String type;
        /**
         *
         */
        private String isSelfMade;
        /**
         * 仓库名称
         */
        private String roomName;
        /**
         * 库存数量
         */
        private String amountOfStock;
        private String supplierName;
}

