package com.example.demo.device.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("T_CLASS2JDMODUL")
public class TwoprecMaintenance {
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
         * 项目
         */
        private String xm;
        /**
         * 检查项目
         */
        private String jcxm;
        /**
         * 检查方法
         */
        private String jcff;
        /**
         * 合格标准
         */
        private String hgbz;
        /**
         * 固定资产编号
         */
        private String gdzcbh;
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

