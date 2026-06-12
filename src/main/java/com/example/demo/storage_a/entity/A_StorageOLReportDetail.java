package com.example.demo.storage_a.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
@TableName
public class A_StorageOLReportDetail {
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

}

