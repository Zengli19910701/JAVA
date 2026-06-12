package com.example.demo.device.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("T_CheckedHead")
public class CheckedHead {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;

        /**
         * 保养类型
         */
        private String bylx;

        /**
         * 固定资产编号
         */
        private String gdzcbh;

        /**
         * 保养日期
         */
        @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
        private Date byrq;

        /**
         * 自检人
         */
        private String zjr;

        /**
         * 部门抽检人
         */
        private String bmcjr;

        /**
         * 规划部抽检人
         */
        private String ghcjr;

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

