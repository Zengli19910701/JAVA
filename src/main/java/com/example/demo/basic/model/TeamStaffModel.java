package com.example.demo.basic.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
public class TeamStaffModel {
        /**
         * 主键
         */
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        /**
         * 员工Id
         */
        private String staffId;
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
         * 角色名称
         */
        private String roleName;


        //班组名称
        private String teamNo;
        private String teamName;


        //工段编码
        private String sectionNo;
        //工段名称
        private String sectionName;
        //工段编码+名称
        private String sectionCombine;


        //车间编码
        private String workshopNo;
        //车间名称
        private String workshopName;
        //车间编码+名称
        private String workshopCombine;}

