package com.example.demo.device.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("DEV_KNOWLEDGE")
public class Knowledge {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 分类ID
         */
        private String categoryId;
        /**
         * 现场描述
         */
        private String description;
        /**
         * 处理办法
         */
        private String treatment;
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
         * 隐藏标识
         */
        private String hideFlag;
        /**
         * 备注
         */
        private String remarks;
        /**
         * 关键词
         */
        private String keyWord;
}

