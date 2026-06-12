package com.example.demo.storage_a.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
public class A_NowStorageDetailModel {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 入库详情ID
         */
        private String inStorageDetailId;
        /**
         * 库存余量
         */
        private Integer amountOfStock;

        // 批次编号
        private String batchNo;
        //存货的编码（单件编码/批量编码）
        private String singleCode;

        //入库单编号
        private String inStorageNo;

        //仓库编号
        private String roomNo;
        //仓库名称
        private String roomName;
        //仓库编号名称
        private String roomNoName;

        //存货编号
        private String inventoryNo;
        //存货名称
        private String inventoryName;
        //单位
        private String unit;
        //存货规格
        private String specifications;
        //是否单件管理
        private Integer isSingle;
        //是否自制
        private Integer attributeFlag;


}

