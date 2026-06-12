package com.example.demo.production.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
public class ScBOMModel {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 工作订单ID
         */
        private String workOrderId;
        /**
         * BOM节点ID
         */
        private String tecBomId;
        /**
         * 计划开始时间
         */
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date planStartTime;
        /**
         * 计划结束时间
         */
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date planEndTime;
        /**
         * 实际开始时间
         */
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date actualStartTime;
        /**
         * 数量
         */
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date actualEndTime;
        /**
         * 状态标识
         */
        private Integer stateFlag;

        private String parentId;
        // 存货编号
        private String inventoryNo;
        // 存货名称
        private String inventoryName;


}

