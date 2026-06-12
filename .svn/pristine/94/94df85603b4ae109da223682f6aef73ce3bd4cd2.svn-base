package com.example.demo.technology.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
@TableName("TEC_ROUTE")
public class TecRoute {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 工序ID
         */
        private String processId;
        /**
         * 工序编号
         */
        private String processNo;
        /**
         * 工序名称
         */
        private String processName;

        /**
         * 工序内容
         */
        private String processContent;
        /**
         * 检验标准
         */
        private String inspectionRequirement;
        /**
         * 额定工时
         */
        private Integer ratedHour;
        /**
         * BOM树节点ID
         */
        private String bomNodeId;
        /**
         * 排序号
         */
        private Integer sequence;
        /**
         * 隐藏标识
         */
        private Integer hideFlag;
        /**
         * 备注
         */
        private String remarks;
        /**
         * 关键工序
         */
        private Integer keyFlag;
        /**
         * 检验标识（自检-专检-军检）
         */
        private String inspectionFlag;
        /**
         * 生产方式
         */
        private Integer productionMode;
        /**
         * 工艺版本ID
         */
        private String tecVersionId;
}

