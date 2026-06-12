package com.example.demo.storage_a.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
@TableName("ST_A_STORAGE_CHECK_DETAIL")
public class A_StorageCheckDetail {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 入库单ID
         */
        private String documentNo;
        /**
         * 联合ID-入库单详情ID
         */
        private String inStorageDetailId;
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

}

