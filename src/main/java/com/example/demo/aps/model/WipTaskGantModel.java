package com.example.demo.aps.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
public class WipTaskGantModel{
        /**
         * 主键
         */
        //2
        @Id
        @TableId(type = IdType.UUID)
        private String id;
        private String workOrderId;
        private String state;
        private Integer taskQty;
        private Integer eligibleQty;
        private Integer flawQty;
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date planStartTime;

        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date planEndTime;
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date actualStartTime;

        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonFormat(pattern="yyyy-MM-dd")
        private Date actualEndTime;

        private String groupId;
        private Integer dispatchFlag;
        private Float ratedHour;
        private String routeId;
        private String inspectionResult;
        private String unqualifiedResult;
        private String isreceive;
        private String detailId;

        private String taskState;
        private String taskNo;



        private String processId;
        private String processNo;
        private String processName;
        private Integer ratedHourA;
        private String processContent;
        private String inspectionRequirement;
        private String sectionId;
        private String sectionNo;
        private String sectionName;
        private String sectionNoName;

        private String workOrderNo;

        private String teamNo;
        private String teamName;

        private String workshopNo;
        private String workshopName;
        private String workshopNoName;
        private String bomNodeId;



}

