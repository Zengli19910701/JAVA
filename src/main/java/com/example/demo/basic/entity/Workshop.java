package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
@TableName("BAS_WORKSHOP")
public class Workshop {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 车间名称
         */
        private String workshopName;
        /**
         * 车间编码
         */
        private String workshopNo;
        /**
         * 车间用途
         */
        private String usage;
        /**
         * 车间位置
         */
        private String location;
        /**
         * 车间主任ID
         */
        private String directorId;
        /**
         * 车间主任
         */
        private String directorName;
        /**
         * 联系人ID
         */
        private String liaisonId;
        /**
         * 联系人
         */
        private String liaisonName;
        /**
         * 联系电话
         */
        private String phone;
        /**
         * 隐藏标识
         */
        private Integer hideFlag;
        /**
         * 备注
         */
        private String remark;

        private String width;
        private String height;
        private String length;


}

