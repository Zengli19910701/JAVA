package com.example.demo.check.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
@TableName("QMS_INSPECTION_STANDARD_ITEM")
public class InspectionStandardItem {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 排序号
         */
        private Integer sequence;
        /**
         * 检验记录项描述
         */
        @JsonInclude(JsonInclude.Include.ALWAYS)
        private String description;
        /**
         * 操作类别
         */
        @JsonInclude(JsonInclude.Include.ALWAYS)
        private String category;
        /**
         * 单位
         */
        @JsonInclude(JsonInclude.Include.ALWAYS)
        private String unit;
        /**
         * 检验标准ID
         */
        private String standId;
}

