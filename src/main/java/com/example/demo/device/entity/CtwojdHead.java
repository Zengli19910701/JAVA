package com.example.demo.device.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("T_C2JDHead")
public class CtwojdHead {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;

        /**
         * 保养内容
         */
        private String bynr;

        /**
         *  固定资产编号
         */
        private String gdzcbh;

        /**
         * 保养日期
         */
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date byrq;

        /**
         * 使用部门检查人
         */
        private String sybmjcr;

        /**
         * 规划资产部检查人
         */
        private String ghcjcr;

        /**
         * 品质部检查人
         */
        private String pzbjcr;

        /**
         * 备注
         */
        private String bz;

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

