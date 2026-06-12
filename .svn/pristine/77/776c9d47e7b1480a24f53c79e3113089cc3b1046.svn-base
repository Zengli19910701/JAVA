package com.example.demo.production.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("SC_BOM")
public class ScBOM {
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
        /**
         * 联合ID
         */
        private String jointId;

}

