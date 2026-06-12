package com.example.demo.storage_a.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
@TableName("ST_A_NOW_STORAGE")
public class A_NowStorage {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 入库详情ID
         */
        private String inStorageDetailId;
        /**
         * 库存余量
         */
        private Integer amountOfStock;
}

