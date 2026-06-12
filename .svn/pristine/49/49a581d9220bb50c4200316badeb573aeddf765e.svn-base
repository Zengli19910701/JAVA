package com.example.demo.production.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.models.auth.In;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.io.Serializable;
import java.util.Date;


@Data
@TableName("ERP_ORDER_NODE")
public class Node {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 节点名称
         */
        private String nodeName;
        /**
         * 计划开始时间
         */
        @TableField(strategy = FieldStrategy.IGNORED)
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date planStartTime;
        /**
         * 计划结束时间
         */
        @TableField(strategy = FieldStrategy.IGNORED)
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date planEndTime;
        /**
         * 姓名
         */
        private Integer sequence;
        /**
         * 姓名
         */
        private String jointId;
        /**
         * 父ID
         */
        @JsonInclude(JsonInclude.Include.ALWAYS)
        private String parentId;
        /**
         * 实际开始时间
         */
        @TableField(strategy = FieldStrategy.IGNORED)
        @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
        private Date actualStartTime;
        /**
         * 实际结束时间
         */
        @TableField(strategy = FieldStrategy.IGNORED)
        @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
        private Date actualEndTime;
        /**
         * 责任人ID
         */
        private String liableUserId;
        /**
         * 责任人名
         */
        private String liableUserName;
}

