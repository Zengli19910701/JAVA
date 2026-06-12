package com.example.demo.technology.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
@TableName("TEC_MATERIAL_BIND")
public class TecMaterialBind {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         *BOM树的材料的ID
         */
        private String materialNodeId;
        /**
         * 工艺路线的工序ID
         */
        private String tecRouteId;
        /**
         * 存货ID
         */
        private String inventoryId;
        /**
         * 数量
         */
        private Float num;
}

