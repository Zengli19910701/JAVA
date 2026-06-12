package com.example.demo.storage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.models.auth.In;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("ST_INSTORAGE_DETAIL")
public class InStorageDetail {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 入库单ID
         */
        private String instorageId;
        /**
         * 存货ID
         */
        private String inventoryId;
        /**
         * 批次编号
         */
        private String batchNo;
        /**
         * 数量
         */
        private Integer quantity;
        /**
         * 存储位置编码
         */
        private String locationCode;
        /**
         * 创建人ID
         */
        private String createUserId;
        /**
         * 创建人
         */
        private String createUserName;
        /**
         * 创建时间
         */
        private Date createTime;
        /**
         * 备注
         */
        private String remarks;
        /**
         * 存货的编码（单件编码/批量编码）
         */
        private String storageCode;
        /**
         * 隐藏标识
         */
        private String hideFlag;
        /**
         * 提交人ID
         */
        private String submitUserId;
        /**
         * 提交人
         */
        private String submitUserName;
        /**
         * 提交时间
         */
        private Date submitTime;

        private String orderNo;

        private String flowCode;
        private String opinion;
        private String flowCodeId;
}

