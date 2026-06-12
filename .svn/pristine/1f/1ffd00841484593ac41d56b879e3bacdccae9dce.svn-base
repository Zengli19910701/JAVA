package com.example.demo.device.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
public class DayMaintenanceModel {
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
         * 保养内容
         */
        private String bynr;
        /**
         * 检查方法
         */
        private String jcff;
        /**
         * 固定资产编号
         */
        private String gdzcbh;
        /**
         * 创建人
         */
        private String cjman;

        /**
         * 创建时间
         */
        private Date cjdate;

        /**
         * 修改人
         */
        private String xgman;

        /**
         * 修改时间
         */
        private Date xgdate;

        /**
         * 备注
         */
        private String bz;

        /**
         * 项目
         */
        private String xm;

}

