package com.example.demo.storage_a.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
public class A_InStorageDetailModel {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 入库单ID
         */
        private String inStorageId;
        /**
         * 联合ID-存货ID
         */
        private String inventoryId;
        /**
         * 数量
         */
        private String num;
        /**
         * 备注
         */
        private String remarks;
        /**
         * 批次号
         */
        private String batchNo;
        /**
         * 存货编码（单件编码/其他编码）
         */
        private String singleCode;


        //存货ID
        private String inventoryNo;
        //存货名称
        private String inventoryName;
        //单位
        private String unit;
        //规格型号
        private String specifications;
}

