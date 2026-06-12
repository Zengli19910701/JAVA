package com.example.demo.technology.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
public class CopyBOMModel {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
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
        private String sequence;
        /**
         * 隐藏标识
         */
        private String hideFlag;
        /**
         * 备注
         */
        private String remark;
        /**
         * 数量（用量）
         */
        private Float num;
        /**
         * 系列（标记同一个BOM的节点）
         */
        private String tecVersionId;
        //是否自制
        private Integer isSelfMade;

        private String newId;

        private String newParentId;

        private String newTecVersionId;

}

