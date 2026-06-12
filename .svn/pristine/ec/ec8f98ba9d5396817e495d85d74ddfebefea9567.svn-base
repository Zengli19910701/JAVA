package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("BAS_TEAM")
public class Team {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 车间ID
         */
        private String workshopId;
        /**
         * 班组编码
         */
        private String teamNo;
        /**
         * 班组名称
         */
        private String teamName;
        /**
         * 需要的技能
         */
        private String requiredSkill;
        /**
         * 隐藏标识
         */
        private Integer hideFlag;
        /**
         * 备注
         */
        private String remark;
        /**
         * 工段ID
         */
        private String sectionId;
        /**
         * 创建人ID
         */
        private String createUserId;
        /**
         * 创建人
         */
        private String createUserName;
        /**
         * 创建时间
         */
        private Date createTime;
        /**
         * 删除人ID
         */
        private String deleteUserId;
        /**
         * 删除人
         */
        private String deleteUserName;
        /**
         * 删除时间
         */
        private Date deleteTime;

}

