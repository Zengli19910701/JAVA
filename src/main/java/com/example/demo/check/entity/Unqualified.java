package com.example.demo.check.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("QMS_UNQUALIFIED_RECORD")
public class Unqualified {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 联合ID
         */
        private String jointId;
        /**
         * 问题内容
         */
        private String problemContent;
        /**
         * 汇报人ID
         */
        private String reporterId;
        /**
         * 汇报人姓名
         */
        private String reporterName;
        /**
         * 汇报时间
         */
        private Date reportTime;
        /**
         * 处理人ID
         */
        private String handlerId;
        /**
         * 处理人姓名
         */
        private String handlerName;
        /**
         * 处理时间
         */
        private Date handleTime;
        /**
         * 状态标识
         */
        private Integer stateFlag;
        /**
         * 隐藏标识
         */
        private Integer hideFlag;
        /**
         * 备注
         */
        private String remark;
        /**
         * 处理内容
         */
        private String handleContent;

}

