package com.example.demo.storage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.models.auth.In;
import lombok.Data;
import org.joda.time.DateTime;
import org.springframework.data.annotation.Id;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;


@Data
@TableName("ST_INSTORAGE")
public class InStorage {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 入库编号
         */
        private String inStorageNo;
        /**
         * 入库类别
         */
        private String inStorageCategory;
        /**
         * 仓库ID
         */
        private String roomId;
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
         * 送料人ID
         */
        private String giverId;
        /**
         * 送料人
         */
        private String giverName;
        /**
         * 送料部门ID
         */
        private String giveDepId;
        /**
         * 送料部门
         */
        private String giveDepName;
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
         * 入库来源
         */
        private String source;
        /**
         * 是否确定（提交）
         */
        private Integer ensureFlag;
        /**
         * 更新人人ID
         */
        private String updateUserId;
        /**
         * 更新人
         */
        private String updateUserName;
        /**
         * 更新人时间
         */
        private Date updateTime;

        private String orderId;
        private String orderNo;

        private String locationId;
        private String LocationNo;

}

