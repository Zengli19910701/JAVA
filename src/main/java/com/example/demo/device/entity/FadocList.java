package com.example.demo.device.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("T_FADOCLIST")
public class FadocList {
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
         * 出厂资料编号
         */
        private String zlbh;
        /**
         * 出厂资料名称
         */
        private String zlmc;
        /**
         * 固定资产编号
         */
        private String gdzcbh;

        /**
         * 附件ID
         */
        private String fjid;

        /**
         * 资料日期
         */
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date zlrq;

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

