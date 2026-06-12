package com.example.demo.device.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("DEV_REPAIR")
public class Repair {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 维修来源
         */
        private String source;
        /**
         * 设备ID
         */
        private String deviceId;
        /**
         * 维修人ID
         */
        private String repairUserId;
        /**
         * 维修人
         */
        private String repairUserName;
        /**
         * 维修时间
         */
        @JsonFormat(pattern = "yyyy-MM-dd")
        private Date repairTime;
        /**
         * 维修部门ID
         */
        private String repairDepId;
        /**
         * 维修部门
         */
        private String repairDepName;
        /**
         * 维修类型
         */
        private String repairType;
        /**
         * 维修结果
         */
        private String result;
        /**
         * 维修详情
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

