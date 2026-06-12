package com.example.demo.production.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("SC_TEMP_TASK")
public class TempTask {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 学号
         */
        private String taskContent;
        /**
         * 计划开始时间
         */
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date planStartTime;
        /**
         * 计划结束时间
         */
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date planEndTime;
        /**
         * 实际开始时间
         */
        @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
        private Date actualStartTime;
        /**
         * 实际结束时间
         */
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
        /**
         * 实际结束时间
         */
        @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
        private Date createTime;
        /**
         * 创建人ID
         */
        private String createUserId;
        /**
         * 创建人名
         */
        private String createUserName;

}

