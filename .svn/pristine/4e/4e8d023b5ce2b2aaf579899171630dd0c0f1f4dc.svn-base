package com.example.demo.device.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("T_WXJLLIST")
public class WxjlList {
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
         *  固定资产编号
         */
        private String gdzcbh;

        /**
         * 故障时间
         */
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date gzsj;

        /**
         * 故障类型
         */
        private String gzlx;
        /**
         * 故障现象
         */
        private String gzxx;

        /**
         * 解决方案及处理结果
         */
        private String cljg;

        /**
         * 元件更换明细
         */
        private String ghmx;

        /**
         * 修复时间
         */
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date xfsj;

        /**
         * 服务工程师
         */
        private String fwgcs;

        /**
         * 维修厂家
         */
        private String wxcj;

        /**
         * 维修金额
         */
        private String wxje;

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

