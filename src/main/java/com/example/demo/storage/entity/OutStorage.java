package com.example.demo.storage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("ST_OUTSTORAGE")
public class OutStorage {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 出库单编号
         */
        private String outStorageNo;
        /**
         * 接收人ID
         */
        private String receiverId;
        /**
         * 接收人
         */
        private String receiverName;
        /**
         * 接收时间
         */
        private Date receiveTime;
        /**
         * 接收部门ID
         */
        private String receiveDepId;
        /**
         * 接收部门
         */
        private String receiveDepName;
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
         * 更新人ID
         */
        private String updateUserId;
        /**
         * 更新人
         */
        private String updateUserName;
        /**
         * 更新时间
         */
        private Date updateTime;
        /**
         * 出库类别
         */
        private String outStorageCategory;
        /**
         * 确定标识
         */
        private Integer ensureFlag;
        /**
         * 备注
         */
        private String remarks;

        private String orderNo;
}

