package com.example.demo.device.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("DEV_INSPECTION")
public class Inspection {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 设备ID
         */
        private String deviceId;
        /**
         * 巡检结果
         */
        private String result;
        /**
         * 问题描述
         */
        private String problemDescription;
        /**
         * 巡检人ID
         */
        private String inspectionUserId;
        /**
         * 巡检人
         */
        private String inspectionUserName;
        /**
         * 巡检人部门ID
         */
        private String inspectionDepId;
        /**
         * 巡检人部门
         */
        private String inspectionDepName;
        /**
         * 巡检时间
         */
        @JsonFormat(pattern = "yyyy-MM-dd")
        private Date inspectionTime;
         /**
         * 下次巡检时间
         */
         @JsonFormat(pattern = "yyyy-MM-dd")
         private Date nextInspectionTime;
        /**
         * 隐藏标识
         */
        private Integer hideFlag;
        /**
         * 备注
         */
        private String remarks;
}

