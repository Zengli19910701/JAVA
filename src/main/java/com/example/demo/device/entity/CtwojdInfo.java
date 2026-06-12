package com.example.demo.device.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("T_C2JDInfo")
public class CtwojdInfo {

        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;

        /**
         * 表头ID
         */
        private String parentID;

        /**
         * 序号
         */
        private Integer seq;

        /**
         * 项目
         */
        private String xm;

        /**
         *  检查项目
         */
        private String jcxm;

        /**
         *  检测方法
         */
        private String jcff;

        /**
         *  合格标准
         */
        private String hgbz;

        /**
         *  调整前
         */
        private String before;

        /**
         *  调整后
         */
        private String after;

        /**
         * 创建人
         */
        private String cjman;

        /**
         * 创建时间
         */
        @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
        private Date cjdate;

        /**
         * 修改人
         */
        private String xgman;

        /**
         * 修改时间
         */
        @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
        private Date xgdate;



}

