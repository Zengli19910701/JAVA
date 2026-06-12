package com.example.demo.technology.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
@TableName("TEC_INSPECTION_BIND")
public class TecInspectionBind {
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
}

