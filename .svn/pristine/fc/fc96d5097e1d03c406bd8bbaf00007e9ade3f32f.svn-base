package com.example.demo.device.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
public class MaintainModel {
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
         * 巡检人ID
         */
        private String maintainUserId;
        /**
         * 巡检人
         */
        private String maintainUserName;
        /**
         * 巡检人部门ID
         */
        private String maintainDepId;
        /**
         * 巡检人部门
         */
        private String maintainDepName;
        /**
         * 巡检时间
         */
        @JsonFormat(pattern = "yyyy-MM-dd")
        private Date maintainTime;
         /**
         * 下次巡检时间
         */
        /**
         * 巡检详情
         */
        private String details;
         @JsonFormat(pattern = "yyyy-MM-dd")
         private Date nextMaintainTime;
        /**
         * 隐藏标识
         */
        private Integer hideFlag;
        /**
         * 备注
         */
        private String remarks;


        //设备编码
        private String deviceNo;
        //设备名称
        private String deviceName;

        //车间编码
        private String workshopNo;
        //车间名称
        private String workshopName;
        //车间编码+名称
        private String workshopCombin;
}

