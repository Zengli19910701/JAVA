package com.example.demo.station.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class TaskModel implements Serializable {
    private static final long serialVersionUID=1L;

    private String id;

    private String orderId;

    private String orderNo;

    private String taskNo;

    private String erpOrderId;

    private String productName;

    private String selfMadeName;

    private String routeId;

    private String processId;

    private String tecVersionId;

    private String processName;

    private int taskQty;

    private Float ratedHour;

    @JsonFormat(pattern ="yyyy-MM-dd")
    private Date planStartTime;

    @JsonFormat(pattern ="yyyy-MM-dd")
    private Date planEndTime;

    @JsonFormat(pattern ="yyyy-MM-dd")
    private Date actualStartTime;

    @JsonFormat(pattern ="yyyy-MM-dd")
    private Date actualEndTime;

    private String state;

    private String inspectionResult;

    private String startPerson;

    private String operators;

    private String endUser;

    private String isReceive;

    private String inspectionFlag;

    private String taskType;

    private String productionMode;
}
