package com.example.demo.production.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;
import java.util.List;


@Data
public class WipTaskModel {
        /**
         * 主键
         */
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
        private String taskType;

        private String erpOrderId;
        private String groupName;


        private String processId;
        private String processNo;
        private String processName;
        private Integer ratedHourA;
        private String processContent;
        private String inspectionRequirement;
        private Integer productionMode;


        private String productNo;
        private String productName;
        private String productNoName;


        private String depName;


        private List<String> userNameList;

}

