package com.example.demo.check.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
@TableName("QMS_INSPECTION_STANDARD")
public class InspectionStandard {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 检验项ID
         */
        private String checkItemId;
        /**
         * 检测工具
         */
        private String tools;
        /**
         * 专检频次
         */
        private String frequency;
        /**
         * 检验标准和要求
         */
        private String standardContent;
        /**
         * 隐藏标识
         */
        private Integer hideFlag;
        /**
         * 备注
         */
        private String remark;
        /**
         * 检验标识
         */
        private Integer inspectionFlag;
}

