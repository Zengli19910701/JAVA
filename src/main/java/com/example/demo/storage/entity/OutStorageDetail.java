package com.example.demo.storage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("ST_OUTSTORAGE_DETAIL")
public class OutStorageDetail {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 入库单详情ID
         */
        private String instorageDetailId;
        /**
         * 出库数量
         */
        private Integer outNum;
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
         * 创建人ID
         */
        private String submitUserId;
        /**
         * 创建人
         */
        private String submitUserName;
        /**
         * 创建时间
         */
        private Date submitTime;
        /**
         * 隐藏标识
         */
        private String hideFlag;
        /**
         * 备注
         */
        private String remarks;
        /**
         * 出库单ID
         */
        private String outstorageId;

        private String orderNo;
        private String flowCode;
        private String opinion;
        private String flowCodeId;

        private Integer num;
}

