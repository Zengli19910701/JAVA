package com.example.demo.device.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
@TableName("DEV_KNOWLEDGE_CATEGORY")
public class KnowledgeCategory {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 种类名称
         */
        private String categoryName;
        /**
         * 父ID
         */
        private String parentId;
        /**
         * 排序路径
         */
        private String sortPath;
        /**
         * 隐藏标识
         */
        private Integer hideFlag;
        /**
         * 备注
         */
        private String remarks;
}

