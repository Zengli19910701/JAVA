package com.example.demo.storage_a.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
public class A_StorageCheckDetailModel {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 库存盘点单ID
         */
        private String storageCheckId;
        /**
         * 联合ID-存货ID
         */
        private String jointId;
        /**
         * 理想数量
         */
        private String idealNum;
        /**
         * 实际数量
         */
        private String realNum;
        /**
         * 备注
         */
        private String remarks;


        //存货ID
        private String inventoryNo;
        //存货名称
        private String inventoryName;
        //单位
        private String unit;
        //规格型号
        private String specifications;
}

