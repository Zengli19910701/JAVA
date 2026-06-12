package com.example.demo.technology.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("TEC_VERSION")
public class TecVersion {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 存货好
         */
        private String inventoryId;
        /**
         * 版本号
         */
        private String versionNo;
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
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date createTime;
        /**
         * 流程标识
         */
        private String flowCode;
        /**
         * 流程标识
         */
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date applyTime;
        /**
         * 隐藏标识
         */
        private String hideFlag;
}

