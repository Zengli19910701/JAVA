package com.example.demo.technology.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.models.auth.In;
import lombok.Data;
import org.omg.CORBA.PRIVATE_MEMBER;
import org.springframework.data.annotation.Id;


@Data
public class ImpBomModel {
        /**
         * 导入后的BOM表数据ID（主键）
         */
        private String id;
        /**
         * 存货ID
         */
        private String inventoryId;
        /**
         * 父ID
         */
        private String parentId;
        /**
         * 排序号
         */
        private Integer sequence;
        /**
         * 数量（用量）
         */
        private Float num;
        /**
         * 工艺版本ID
         */
        private String tecVersionId;
        //是否自制
        private Integer isSelfMade;

        private String code;

        private String inventoryName;

        private String type;

        private String mainUnit;

        private Integer sheetId;

        private String sheetName;

        private Integer rowId;

        private String childSheetName;

        private String supplierName;




}

