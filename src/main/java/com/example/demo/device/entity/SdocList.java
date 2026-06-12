package com.example.demo.device.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("T_SDOCLIST")
public class SdocList {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 序号
         */
        private Integer seq;
        /**
         * 固定资产编号
         */
        private String gdzcbh;
        /**
         * 固定资产名称
         */
        private String gdzcmc;
        /**
         * 型号
         */
        private String xh;
        /**
         * 设备分级
         */
        private String sbfj;
        /**
         * 使用部门
         */
        private String sybm;
        /**
         * 备注
         */
        private String remarks;

}

