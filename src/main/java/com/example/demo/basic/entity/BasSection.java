package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
@TableName("BAS_SECTION")
public class BasSection {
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
         * 阶段名称
         */
        private String sectionName;
        /**
         * 隐藏标识
         */
        private Integer hideFlag;
        /**
         * 备注
         */
        private String remark;
        /**
         * 工段编码
         */
        private String sectionNo;
}

