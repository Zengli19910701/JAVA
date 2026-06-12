package com.example.demo.storage_a.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
public class A_NowStorageModel {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 库存余量
         */
        private Integer amountOfStock;
        //存货分类
        private String category_name;

        //存货编码
        private String inventoryNo;
        //存货名称
        private String inventoryName;
        //单位
        private String unit;
        //是否单件管理
        private Integer isSingle;
        //是否自制
        private Integer attributeFlag;


}

