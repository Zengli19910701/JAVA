package com.example.demo.storage_a.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
public class A_StorageOLReportDetailModel {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 报损报溢单ID
         */
        private String storageOLReportId;
        /**
         * 联合ID-入库单详情ID
         */
        private String inStorageDetailId;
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

