package com.example.demo.storage_a.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
public class A_OutStorageDetailModel {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 入库单ID
         */
        private String outStorageId;
        /**
         * 联合ID-存货ID
         */
        private String jointId;
        /**
         * 数量
         */
        private String num;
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

