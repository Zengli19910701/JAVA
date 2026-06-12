package com.example.demo.storage_a.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("ST_A_STORAGE_OL_REPORT")
public class A_StorageOLReport {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 入库编号
         */
        private String documentNo;
        /**
         * 联合ID，库存盘点单ID
         */
        private String storageCheckId;
        /**
         * 经手人ID
         */
        private String handlerId;
        /**
         * 经手人
         */
        private String handler;
        /**
         * 单据类型
         */
        private String type;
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

}

