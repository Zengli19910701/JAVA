package com.example.demo.storage.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
public class NowStorageDetailModel {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 入库详情ID
         */
        private String instorageDetailId;
        /**
         * 库存余量
         */
        private Integer amountOfStock;

        // 批次编号
        private String batchNo;
        //存货的编码（单件编码/批量编码）
        private String storageCode;
        //存储位置编码
        private String locationCode;
        //最终提交人
        private String submitUserName;
        //最终提交时间
        private Date submitTime;
        //DETAIL备注
        private String remarks;

        //入库单编号
        private String inStorageNo;

        //仓库名称
        private String roomName;

        //存货编号
        private String code;
        //存货名称
        private String inventoryName;
        //单位
        private String mainUnit;
        //存货规格
        private String type;
        //是否单件管理
        private Integer isSelfMade;
        //是否自制
        private Integer attributeFlag;
        private String supplierName;


}

