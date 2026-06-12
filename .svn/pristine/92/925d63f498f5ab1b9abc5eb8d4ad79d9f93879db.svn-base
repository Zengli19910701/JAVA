package com.example.demo.storage.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class NowStorageModel {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String autoid;
        /**
         * 库存余量
         */
        //存货编码
        private String cInvCode;
        //存货名称
        private String cInvName;
        //存货数量
        private double  iQuantity;
        //仓库
        private String cWhName;
}

