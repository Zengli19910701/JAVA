package com.example.demo.device.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
@TableName("DEV_DEVICE_TYPE")
public class DeviceType {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 设备分类ID
         */
        private String categoryId;
        /**
         * 设备型号名称
         */
        private String deviceName;
        /**
         * 设备功能
         */
        private String deviceFunction;
        /**
         * 排序号
         */
        private Integer sortPath;
        /**
         * 隐藏标识
         */
        private Integer hideFlag;
        /**
         * 备注
         */
        private String remarks;

}

