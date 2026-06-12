package com.example.demo.device.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("DEV_MAINTAIN")
public class Maintain {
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
        private Date maintainTime;
         /**
         * 下次巡检时间
         */
        private Date nextMaintainTime;
        /**
         * 巡检详情
         */
        private String details;
        /**
         * 隐藏标识
         */
        private Integer hideFlag;
        /**
         * 备注
         */
        private String remarks;
}

