package com.example.demo.config.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
@TableName("CONF_ENCODING_RULE")
public class EncodingRule {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 前缀
         */
        private String prefix;
        /**
         * 姓名
         */
        private String timeFormat;
        /**
         * 编码规则名称
         */
        private String ruleName;
        /**
         * 编码类别
         */
        private String type;
        /**
         * 样例
         */
        private String example;
        /**
         * 数字位数
         */
        private Integer numDigit;
        /**
         * 数字步长
         */
        private Integer numStep;
        /**
         * 数字步长
         */
        private Integer nowNum;
        /**
         * 格式
         */
        private String format;
        /**
         * 隐藏标识
         */
        private Integer hideFlag;


}

