package com.example.demo.basic.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
public class BasSectionModel {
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
        private String hideFlag;
        /**
         * 备注
         */
        private String remark;
        /**
         * 工段编码
         */
        private String sectionNo;



        //工段编码+名称
        private String sectionCombine;


        //车间编码
        private String workshopNo;
        //车间名称
        private String workshopName;
        //车间编码+名称
        private String workshopCombine;

}

