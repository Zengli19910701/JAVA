package com.example.demo.device.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("T_CheckedInfo")
public class CheckedInfo {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;

        /**
         * 主表ID
         */
        private String parentID;

        /**
         * 序号
         */
        private Integer seq;

        /**
         * 保养内容
         */
        private String bynr;

        /**
         * 检查方法
         */
        private String jcff;

        /**
         * 自检结果
         */
        private String zjjg;

        /**
         * 部门抽检结果
         */
        private String bmcjjg;

        /**
         * 规划部抽检结果
         */
        private String ghcjjg;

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

        /**
         * 备注
         */
        private String bz;



}

