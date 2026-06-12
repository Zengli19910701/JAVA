package com.example.demo.storage.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
public class OutStorageDetailListModel {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 批次编号
         */
        private String batchNo;
        /**
         * 出库量
         */
        private String outNum;
        /**
         * 存货的编码（单件编码/批量编码）
         */
        private String storageCode;
        /**
         * 存储位置编码
         */
        private String locationCode;
        /**
         * 最终提交人
         */
        private String submitUserName;
        /**
         * 最终提交时间
         */
        private Date submitTime;
        /**
         * DETAIL备注
         */
        private String remarks;

        //入库单编号
        private String outStorageNo;

        //仓库名称
        private String roomName;


        //存货名称
        private String inventoryName;
        //单位
        private String mainUnit;
        //存货规格
        private String type;

        private Integer isSelfMade;
        //是否自制
        private Integer attributeFlag;

        private String supplierName;

        private String orderNo;
        private String flowCode;
        private String opinion;
        private String flowCodeId;
}

