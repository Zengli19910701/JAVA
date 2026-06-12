package com.example.demo.device.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("DEV_DEVICE")
public class Device {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 车间ID
         */
        private String workshopId;
        /**
         * 设备编码
         */
        private String deviceNo;
        /**
         * 设备名称
         */
        private String deviceName;
        /**
         * 设备功能
         */
        private String deviceFunction;
        /**
         * 隐藏标识
         */
        private Integer hideFlag;
        /**
         * 备注
         */
        private String remarks;
        /**
         * 创建人ID
         */
        private String createUserId;
        /**
         * 创建人姓名
         */
        private String createUserName;
        /**
         * 创建时间
         */
        private Date createTime;
        /**
         * 设备型号ID
         */
        private String typeId ;
        /**
         * 设备状态
         */
        private Integer state;
        /**
         * 保养时间
         */
        @JsonFormat(pattern = "yyyy-MM-dd")
        private Date maintainTime;
        /**
         * 下次保养时间
         */
        @JsonFormat(pattern = "yyyy-MM-dd")
        private Date nextMaintainTime;
        /**
         * 巡检时间时间
         */
        @JsonFormat(pattern = "yyyy-MM-dd")
        private Date inspectionTime;
        /**
         * 下次巡检时间
         */
        @JsonFormat(pattern = "yyyy-MM-dd")
        private Date nextInspectionTime;
        /**
         * 保养人ID
         */
        private String maintainUserId;
        /**
         * 保养人
         */
        private String maintainUserName;
        /**
         * 巡检人ID
         */
        private String inspectionUserId;
        /**
         * 巡检人
         */
        private String inspectionUserName;
        /**
         * 保养人部门ID
         */
        private String maintainDepId;
        /**
         * 保养人部门
         */
        private String maintainDepName;
        /**
         * 巡检人部门ID
         */
        private String inspectionDepId;
        /**
         * 巡检人部门
         */
        private String inspectionDepName;


}

