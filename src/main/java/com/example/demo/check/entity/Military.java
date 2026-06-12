package com.example.demo.check.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("QMS_MILITARY_RECORD")
public class Military {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 工单ID
         */
        private String jointId;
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
         *
         */
        private String flowCode;
        /**
         * 应用时间
         */
        private Date applyTime;
        /**
         * 军检信息
         */
        private String opinion;


        @TableField(exist = false)
        private String projectCode;
        @TableField(exist = false)
        private Integer qty;
        @TableField(exist = false)
        private String orderNo;
        @TableField(exist = false)
        private String inventoryId;
        @TableField(exist = false)
        private String state;
        @TableField(exist = false)
        private String inventoryNo;
        @TableField(exist = false)
        private String inventoryName;
}

