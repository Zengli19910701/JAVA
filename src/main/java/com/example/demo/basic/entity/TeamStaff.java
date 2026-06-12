package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
@TableName("BAS_TEAM_STAFF")
public class TeamStaff {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 员工姓名
         */
        private String staffName;
        /**
         * 姓名
         */
        private String basTeamId;
        /**
         * 影藏标识
         */
        private Integer hideFlag;
        /**
         * 用户ID
         */
        private String userId;
        /**
         * 角色名称
         */
        private String roleName;
}

