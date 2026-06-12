package com.example.demo.technology.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
public class TecInspectionModel {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 检验标准ID
         */
        private String inspectionStandardId;
        /**
         * 工艺路线ID
         */
        private String tecRouteId;

        //检验类别
        private Integer inspectionFlag;
        //检验工具
        private String tools;
        //检验频次
        private String frequency;
        //标准内容
        private String standardContent;
        //检验项名称
        private String checkItemName;


}

