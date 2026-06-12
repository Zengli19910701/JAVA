package com.example.demo.production.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
public class ScSectionModel {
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
         * 工段ID
         */
        private String sectionId;
        /**
         * 计划开始时间
         */
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date planStartTime;
        /**
         * 计划结束时间
         */
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date planEndTime;
        /**
         * 实际开始时间
         */
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date actualStartTime;
        /**
         * 实际开始时间
         */
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date actualEndTime;


        //工段名称
        private String sectionName;
}

